package defpackage;

import android.os.Parcel;
public final class oj0 {
    public byte a;
    public Object b;

    public oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(bnf bnfVar) {
        String str;
        hyd hydVar = (hyd) this.b;
        byte b = this.a;
        try {
            if (hydVar.E != null) {
                xpd xpdVar = hydVar.E;
                String packageName = hydVar.C.getPackageName();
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
                qxd qxdVar = new qxd(bnfVar);
                bpd bpdVar = (bpd) xpdVar;
                Parcel X = bpdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = zod.a;
                X.writeStrongBinder(qxdVar);
                bpdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            hydVar.F(95, 28, mzd.p);
            swd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            bnfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
