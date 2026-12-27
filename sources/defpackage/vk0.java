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
public final class vk0 implements ok0 {
    public static final zh9 k;
    public static w59 l;
    public static vk0 m;
    public static boolean n;
    public static NumberFormat o;
    public final nk0 d;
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
        r53 r53Var = new r53();
        r53Var.c = "subs";
        r53Var.b = "telegram_premium";
        k = r53Var.a();
    }

    public vk0(Context context) {
        nk0 nk0Var;
        ml mlVar = new ml(context);
        mlVar.a = new Object();
        mlVar.c = this;
        if (context != null) {
            if (((vk0) mlVar.c) != null) {
                if (((ju7) mlVar.a) != null) {
                    ((ju7) mlVar.a).getClass();
                    vk0 vk0Var = (vk0) mlVar.c;
                    ju7 ju7Var = (ju7) mlVar.a;
                    if (vk0Var != null) {
                        vk0 vk0Var2 = (vk0) mlVar.c;
                        if (mlVar.a()) {
                            nk0Var = new juf(ju7Var, context, vk0Var2, mlVar);
                        } else {
                            nk0Var = new nk0(ju7Var, context, vk0Var2, mlVar);
                        }
                    } else if (mlVar.a()) {
                        nk0Var = new juf(ju7Var, context, mlVar);
                    } else {
                        nk0Var = new nk0(ju7Var, context, mlVar);
                    }
                    this.d = nk0Var;
                    return;
                }
                po6.j("Pending purchases for one-time products must be supported.");
                throw null;
            }
            po6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        po6.j("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(qo6.E(j, ','));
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

    public static vk0 h() {
        vk0 vk0Var = m;
        if (vk0Var == null) {
            vk0 vk0Var2 = new vk0(a.b);
            m = vk0Var2;
            return vk0Var2;
        }
        return vk0Var;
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
        e38.e().m(e38.s5, new Object[0]);
    }

    @Override
    public final void a(yk0 yk0Var) {
        mk4.b("Billing: Setup finished with result " + yk0Var);
        if (yk0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new rk0(this, (byte) 1));
            } catch (Exception e) {
                mk4.g(e, true);
            }
            p("inapp", new rk0(this, (byte) 2));
            p("subs", new rk0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    an.h3((Runnable) arrayList.get(i));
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
        mk4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        an.i3(new qk0(this, (byte) 1), i);
    }

    public final void c(String str, gy2 gy2Var) {
        this.a.put(str, gy2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        mk4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            dy2 dy2Var = new dy2((byte) 0);
            dy2Var.b = b;
            this.d.a(dy2Var, new dg(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        po6.j("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        al0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        nk0 nk0Var = this.d;
        nk0Var.getClass();
        return nk0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, lrf lrfVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                mk4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new ej(this, activity, k5Var, inputStorePaymentPurpose, list, lrfVar));
                return;
            }
            if (z) {
                mk4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = mfe.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(mfe.h(i).e()).getBytes(ln1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(ayb.i(i, "account-").getBytes(ln1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            mk4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            mk4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                mk4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            mk4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            mk4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            vg3 vg3Var = obj2;
            if (lrfVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) lrfVar.b;
                obj3.b = lrfVar.a;
                vg3Var = obj3;
            }
            nk0 nk0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((wk0) obj4) == null) {
                        po6.j("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((wk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) vg3Var.c);
                if (!vg3Var.a && isEmpty2) {
                    po6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) vg3Var.c;
                    obj6.a = vg3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = crf.p(arrayList);
                int i3 = nk0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    de9.r(f3, sb2);
                    return;
                }
                return;
            }
            po6.j("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.yk0 r19, java.util.List r20, final defpackage.h57 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk0.m(yk0, java.util.List, h57):void");
    }

    public final void n(yk0 yk0Var, List list) {
        long j;
        mk4.b("Billing: Query product details finished " + yk0Var + ", " + list);
        if (yk0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w59 w59Var = (w59) it.next();
                if (w59Var.c.equals("telegram_premium")) {
                    l = w59Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = e38.s5;
            if (z) {
                n = false;
                e38.e().m(i, new Object[0]);
            }
            e38.e().m(i, new Object[0]);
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
            an.i3(new qk0(this, (byte) 0), j);
        }
    }

    public final void o(List list, uk0 uk0Var) {
        if (j()) {
            kc5 kc5Var = new kc5((byte) 22);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zh9 zh9Var = (zh9) it.next();
                    if (!"play_pass_subs".equals(zh9Var.b)) {
                        hashSet.add(zh9Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    crf p = crf.p(list);
                    kc5Var.b = p;
                    if (p != null) {
                        this.d.c(new zl8(kc5Var), new tg0(uk0Var, (byte) 4));
                        return;
                    }
                    po6.j("Product list must be set to a non empty list.");
                    return;
                }
                po6.j("All products should be of the same product type.");
                return;
            }
            po6.j("Product list cannot be empty.");
            return;
        }
        dld.b("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, vf9 vf9Var) {
        nk0 nk0Var = this.d;
        nk0Var.getClass();
        if (nk0.f(new ugf(nk0Var, vf9Var, str), 30000L, new sxf(nk0Var, vf9Var, (byte) 16), nk0Var.r(), nk0Var.e()) == null) {
            yk0 u = nk0Var.u();
            nk0Var.x(25, 9, u);
            qqf qqfVar = crf.b;
            vf9Var.a(u, ltf.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                al0.a(this.c);
                if (!a41.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }
}
