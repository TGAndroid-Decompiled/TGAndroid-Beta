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
import org.telegram.tgnet.TLRPC;
public final class dj0 implements wi0 {
    public static final a39 k;
    public static kr8 l;
    public static dj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final vi0 d;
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

    public dj0(Context context) {
        vi0 vi0Var;
        tk tkVar = new tk(context);
        tkVar.a = new Object();
        tkVar.c = this;
        if (context != null) {
            if (((dj0) tkVar.c) != null) {
                if (((dee) tkVar.a) != null) {
                    ((dee) tkVar.a).getClass();
                    dj0 dj0Var = (dj0) tkVar.c;
                    dee deeVar = (dee) tkVar.a;
                    if (dj0Var != null) {
                        dj0 dj0Var2 = (dj0) tkVar.c;
                        if (tkVar.a()) {
                            vi0Var = new lqd(deeVar, context, dj0Var2, tkVar);
                        } else {
                            vi0Var = new vi0(deeVar, context, dj0Var2, tkVar);
                        }
                    } else if (tkVar.a()) {
                        vi0Var = new lqd(deeVar, context, tkVar);
                    } else {
                        vi0Var = new vi0(deeVar, context, tkVar);
                    }
                    this.d = vi0Var;
                    return;
                }
                no5.i("Pending purchases for one-time products must be supported.");
                throw null;
            }
            no5.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        no5.i("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(nd6.E(j, ','));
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

    public static dj0 h() {
        dj0 dj0Var = m;
        if (dj0Var == null) {
            dj0 dj0Var2 = new dj0(a.b);
            m = dj0Var2;
            return dj0Var2;
        }
        return dj0Var;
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
        op7.e().m(op7.m5, new Object[0]);
    }

    @Override
    public final void a(gj0 gj0Var) {
        fd4.b("Billing: Setup finished with result " + gj0Var);
        if (gj0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new zi0(this, (byte) 1));
            } catch (Exception e) {
                fd4.g(e, true);
            }
            p("inapp", new zi0(this, (byte) 2));
            p("subs", new zi0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    hm.c3((Runnable) arrayList.get(i));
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
        fd4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        hm.d3(new yi0(this, (byte) 1), i);
    }

    public final void c(String str, uu2 uu2Var) {
        this.a.put(str, uu2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        fd4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new jf(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        no5.i("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        ij0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        vi0 vi0Var = this.d;
        vi0Var.getClass();
        return vi0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nnd nndVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                fd4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new ki(this, activity, k5Var, inputStorePaymentPurpose, list, nndVar));
                return;
            }
            if (z) {
                fd4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = aec.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(aec.h(i).e()).getBytes(ll1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(mk9.k(i, "account-").getBytes(ll1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            fd4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            fd4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
            ?? tLObject = new TLObject();
            tLObject.b = nextLong;
            tLObject.a = 1;
            tLObject.c = inputStorePaymentPurpose;
            SerializedData serializedData2 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData2);
            String f2 = Utilities.f(serializedData2.toByteArray());
            serializedData2.cleanup();
            Object obj = null;
            if (tLObject.getObjectSize() > 28) {
                fd4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            fd4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            fd4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            qc3 qc3Var = obj2;
            if (nndVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) nndVar.b;
                obj3.b = nndVar.a;
                qc3Var = obj3;
            }
            vi0 vi0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((ej0) obj4) == null) {
                        no5.i("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((ej0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) qc3Var.c);
                if (!qc3Var.a && isEmpty2) {
                    no5.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) qc3Var.c;
                    obj6.a = qc3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = end.p(arrayList);
                int i3 = vi0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    mk9.s(f3, sb2);
                    return;
                }
                return;
            }
            no5.i("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.gj0 r19, java.util.List r20, final defpackage.bu6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj0.m(gj0, java.util.List, bu6):void");
    }

    public final void n(gj0 gj0Var, List list) {
        long j;
        fd4.b("Billing: Query product details finished " + gj0Var + ", " + list);
        if (gj0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                kr8 kr8Var = (kr8) it.next();
                if (kr8Var.c.equals("telegram_premium")) {
                    l = kr8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = op7.m5;
            if (z) {
                n = false;
                op7.e().m(i, new Object[0]);
            }
            op7.e().m(i, new Object[0]);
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
            hm.d3(new yi0(this, (byte) 0), j);
        }
    }

    public final void o(List list, cj0 cj0Var) {
        if (j()) {
            a54 a54Var = new a54((byte) 28, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a39 a39Var = (a39) it.next();
                    if (!"play_pass_subs".equals(a39Var.b)) {
                        hashSet.add(a39Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    end p = end.p(list);
                    a54Var.b = p;
                    if (p != null) {
                        this.d.c(new e29(a54Var), new zg0(cj0Var, (byte) 3));
                        return;
                    }
                    no5.i("Product list must be set to a non empty list.");
                    return;
                }
                no5.i("All products should be of the same product type.");
                return;
            }
            no5.i("Product list cannot be empty.");
            return;
        }
        okb.g("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, v09 v09Var) {
        vi0 vi0Var = this.d;
        vi0Var.getClass();
        if (vi0.f(new qcd(vi0Var, v09Var, str), 30000L, new zt4(vi0Var, v09Var, (byte) 18), vi0Var.r(), vi0Var.e()) == null) {
            gj0 u = vi0Var.u();
            vi0Var.x(25, 9, u);
            smd smdVar = end.b;
            v09Var.a(u, npd.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                ij0.a(this.c);
                if (!f21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
