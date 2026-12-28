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
    public static final a99 k;
    public static ix8 l;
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
        zkVar.a = new k4i((byte) 24);
        zkVar.c = this;
        if (context != null) {
            if (((ck0) zkVar.c) != null) {
                if (((k4i) zkVar.a) != null) {
                    ((k4i) zkVar.a).getClass();
                    ck0 ck0Var = (ck0) zkVar.c;
                    k4i k4iVar = (k4i) zkVar.a;
                    if (ck0Var != null) {
                        ck0 ck0Var2 = (ck0) zkVar.c;
                        if (zkVar.a()) {
                            uj0Var = new rkg(k4iVar, context, ck0Var2, zkVar);
                        } else {
                            uj0Var = new uj0(k4iVar, context, ck0Var2, zkVar);
                        }
                    } else if (zkVar.a()) {
                        uj0Var = new rkg(k4iVar, context, zkVar);
                    } else {
                        uj0Var = new uj0(k4iVar, context, zkVar);
                    }
                    this.d = uj0Var;
                    return;
                }
                ji6.l("Pending purchases for one-time products must be supported.");
                throw null;
            }
            ji6.l("Please provide a valid listener for purchases updates.");
            throw null;
        }
        ji6.l("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(ki6.E(j, ','));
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
        yv7.e().m(yv7.s5, new Object[0]);
    }

    @Override
    public final void a(fk0 fk0Var) {
        tg4.b("Billing: Setup finished with result " + fk0Var);
        if (fk0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new yj0(this, (byte) 1));
            } catch (Exception e) {
                tg4.g(e, true);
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
        tg4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        nm.i3(new xj0(this, (byte) 1), i);
    }

    public final void c(String str, ov2 ov2Var) {
        this.a.put(str, ov2Var);
    }

    public final void d(Purchase purchase, m8c m8cVar, Runnable runnable) {
        if (!(m8cVar instanceof o8c) && !(m8cVar instanceof p8c) && !(m8cVar instanceof u8c) && !(m8cVar instanceof s8c) && !(m8cVar instanceof q8c) && !(m8cVar instanceof t8c) && !(m8cVar instanceof n8c)) {
            return;
        }
        tg4.b("BillingController consumeGiftPurchase " + m8cVar + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            lv2 lv2Var = new lv2((byte) 0);
            lv2Var.b = b;
            this.d.a(lv2Var, new ag(m8cVar, purchase, runnable, (byte) 4));
            return;
        }
        ji6.l("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        srg.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        return uj0Var.o();
    }

    public final void k(Activity activity, j5 j5Var, m8c m8cVar, List list) {
        l(activity, j5Var, m8cVar, list, null, false);
    }

    public final void l(Activity activity, j5 j5Var, m8c m8cVar, List list, thg thgVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((m8cVar instanceof o8c) || (m8cVar instanceof u8c) || (m8cVar instanceof s8c)) && !z) {
                tg4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new ui(this, activity, j5Var, m8cVar, list, thgVar));
                return;
            }
            if (z) {
                tg4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = b6f.h(j5Var.a).o();
            int i = j5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(b6f.h(i).e()).getBytes(am1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(emb.j(i, "account-").getBytes(am1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            tg4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + m8cVar);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            tg4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + m8cVar);
            ?? tLObject = new TLObject();
            tLObject.b = nextLong;
            tLObject.a = 1;
            tLObject.c = m8cVar;
            SerializedData serializedData2 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData2);
            String f2 = Utilities.f(serializedData2.toByteArray());
            serializedData2.cleanup();
            Object obj = null;
            if (tLObject.getObjectSize() > 28) {
                tg4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            tg4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            tg4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            zd3 zd3Var = obj2;
            if (thgVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) thgVar.b;
                obj3.b = thgVar.a;
                zd3Var = obj3;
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
                        ji6.l("ProductDetailsParams cannot be null.");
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
                boolean isEmpty2 = TextUtils.isEmpty((String) zd3Var.c);
                if (!zd3Var.a && isEmpty2) {
                    ji6.l("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) zd3Var.c;
                    obj6.a = zd3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = khg.p(arrayList);
                int i3 = uj0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    g59.r(f3, sb2);
                    return;
                }
                return;
            }
            ji6.l("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.fk0 r19, java.util.List r20, final defpackage.jy6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.m(fk0, java.util.List, jy6):void");
    }

    public final void n(fk0 fk0Var, List list) {
        long j;
        tg4.b("Billing: Query product details finished " + fk0Var + ", " + list);
        if (fk0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ix8 ix8Var = (ix8) it.next();
                if (ix8Var.c.equals("telegram_premium")) {
                    l = ix8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = yv7.s5;
            if (z) {
                n = false;
                yv7.e().m(i, new Object[0]);
            }
            yv7.e().m(i, new Object[0]);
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
            f98 f98Var = new f98((byte) 10, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a99 a99Var = (a99) it.next();
                    if (!"play_pass_subs".equals(a99Var.b)) {
                        hashSet.add(a99Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    khg p = khg.p(list);
                    f98Var.b = p;
                    if (p != null) {
                        this.d.c(new q19(f98Var), new ag0(bk0Var, (byte) 4));
                        return;
                    }
                    ji6.l("Product list must be set to a non empty list.");
                    return;
                }
                ji6.l("All products should be of the same product type.");
                return;
            }
            ji6.l("Product list cannot be empty.");
            return;
        }
        vce.b("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, v69 v69Var) {
        uj0 uj0Var = this.d;
        uj0Var.getClass();
        if (uj0.f(new b7g(uj0Var, v69Var, str), 30000L, new zng(uj0Var, v69Var, (byte) 16), uj0Var.r(), uj0Var.e()) == null) {
            fk0 u = uj0Var.u();
            uj0Var.x(25, 9, u);
            xgg xggVar = khg.b;
            v69Var.a(u, tjg.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                srg.a(this.c);
                if (!y21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
