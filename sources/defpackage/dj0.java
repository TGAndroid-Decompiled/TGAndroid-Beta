package defpackage;

import android.os.Parcel;
public final class dj0 {
    public byte a;
    public Object b;

    public dj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ekf ekfVar) {
        String str;
        kvd kvdVar = (kvd) this.b;
        byte b = this.a;
        try {
            if (kvdVar.E != null) {
                and andVar = kvdVar.E;
                String packageName = kvdVar.C.getPackageName();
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
                uud uudVar = new uud(ekfVar);
                emd emdVar = (emd) andVar;
                Parcel X = emdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = cmd.a;
                X.writeStrongBinder(uudVar);
                emdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            kvdVar.F(95, 28, pwd.p);
            wtd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ekfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
