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
public final class aj0 implements ti0 {
    public static final u59 k;
    public static gu8 l;
    public static aj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final si0 d;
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

    public aj0(Context context) {
        si0 si0Var;
        ak akVar = new ak(context);
        akVar.a = new Object();
        akVar.c = this;
        if (context != null) {
            if (((aj0) akVar.c) != null) {
                if (((lhe) akVar.a) != null) {
                    ((lhe) akVar.a).getClass();
                    aj0 aj0Var = (aj0) akVar.c;
                    lhe lheVar = (lhe) akVar.a;
                    if (aj0Var != null) {
                        aj0 aj0Var2 = (aj0) akVar.c;
                        if (akVar.a()) {
                            si0Var = new vtd(lheVar, context, aj0Var2, akVar);
                        } else {
                            si0Var = new si0(lheVar, context, aj0Var2, akVar);
                        }
                    } else if (akVar.a()) {
                        si0Var = new vtd(lheVar, context, akVar);
                    } else {
                        si0Var = new si0(lheVar, context, akVar);
                    }
                    this.d = si0Var;
                    return;
                }
                of6.i("Pending purchases for one-time products must be supported.");
                throw null;
            }
            of6.i("Please provide a valid listener for purchases updates.");
            throw null;
        }
        of6.i("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(pf6.E(j, ','));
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

    public static aj0 h() {
        aj0 aj0Var = m;
        if (aj0Var == null) {
            aj0 aj0Var2 = new aj0(a.b);
            m = aj0Var2;
            return aj0Var2;
        }
        return aj0Var;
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
        es7.e().m(es7.m5, new Object[0]);
    }

    @Override
    public final void a(ej0 ej0Var) {
        ve4.b("Billing: Setup finished with result " + ej0Var);
        if (ej0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new wi0(this, (byte) 1));
            } catch (Exception e) {
                ve4.g(e, true);
            }
            p("inapp", new wi0(this, (byte) 2));
            p("subs", new wi0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ol.d3((Runnable) arrayList.get(i));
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
        ve4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        ol.e3(new vi0(this, (byte) 1), i);
    }

    public final void c(String str, lv2 lv2Var) {
        this.a.put(str, lv2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        ve4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new pe(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        of6.i("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        gj0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        si0 si0Var = this.d;
        si0Var.getClass();
        return si0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, cj0 cj0Var, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                ve4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new rh(this, activity, k5Var, inputStorePaymentPurpose, list, cj0Var));
                return;
            }
            if (z) {
                ve4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = ygc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(ygc.h(i).e()).getBytes(ml1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(dn9.k(i, "account-").getBytes(ml1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            ve4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            ve4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                ve4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            ve4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            ve4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            hd3 hd3Var = obj2;
            if (cj0Var != null) {
                ?? obj3 = new Object();
                obj3.c = (String) cj0Var.b;
                obj3.b = cj0Var.a;
                hd3Var = obj3;
            }
            si0 si0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((bj0) obj4) == null) {
                        of6.i("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((bj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) hd3Var.c);
                if (!hd3Var.a && isEmpty2) {
                    of6.i("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) hd3Var.c;
                    obj6.a = hd3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = pqd.p(arrayList);
                int i3 = si0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    dn9.s(f3, sb2);
                    return;
                }
                return;
            }
            of6.i("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.ej0 r19, java.util.List r20, final defpackage.aw6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj0.m(ej0, java.util.List, aw6):void");
    }

    public final void n(ej0 ej0Var, List list) {
        long j;
        ve4.b("Billing: Query product details finished " + ej0Var + ", " + list);
        if (ej0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                gu8 gu8Var = (gu8) it.next();
                if (gu8Var.c.equals("telegram_premium")) {
                    l = gu8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = es7.m5;
            if (z) {
                n = false;
                es7.e().m(i, new Object[0]);
            }
            es7.e().m(i, new Object[0]);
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
            ol.e3(new vi0(this, (byte) 0), j);
        }
    }

    public final void o(List list, zi0 zi0Var) {
        if (j()) {
            gw8 gw8Var = new gw8((byte) 2);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    u59 u59Var = (u59) it.next();
                    if (!"play_pass_subs".equals(u59Var.b)) {
                        hashSet.add(u59Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    pqd p = pqd.p(list);
                    gw8Var.b = p;
                    if (p != null) {
                        this.d.c(new v59(gw8Var), new ah0(zi0Var, (byte) 2));
                        return;
                    }
                    of6.i("Product list must be set to a non empty list.");
                    return;
                }
                of6.i("All products should be of the same product type.");
                return;
            }
            of6.i("Product list cannot be empty.");
            return;
        }
        knb.g("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, r39 r39Var) {
        si0 si0Var = this.d;
        si0Var.getClass();
        if (si0.f(new zfd(si0Var, r39Var, str), 30000L, new pv4(si0Var, r39Var, (byte) 18), si0Var.r(), si0Var.e()) == null) {
            ej0 u = si0Var.u();
            si0Var.y(25, 9, u);
            dqd dqdVar = pqd.b;
            r39Var.a(u, xsd.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                gj0.a(this.c);
                if (!d21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
