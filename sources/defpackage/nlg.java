package defpackage;

import android.os.Parcel;
public final class nlg {
    public byte a;
    public Object b;

    public nlg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(bdi bdiVar) {
        String str;
        log logVar = (log) this.b;
        byte b = this.a;
        try {
            if (logVar.E != null) {
                cgg cggVar = logVar.E;
                String packageName = logVar.C.getPackageName();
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
                vng vngVar = new vng(bdiVar);
                gfg gfgVar = (gfg) cggVar;
                Parcel X = gfgVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = efg.a;
                X.writeStrongBinder(vngVar);
                gfgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            logVar.E(95, 28, qpg.p);
            xmg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            bdiVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
