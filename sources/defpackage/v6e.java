package defpackage;

import android.os.Parcel;
public final class v6e {
    public byte a;
    public Object b;

    public v6e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(lyf lyfVar) {
        String str;
        t9e t9eVar = (t9e) this.b;
        byte b = this.a;
        try {
            if (t9eVar.E != null) {
                k1e k1eVar = t9eVar.E;
                String packageName = t9eVar.C.getPackageName();
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b != 5) {
                                if (b != 6) {
                                    str = "QUERY_PRODUCT_DETAILS_ASYNC";
                                } else {
                                    str = "START_CONNECTION";
                                }
                            } else {
                                str = "IS_FEATURE_SUPPORTED";
                            }
                        } else {
                            str = "CONSUME_ASYNC";
                        }
                    } else {
                        str = "ACKNOWLEDGE_PURCHASE";
                    }
                } else {
                    str = "LAUNCH_BILLING_FLOW";
                }
                d9e d9eVar = new d9e(lyfVar);
                o0e o0eVar = (o0e) k1eVar;
                Parcel X = o0eVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = m0e.a;
                X.writeStrongBinder(d9eVar);
                o0eVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            t9eVar.E(95, 28, zae.p);
            f8e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            lyfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
