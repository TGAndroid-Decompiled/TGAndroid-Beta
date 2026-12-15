package defpackage;

import android.os.Parcel;
public final class oj0 {
    public byte a;
    public Object b;

    public oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(nmf nmfVar) {
        String str;
        txd txdVar = (txd) this.b;
        byte b = this.a;
        try {
            if (txdVar.E != null) {
                jpd jpdVar = txdVar.E;
                String packageName = txdVar.C.getPackageName();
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
                cxd cxdVar = new cxd(nmfVar);
                nod nodVar = (nod) jpdVar;
                Parcel X = nodVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = lod.a;
                X.writeStrongBinder(cxdVar);
                nodVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            txdVar.F(95, 28, yyd.p);
            ewd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            nmfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
