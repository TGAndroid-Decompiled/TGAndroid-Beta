package defpackage;

import android.os.Parcel;
public final class nj0 {
    public byte a;
    public Object b;

    public nj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(dlf dlfVar) {
        String str;
        iwd iwdVar = (iwd) this.b;
        byte b = this.a;
        try {
            if (iwdVar.E != null) {
                ynd yndVar = iwdVar.E;
                String packageName = iwdVar.C.getPackageName();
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
                rvd rvdVar = new rvd(dlfVar);
                cnd cndVar = (cnd) yndVar;
                Parcel X = cndVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = and.a;
                X.writeStrongBinder(rvdVar);
                cndVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            iwdVar.F(95, 28, nxd.p);
            tud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            dlfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
