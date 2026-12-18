package defpackage;

import android.os.Parcel;
public final class p5e {
    public byte a;
    public Object b;

    public p5e(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(hxf hxfVar) {
        String str;
        n8e n8eVar = (n8e) this.b;
        byte b = this.a;
        try {
            if (n8eVar.E != null) {
                f0e f0eVar = n8eVar.E;
                String packageName = n8eVar.C.getPackageName();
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
                x7e x7eVar = new x7e(hxfVar);
                jzd jzdVar = (jzd) f0eVar;
                Parcel X = jzdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = hzd.a;
                X.writeStrongBinder(x7eVar);
                jzdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            n8eVar.E(95, 28, s9e.p);
            z6e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            hxfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
