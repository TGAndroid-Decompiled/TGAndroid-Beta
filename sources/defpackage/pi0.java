package defpackage;

import android.os.Parcel;
public final class pi0 {
    public byte a;
    public Object b;

    public pi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(phf phfVar) {
        String str;
        vsd vsdVar = (vsd) this.b;
        byte b = this.a;
        try {
            if (vsdVar.E != null) {
                kkd kkdVar = vsdVar.E;
                String packageName = vsdVar.C.getPackageName();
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
                esd esdVar = new esd(phfVar);
                ojd ojdVar = (ojd) kkdVar;
                Parcel X = ojdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = mjd.a;
                X.writeStrongBinder(esdVar);
                ojdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            vsdVar.F(95, 28, aud.p);
            grd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            phfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
