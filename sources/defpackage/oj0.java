package defpackage;

import android.os.Parcel;
public final class oj0 {
    public byte a;
    public Object b;

    public oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(zmf zmfVar) {
        String str;
        fyd fydVar = (fyd) this.b;
        byte b = this.a;
        try {
            if (fydVar.E != null) {
                vpd vpdVar = fydVar.E;
                String packageName = fydVar.C.getPackageName();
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
                oxd oxdVar = new oxd(zmfVar);
                zod zodVar = (zod) vpdVar;
                Parcel X = zodVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = xod.a;
                X.writeStrongBinder(oxdVar);
                zodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            fydVar.F(95, 28, kzd.p);
            qwd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            zmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
