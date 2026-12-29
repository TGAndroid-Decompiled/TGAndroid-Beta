package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.android.billingclient.api.Purchase;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
public final class ck0 implements vj0 {
    public static final ta9 k;
    public static zy8 l;
    public static ck0 m;
    public static boolean n;
    public static NumberFormat o;
    public final uj0 d;
    public String e;
    public String f;
    public boolean g;
    public Runnable h;
    public final HashMap a = new HashMap();
    public final Set b = Collections.newSetFromMap(new ConcurrentHashMap());
    public final HashMap c = new HashMap();
    public final ArrayList i = new ArrayList();
    public int j = 0;

    static {
        ?? obj = new Object();
        obj.b = "subs";
        obj.a = "telegram_premium";
        k = obj.a();
    }

    public ck0(Context context) {
        uj0 uj0Var;
        zk zkVar = new zk(context);
        zkVar.a = new d8i((byte) 24);
        zkVar.c = this;
        if (context != null) {
            if (((ck0) zkVar.c) != null) {
                if (((d8i) zkVar.a) != null) {
                    ((d8i) zkVar.a).getClass();
                    ck0 ck0Var = (ck0) zkVar.c;
                    d8i d8iVar = (d8i) zkVar.a;
                    if (ck0Var != null) {
                        ck0 ck0Var2 = (ck0) zkVar.c;
                        if (zkVar.a()) {
                            uj0Var = new log(d8iVar, context, ck0Var2, zkVar);
                        } else {
                            uj0Var = new uj0(d8iVar, context, ck0Var2, zkVar);
                        }
                    } else if (zkVar.a()) {
                        uj0Var = new log(d8iVar, context, zkVar);
                    } else {
                        uj0Var = new uj0(d8iVar, context, zkVar);
                    }
                    this.d = uj0Var;
                    return;
                }
                ej6.j("Pending purchases for one-time products must be supported.");
                throw null;
            }
            ej6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        ej6.j("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(fj6.E(j, ','));
            } else {
                Currency currency = Currency.getInstance(str);
                if (currency != null) {
                    NumberFormat numberFormat = o;
                    if (numberFormat == null) {
                        numberFormat = NumberFormat.getCurrencyInstance();
                        o = numberFormat;
                    }
                    numberFormat.setCurrency(currency);
                    if (z) {
                        o.setMaximumFractionDigits(0);
                        o.setMinimumFractionDigits(0);
                        return o.format(Math.round(j / Math.pow(10.0d, i)));
                    }
                    int defaultFractionDigits = currency.getDefaultFractionDigits();
                    o.setMinimumFractionDigits(defaultFractionDigits);
                    o.setMaximumFractionDigits(defaultFractionDigits);
                    return o.format(j / Math.pow(10.0d, i));
                }
                return j + " " + str;
            }
        }
        return String.valueOf(j);
    }

    public static ck0 h() {
        ck0 ck0Var = m;
        if (ck0Var == null) {
            ck0 ck0Var2 = new ck0(a.b);
            m = ck0Var2;
            return ck0Var2;
        }
        return ck0Var;
    }

    public static String i(int i) {
        if (i != 12) {
            switch (i) {
                case -3:
                    return "SERVICE_TIMEOUT";
                case -2:
                    return "FEATURE_NOT_SUPPORTED";
                case -1:
                    return "SERVICE_DISCONNECTED";
                case 0:
                    return "OK";
                case 1:
                    return "USER_CANCELED";
                case 2:
                    return "SERVICE_UNAVAILABLE";
                case 3:
                    return "BILLING_UNAVAILABLE";
                case 4:
                    return "ITEM_UNAVAILABLE";
                case 5:
                    return "DEVELOPER_ERROR";
                case 6:
                    return "ERROR";
                case 7:
                    return "ITEM_ALREADY_OWNED";
                case 8:
                    return "ITEM_NOT_OWNED";
                default:
                    return "BILLING_UNKNOWN_ERROR";
            }
        }
        return "NETWORK_ERROR";
    }

    public static void r() {
        if (n) {
            return;
        }
        n = true;
        ex7.e().m(ex7.s5, new Object[0]);
    }

