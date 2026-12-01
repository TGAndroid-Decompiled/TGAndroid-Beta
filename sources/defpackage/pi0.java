package defpackage;

import android.os.Parcel;
public final class pi0 {
    public byte a;
    public Object b;

    public pi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(qhf qhfVar) {
        String str;
        wsd wsdVar = (wsd) this.b;
        byte b = this.a;
        try {
            if (wsdVar.E != null) {
                lkd lkdVar = wsdVar.E;
                String packageName = wsdVar.C.getPackageName();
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
                fsd fsdVar = new fsd(qhfVar);
                pjd pjdVar = (pjd) lkdVar;
                Parcel X = pjdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = njd.a;
                X.writeStrongBinder(fsdVar);
                pjdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            wsdVar.F(95, 28, bud.p);
            hrd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            qhfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
