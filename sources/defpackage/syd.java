package defpackage;

import android.os.Parcel;
public final class syd {
    public byte a;
    public Object b;

    public syd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(kqf kqfVar) {
        String str;
        r1e r1eVar = (r1e) this.b;
        byte b = this.a;
        try {
            if (r1eVar.E != null) {
                ftd ftdVar = r1eVar.E;
                String packageName = r1eVar.C.getPackageName();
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
                b1e b1eVar = new b1e(kqfVar);
                jsd jsdVar = (jsd) ftdVar;
                Parcel X = jsdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = hsd.a;
                X.writeStrongBinder(b1eVar);
                jsdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            r1eVar.E(95, 28, w2e.p);
            d0e.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            kqfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
