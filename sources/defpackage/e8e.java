package defpackage;

import android.os.Parcel;
public final class e8e {
    public byte a;
    public Object b;

    public e8e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(uzf uzfVar) {
        String str;
        cbe cbeVar = (cbe) this.b;
        byte b = this.a;
        try {
            if (cbeVar.E != null) {
                t2e t2eVar = cbeVar.E;
                String packageName = cbeVar.C.getPackageName();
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
                mae maeVar = new mae(uzfVar);
                x1e x1eVar = (x1e) t2eVar;
                Parcel X = x1eVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = v1e.a;
                X.writeStrongBinder(maeVar);
                x1eVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            cbeVar.E(95, 28, hce.p);
            o9e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            uzfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
