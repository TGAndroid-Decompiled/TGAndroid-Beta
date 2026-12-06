package defpackage;

import android.os.Parcel;
public final class ij0 {
    public byte a;
    public Object b;

    public ij0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(kkf kkfVar) {
        String str;
        pvd pvdVar = (pvd) this.b;
        byte b = this.a;
        try {
            if (pvdVar.E != null) {
                fnd fndVar = pvdVar.E;
                String packageName = pvdVar.C.getPackageName();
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
                zud zudVar = new zud(kkfVar);
                jmd jmdVar = (jmd) fndVar;
                Parcel X = jmdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = hmd.a;
                X.writeStrongBinder(zudVar);
                jmdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            pvdVar.F(95, 28, uwd.p);
            bud.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            kkfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
