package defpackage;

import android.os.Parcel;
public final class cj0 {
    public byte a;
    public Object b;

    public cj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(qif qifVar) {
        String str;
        vtd vtdVar = (vtd) this.b;
        byte b = this.a;
        try {
            if (vtdVar.E != null) {
                lld lldVar = vtdVar.E;
                String packageName = vtdVar.C.getPackageName();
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
                ftd ftdVar = new ftd(qifVar);
                pkd pkdVar = (pkd) lldVar;
                Parcel X = pkdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = nkd.a;
                X.writeStrongBinder(ftdVar);
                pkdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            vtdVar.F(95, 28, avd.p);
            hsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            qifVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
