package defpackage;

import android.os.Parcel;
public final class oj0 {
    public byte a;
    public Object b;

    public oj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(vkf vkfVar) {
        String str;
        bwd bwdVar = (bwd) this.b;
        byte b = this.a;
        try {
            if (bwdVar.E != null) {
                rnd rndVar = bwdVar.E;
                String packageName = bwdVar.C.getPackageName();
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
                lvd lvdVar = new lvd(vkfVar);
                vmd vmdVar = (vmd) rndVar;
                Parcel X = vmdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = tmd.a;
                X.writeStrongBinder(lvdVar);
                vmdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            bwdVar.F(95, 28, gxd.p);
            nud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            vkfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
