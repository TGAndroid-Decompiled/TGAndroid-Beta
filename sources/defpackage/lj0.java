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
public final class lj0 implements ej0 {
    public static final s89 k;
    public static xw8 l;
    public static lj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final dj0 d;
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

    public lj0(Context context) {
        dj0 dj0Var;
        nk nkVar = new nk(context);
        nkVar.a = new Object();
        nkVar.c = this;
        if (context != null) {
            if (((lj0) nkVar.c) != null) {
                if (((yje) nkVar.a) != null) {
                    ((yje) nkVar.a).getClass();
                    lj0 lj0Var = (lj0) nkVar.c;
                    yje yjeVar = (yje) nkVar.a;
                    if (lj0Var != null) {
                        lj0 lj0Var2 = (lj0) nkVar.c;
                        if (nkVar.a()) {
                            dj0Var = new iwd(yjeVar, context, lj0Var2, nkVar);
                        } else {
                            dj0Var = new dj0(yjeVar, context, lj0Var2, nkVar);
                        }
                    } else if (nkVar.a()) {
                        dj0Var = new iwd(yjeVar, context, nkVar);
                    } else {
                        dj0Var = new dj0(yjeVar, context, nkVar);
                    }
                    this.d = dj0Var;
                    return;
                }
                jh6.j("Pending purchases for one-time products must be supported.");
                throw null;
            }
            jh6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        jh6.j("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(kh6.E(j, ','));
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

    public static lj0 h() {
        lj0 lj0Var = m;
        if (lj0Var == null) {
            lj0 lj0Var2 = new lj0(a.b);
            m = lj0Var2;
            return lj0Var2;
        }
        return lj0Var;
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
        dv7.e().m(dv7.o5, new Object[0]);
    }

    @Override
    public final void a(pj0 pj0Var) {
        mf4.b("Billing: Setup finished with result " + pj0Var);
        if (pj0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new hj0(this, (byte) 1));
            } catch (Exception e) {
                mf4.g(e, true);
            }
            p("inapp", new hj0(this, (byte) 2));
            p("subs", new hj0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    bm.f3((Runnable) arrayList.get(i));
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
        mf4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        bm.g3(new gj0(this, (byte) 1), i);
    }

    public final void c(String str, vv2 vv2Var) {
        this.a.put(str, vv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        mf4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            sv2 sv2Var = new sv2((byte) 0);
            sv2Var.b = b;
            this.d.a(sv2Var, new cf(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        jh6.j("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        rj0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        dj0 dj0Var = this.d;
        dj0Var.getClass();
        return dj0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, nj0 nj0Var, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                mf4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new ei(this, activity, k5Var, inputStorePaymentPurpose, list, nj0Var));
                return;
            }
            if (z) {
                mf4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = njc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(njc.h(i).e()).getBytes(xl1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(op9.k(i, "account-").getBytes(xl1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            mf4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            mf4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                mf4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            mf4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            mf4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            sd3 sd3Var = obj2;
            if (nj0Var != null) {
                ?? obj3 = new Object();
                obj3.c = (String) nj0Var.b;
                obj3.b = nj0Var.a;
                sd3Var = obj3;
            }
            dj0 dj0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((mj0) obj4) == null) {
                        jh6.j("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((mj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) sd3Var.c);
                if (!sd3Var.a && isEmpty2) {
                    jh6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) sd3Var.c;
                    obj6.a = sd3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = btd.p(arrayList);
                int i3 = dj0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    op9.s(f3, sb2);
                    return;
                }
                return;
            }
            jh6.j("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.pj0 r19, java.util.List r20, final defpackage.wx6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lj0.m(pj0, java.util.List, wx6):void");
    }

    public final void n(pj0 pj0Var, List list) {
        long j;
        mf4.b("Billing: Query product details finished " + pj0Var + ", " + list);
        if (pj0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                xw8 xw8Var = (xw8) it.next();
                if (xw8Var.c.equals("telegram_premium")) {
                    l = xw8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = dv7.o5;
            if (z) {
                n = false;
                dv7.e().m(i, new Object[0]);
            }
            dv7.e().m(i, new Object[0]);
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
            bm.g3(new gj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, kj0 kj0Var) {
        if (j()) {
            wl8 wl8Var = new wl8((byte) 5, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    s89 s89Var = (s89) it.next();
                    if (!"play_pass_subs".equals(s89Var.b)) {
                        hashSet.add(s89Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    btd p = btd.p(list);
                    wl8Var.b = p;
                    if (p != null) {
                        this.d.c(new n19(wl8Var), new lh0(kj0Var, (byte) 2));
                        return;
                    }
                    jh6.j("Product list must be set to a non empty list.");
                    return;
                }
                jh6.j("All products should be of the same product type.");
                return;
            }
            jh6.j("Product list cannot be empty.");
            return;
        }
        bqb.d("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, r69 r69Var) {
        dj0 dj0Var = this.d;
        dj0Var.getClass();
        if (dj0.f(new mid(dj0Var, r69Var, str), 30000L, new iw4(dj0Var, r69Var, (byte) 18), dj0Var.r(), dj0Var.e()) == null) {
            pj0 u = dj0Var.u();
            dj0Var.y(25, 9, u);
            psd psdVar = btd.b;
            r69Var.a(u, jvd.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                rj0.a(this.c);
                if (!o21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }
}
