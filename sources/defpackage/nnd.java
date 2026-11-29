package defpackage;

import android.os.Parcel;
public final class nnd {
    public byte a;
    public Object b;

    public nnd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(hff hffVar) {
        String str;
        lqd lqdVar = (lqd) this.b;
        byte b = this.a;
        try {
            if (lqdVar.E != null) {
                bid bidVar = lqdVar.E;
                String packageName = lqdVar.C.getPackageName();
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
                vpd vpdVar = new vpd(hffVar);
                fhd fhdVar = (fhd) bidVar;
                Parcel X = fhdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = dhd.a;
                X.writeStrongBinder(vpdVar);
                fhdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            lqdVar.E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            hffVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