    @Override
    public final void a(fk0 fk0Var) {
        ug4.b("Billing: Setup finished with result " + fk0Var);
        if (fk0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new yj0(this, (byte) 1));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            p("inapp", new yj0(this, (byte) 2));
            p("subs", new yj0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    nm.h3((Runnable) arrayList.get(i));
                }
                arrayList.clear();
            }
        } else if (!this.g) {
            r();
        }
    }

    @Override
    public final void b() {
        int i;
        ug4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        nm.i3(new xj0(this, (byte) 1), i);
    }

    public final void c(String str, pv2 pv2Var) {
        this.a.put(str, pv2Var);
    }

    public final void d(Purchase purchase, dbc dbcVar, Runnable runnable) {
        if (!(dbcVar instanceof fbc) && !(dbcVar instanceof gbc) && !(dbcVar instanceof lbc) && !(dbcVar instanceof jbc) && !(dbcVar instanceof hbc) && !(dbcVar instanceof kbc) && !(dbcVar instanceof ebc)) {
            return;
        }
        ug4.b("BillingController consumeGiftPurchase " + dbcVar + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            mv2 mv2Var = new mv2();
            mv2Var.b = b;
            this.d.a(mv2Var, new ag(dbcVar, purchase, runnable, (byte) 4));
            return;
        }
        ej6.j("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        gvg.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        return uj0Var.o();
    }

    public final void k(Activity activity, j5 j5Var, dbc dbcVar, List list) {
        l(activity, j5Var, dbcVar, list, null, false);
    }

    public final void l(Activity activity, j5 j5Var, dbc dbcVar, List list, nlg nlgVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((dbcVar instanceof fbc) || (dbcVar instanceof lbc) || (dbcVar instanceof jbc)) && !z) {
                ug4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new ui(this, activity, j5Var, dbcVar, list, nlgVar));
                return;
            }
            if (z) {
                ug4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = t9f.h(j5Var.a).o();
            int i = j5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(t9f.h(i).e()).getBytes(bm1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(mob.j(i, "account-").getBytes(bm1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            ug4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + dbcVar);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            ug4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + dbcVar);
            ?? tLObject = new TLObject();
            tLObject.b = nextLong;
            tLObject.a = 1;
            tLObject.c = dbcVar;
            SerializedData serializedData2 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData2);
            String f2 = Utilities.f(serializedData2.toByteArray());
            serializedData2.cleanup();
            Object obj = null;
            if (tLObject.getObjectSize() > 28) {
                ug4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            ug4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            ug4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            ae3 ae3Var = obj2;
            if (nlgVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) nlgVar.b;
                obj3.b = nlgVar.a;
                ae3Var = obj3;
            }
            uj0 uj0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((dk0) obj4) == null) {
                        ej6.j("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((dk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) ae3Var.c);
                if (!ae3Var.a && isEmpty2) {
                    ej6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) ae3Var.c;
                    obj6.a = ae3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = elg.p(arrayList);
                int i3 = uj0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    y69.r(f3, sb2);
                    return;
                }
                return;
            }
            ej6.j("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.fk0 r19, java.util.List r20, final defpackage.qz6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.m(fk0, java.util.List, qz6):void");
    }

    public final void n(fk0 fk0Var, List list) {
        long j;
        ug4.b("Billing: Query product details finished " + fk0Var + ", " + list);
        if (fk0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zy8 zy8Var = (zy8) it.next();
                if (zy8Var.c.equals("telegram_premium")) {
                    l = zy8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = ex7.s5;
            if (z) {
                n = false;
                ex7.e().m(i, new Object[0]);
            }
            ex7.e().m(i, new Object[0]);
            return;
        }
        r();
        int i2 = this.j - 1;
        this.j = i2;
        if (i2 > 0) {
            if (i2 == 2) {
                j = 1000;
            } else {
                j = 10000;
            }
            nm.i3(new xj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, bk0 bk0Var) {
        if (j()) {
            xa8 xa8Var = new xa8((byte) 10, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ta9 ta9Var = (ta9) it.next();
                    if (!"play_pass_subs".equals(ta9Var.b)) {
                        hashSet.add(ta9Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    elg p = elg.p(list);
                    xa8Var.b = p;
                    if (p != null) {
                        this.d.c(new h39(xa8Var), new ag0(bk0Var, (byte) 4));
                        return;
                    }
                    ej6.j("Product list must be set to a non empty list.");
                    return;
                }
                ej6.j("All products should be of the same product type.");
                return;
            }
            ej6.j("Product list cannot be empty.");
            return;
        }
        rfe.b("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, o89 o89Var) {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        if (uj0.f(new vag(uj0Var, o89Var, str), 30000L, new trg(uj0Var, o89Var, (byte) 16), uj0Var.r(), uj0Var.e()) == null) {
            fk0 u = uj0Var.u();
            uj0Var.x(25, 9, u);
            rkg rkgVar = elg.b;
            o89Var.a(u, nng.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                gvg.a(this.c);
                if (!z21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
