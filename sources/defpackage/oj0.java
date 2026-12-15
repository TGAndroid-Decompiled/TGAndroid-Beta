package defpackage;

import android.os.Parcel;
public final class oj0 {
    public byte a;
    public Object b;

    public oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(xmf xmfVar) {
        String str;
        dyd dydVar = (dyd) this.b;
        byte b = this.a;
        try {
            if (dydVar.E != null) {
                tpd tpdVar = dydVar.E;
                String packageName = dydVar.C.getPackageName();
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
                mxd mxdVar = new mxd(xmfVar);
                xod xodVar = (xod) tpdVar;
                Parcel X = xodVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = vod.a;
                X.writeStrongBinder(mxdVar);
                xodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            dydVar.F(95, 28, izd.p);
            owd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            xmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
