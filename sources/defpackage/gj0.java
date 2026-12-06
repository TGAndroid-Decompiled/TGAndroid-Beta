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
public final class gj0 implements zi0 {
    public static final m79 k;
    public static sv8 l;
    public static gj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final yi0 d;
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

    public gj0(Context context) {
        yi0 yi0Var;
        hk hkVar = new hk(context);
        hkVar.a = new Object();
        hkVar.c = this;
        if (context != null) {
            if (((gj0) hkVar.c) != null) {
                if (((fje) hkVar.a) != null) {
                    ((fje) hkVar.a).getClass();
                    gj0 gj0Var = (gj0) hkVar.c;
                    fje fjeVar = (fje) hkVar.a;
                    if (gj0Var != null) {
                        gj0 gj0Var2 = (gj0) hkVar.c;
                        if (hkVar.a()) {
                            yi0Var = new pvd(fjeVar, context, gj0Var2, hkVar);
                        } else {
                            yi0Var = new yi0(fjeVar, context, gj0Var2, hkVar);
                        }
                    } else if (hkVar.a()) {
                        yi0Var = new pvd(fjeVar, context, hkVar);
                    } else {
                        yi0Var = new yi0(fjeVar, context, hkVar);
                    }
                    this.d = yi0Var;
                    return;
                }
                eg6.i("Pending purchases for one-time products must be supported.");
                throw null;
            }
            eg6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        eg6.i("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(fg6.E(j, ','));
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

    public static gj0 h() {
        gj0 gj0Var = m;
        if (gj0Var == null) {
            gj0 gj0Var2 = new gj0(a.b);
            m = gj0Var2;
            return gj0Var2;
        }
        return gj0Var;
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
        yt7.e().m(yt7.o5, new Object[0]);
    }

    @Override
    public final void a(kj0 kj0Var) {
        if4.b("Billing: Setup finished with result " + kj0Var);
        if (kj0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new cj0(this, (byte) 1));
            } catch (Exception e) {
                if4.g(e, true);
            }
            p("inapp", new cj0(this, (byte) 2));
            p("subs", new cj0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ul.e3((Runnable) arrayList.get(i));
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
        if4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        ul.f3(new bj0(this, (byte) 1), i);
    }

    public final void c(String str, pv2 pv2Var) {
        this.a.put(str, pv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        if4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new we(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        eg6.i("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        mj0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        yi0 yi0Var = this.d;
        yi0Var.getClass();
        return yi0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, ij0 ij0Var, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                if4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new yh(this, activity, k5Var, inputStorePaymentPurpose, list, ij0Var));
                return;
            }
            if (z) {
                if4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = uic.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(uic.h(i).e()).getBytes(sl1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(to9.k(i, "account-").getBytes(sl1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            if4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            if4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                if4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            if4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            if4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            nd3 nd3Var = obj2;
            if (ij0Var != null) {
                ?? obj3 = new Object();
                obj3.c = (String) ij0Var.b;
                obj3.b = ij0Var.a;
                nd3Var = obj3;
            }
            yi0 yi0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((hj0) obj4) == null) {
                        eg6.i("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((hj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) nd3Var.c);
                if (!nd3Var.a && isEmpty2) {
                    eg6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) nd3Var.c;
                    obj6.a = nd3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = jsd.p(arrayList);
                int i3 = yi0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    to9.s(f3, sb2);
                    return;
                }
                return;
            }
            eg6.i("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.kj0 r19, java.util.List r20, final defpackage.rw6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj0.m(kj0, java.util.List, rw6):void");
    }

    public final void n(kj0 kj0Var, List list) {
        long j;
        if4.b("Billing: Query product details finished " + kj0Var + ", " + list);
        if (kj0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sv8 sv8Var = (sv8) it.next();
                if (sv8Var.c.equals("telegram_premium")) {
                    l = sv8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = yt7.o5;
            if (z) {
                n = false;
                yt7.e().m(i, new Object[0]);
            }
            yt7.e().m(i, new Object[0]);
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
            ul.f3(new bj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, fj0 fj0Var) {
        if (j()) {
            n59 n59Var = new n59((byte) 1, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m79 m79Var = (m79) it.next();
                    if (!"play_pass_subs".equals(m79Var.b)) {
                        hashSet.add(m79Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    jsd p = jsd.p(list);
                    n59Var.b = p;
                    if (p != null) {
                        this.d.c(new xu4(n59Var), new wh0(fj0Var, (byte) 1));
                        return;
                    }
                    eg6.i("Product list must be set to a non empty list.");
                    return;
                }
                eg6.i("All products should be of the same product type.");
                return;
            }
            eg6.i("Product list cannot be empty.");
            return;
        }
        fpb.c("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, j59 j59Var) {
        yi0 yi0Var = this.d;
        yi0Var.getClass();
        if (yi0.f(new thd(yi0Var, j59Var, str), 30000L, new dw4(yi0Var, j59Var, (byte) 18), yi0Var.r(), yi0Var.e()) == null) {
            kj0 u = yi0Var.u();
            yi0Var.y(25, 9, u);
            xrd xrdVar = jsd.b;
            j59Var.a(u, rud.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                mj0.a(this.c);
                if (!j21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
