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
public final class di0 implements wh0 {
    public static final s29 k;
    public static cr8 l;
    public static di0 m;
    public static boolean n;
    public static NumberFormat o;
    public final vh0 d;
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

    public di0(Context context) {
        vh0 vh0Var;
        sj sjVar = new sj(context);
        sjVar.a = new Object();
        sjVar.c = this;
        if (context != null) {
            if (((di0) sjVar.c) != null) {
                if (((pde) sjVar.a) != null) {
                    ((pde) sjVar.a).getClass();
                    di0 di0Var = (di0) sjVar.c;
                    pde pdeVar = (pde) sjVar.a;
                    if (di0Var != null) {
                        di0 di0Var2 = (di0) sjVar.c;
                        if (sjVar.a()) {
                            vh0Var = new zpd(pdeVar, context, di0Var2, sjVar);
                        } else {
                            vh0Var = new vh0(pdeVar, context, di0Var2, sjVar);
                        }
                    } else if (sjVar.a()) {
                        vh0Var = new zpd(pdeVar, context, sjVar);
                    } else {
                        vh0Var = new vh0(pdeVar, context, sjVar);
                    }
                    this.d = vh0Var;
                    return;
                }
                kr5.i("Pending purchases for one-time products must be supported.");
                throw null;
            }
            kr5.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        kr5.i("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(sc6.E(j, ','));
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

    public static di0 h() {
        di0 di0Var = m;
        if (di0Var == null) {
            di0 di0Var2 = new di0(a.b);
            m = di0Var2;
            return di0Var2;
        }
        return di0Var;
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
        ep7.e().m(ep7.m5, new Object[0]);
    }

    @Override
    public final void a(gi0 gi0Var) {
        yc4.b("Billing: Setup finished with result " + gi0Var);
        if (gi0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new zh0(this, (byte) 1));
            } catch (Exception e) {
                yc4.g(e, true);
            }
            p("inapp", new zh0(this, (byte) 2));
            p("subs", new zh0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    gl.d3((Runnable) arrayList.get(i));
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
        yc4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        gl.e3(new yh0(this, (byte) 1), i);
    }

    public final void c(String str, yt2 yt2Var) {
        this.a.put(str, yt2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        yc4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            vt2 vt2Var = new vt2((byte) 0);
            vt2Var.b = b;
            this.d.a(vt2Var, new he(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        kr5.i("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        ii0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        vh0 vh0Var = this.d;
        vh0Var.getClass();
        return vh0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, bnd bndVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                yc4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new jh(this, activity, k5Var, inputStorePaymentPurpose, list, bndVar));
                return;
            }
            if (z) {
                yc4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = pdc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(pdc.h(i).e()).getBytes(nk1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(ck9.k(i, "account-").getBytes(nk1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            yc4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            yc4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                yc4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            yc4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            yc4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            rb3 rb3Var = obj2;
            if (bndVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) bndVar.b;
                obj3.b = bndVar.a;
                rb3Var = obj3;
            }
            vh0 vh0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((ei0) obj4) == null) {
                        kr5.i("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((ei0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) rb3Var.c);
                if (!rb3Var.a && isEmpty2) {
                    kr5.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) rb3Var.c;
                    obj6.a = rb3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = smd.p(arrayList);
                int i3 = vh0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    ck9.s(f3, sb2);
                    return;
                }
                return;
            }
            kr5.i("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.gi0 r19, java.util.List r20, final defpackage.ht6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di0.m(gi0, java.util.List, ht6):void");
    }

    public final void n(gi0 gi0Var, List list) {
        long j;
        yc4.b("Billing: Query product details finished " + gi0Var + ", " + list);
        if (gi0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cr8 cr8Var = (cr8) it.next();
                if (cr8Var.c.equals("telegram_premium")) {
                    l = cr8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = ep7.m5;
            if (z) {
                n = false;
                ep7.e().m(i, new Object[0]);
            }
            ep7.e().m(i, new Object[0]);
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
            gl.e3(new yh0(this, (byte) 0), j);
        }
    }

    public final void o(List list, ci0 ci0Var) {
        if (j()) {
            r29 r29Var = new r29((byte) 0);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    s29 s29Var = (s29) it.next();
                    if (!"play_pass_subs".equals(s29Var.b)) {
                        hashSet.add(s29Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    smd p = smd.p(list);
                    r29Var.b = p;
                    if (p != null) {
                        this.d.c(new t29(r29Var), new tg0(ci0Var, (byte) 1));
                        return;
                    }
                    kr5.i("Product list must be set to a non empty list.");
                    return;
                }
                kr5.i("All products should be of the same product type.");
                return;
            }
            kr5.i("Product list cannot be empty.");
            return;
        }
        wtb.i("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, n09 n09Var) {
        vh0 vh0Var = this.d;
        vh0Var.getClass();
        if (vh0.f(new ecd(vh0Var, n09Var, str), 30000L, new ut4(vh0Var, n09Var, (byte) 18), vh0Var.r(), vh0Var.e()) == null) {
            gi0 u = vh0Var.u();
            vh0Var.x(25, 9, u);
            gmd gmdVar = smd.b;
            n09Var.a(u, bpd.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                ii0.a(this.c);
                if (!g11.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
