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
public final class mj0 implements fj0 {
    public static final j89 k;
    public static ow8 l;
    public static mj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final ej0 d;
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

    public mj0(Context context) {
        ej0 ej0Var;
        mk mkVar = new mk(context);
        mkVar.a = new Object();
        mkVar.c = this;
        if (context != null) {
            if (((mj0) mkVar.c) != null) {
                if (((rje) mkVar.a) != null) {
                    ((rje) mkVar.a).getClass();
                    mj0 mj0Var = (mj0) mkVar.c;
                    rje rjeVar = (rje) mkVar.a;
                    if (mj0Var != null) {
                        mj0 mj0Var2 = (mj0) mkVar.c;
                        if (mkVar.a()) {
                            ej0Var = new bwd(rjeVar, context, mj0Var2, mkVar);
                        } else {
                            ej0Var = new ej0(rjeVar, context, mj0Var2, mkVar);
                        }
                    } else if (mkVar.a()) {
                        ej0Var = new bwd(rjeVar, context, mkVar);
                    } else {
                        ej0Var = new ej0(rjeVar, context, mkVar);
                    }
                    this.d = ej0Var;
                    return;
                }
                ih6.i("Pending purchases for one-time products must be supported.");
                throw null;
            }
            ih6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        ih6.i("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(jh6.E(j, ','));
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

    public static mj0 h() {
        mj0 mj0Var = m;
        if (mj0Var == null) {
            mj0 mj0Var2 = new mj0(a.b);
            m = mj0Var2;
            return mj0Var2;
        }
        return mj0Var;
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
        ru7.e().m(ru7.o5, new Object[0]);
    }

    @Override
    public final void a(qj0 qj0Var) {
        lf4.b("Billing: Setup finished with result " + qj0Var);
        if (qj0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new ij0(this, (byte) 1));
            } catch (Exception e) {
                lf4.g(e, true);
            }
            p("inapp", new ij0(this, (byte) 2));
            p("subs", new ij0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    am.f3((Runnable) arrayList.get(i));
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
        lf4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        am.g3(new hj0(this, (byte) 1), i);
    }

    public final void c(String str, tv2 tv2Var) {
        this.a.put(str, tv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        lf4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            qv2 qv2Var = new qv2((byte) 0);
            qv2Var.b = b;
            this.d.a(qv2Var, new bf(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        ih6.i("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        sj0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        return ej0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, oj0 oj0Var, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                lf4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new di(this, activity, k5Var, inputStorePaymentPurpose, list, oj0Var));
                return;
            }
            if (z) {
                lf4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = djc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(djc.h(i).e()).getBytes(ul1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(gp9.k(i, "account-").getBytes(ul1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            lf4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            lf4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                lf4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            lf4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            lf4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            qd3 qd3Var = obj2;
            if (oj0Var != null) {
                ?? obj3 = new Object();
                obj3.c = (String) oj0Var.b;
                obj3.b = oj0Var.a;
                qd3Var = obj3;
            }
            ej0 ej0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((nj0) obj4) == null) {
                        ih6.i("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((nj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) qd3Var.c);
                if (!qd3Var.a && isEmpty2) {
                    ih6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) qd3Var.c;
                    obj6.a = qd3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = vsd.p(arrayList);
                int i3 = ej0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    gp9.s(f3, sb2);
                    return;
                }
                return;
            }
            ih6.i("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.qj0 r19, java.util.List r20, final defpackage.kx6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj0.m(qj0, java.util.List, kx6):void");
    }

    public final void n(qj0 qj0Var, List list) {
        long j;
        lf4.b("Billing: Query product details finished " + qj0Var + ", " + list);
        if (qj0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ow8 ow8Var = (ow8) it.next();
                if (ow8Var.c.equals("telegram_premium")) {
                    l = ow8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = ru7.o5;
            if (z) {
                n = false;
                ru7.e().m(i, new Object[0]);
            }
            ru7.e().m(i, new Object[0]);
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
            am.g3(new hj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, lj0 lj0Var) {
        if (j()) {
            tf8 tf8Var = new tf8((byte) 8);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    j89 j89Var = (j89) it.next();
                    if (!"play_pass_subs".equals(j89Var.b)) {
                        hashSet.add(j89Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    vsd p = vsd.p(list);
                    tf8Var.b = p;
                    if (p != null) {
                        this.d.c(new fu8(tf8Var), new mh0(lj0Var, (byte) 2));
                        return;
                    }
                    ih6.i("Product list must be set to a non empty list.");
                    return;
                }
                ih6.i("All products should be of the same product type.");
                return;
            }
            ih6.i("Product list cannot be empty.");
            return;
        }
        xpb.d("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, h69 h69Var) {
        ej0 ej0Var = this.d;
        ej0Var.getClass();
        if (ej0.f(new eid(ej0Var, h69Var, str), 30000L, new gw4(ej0Var, h69Var, (byte) 18), ej0Var.r(), ej0Var.e()) == null) {
            qj0 u = ej0Var.u();
            ej0Var.y(25, 9, u);
            jsd jsdVar = vsd.b;
            h69Var.a(u, dvd.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                sj0.a(this.c);
                if (!o21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
