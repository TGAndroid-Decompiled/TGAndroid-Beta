package defpackage;

import android.os.Parcel;
public final class ctg {
    public byte a;
    public Object b;

    public ctg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(oki okiVar) {
        String str;
        awg awgVar = (awg) this.b;
        byte b = this.a;
        try {
            if (awgVar.E != null) {
                rng rngVar = awgVar.E;
                String packageName = awgVar.C.getPackageName();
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
                kvg kvgVar = new kvg(okiVar);
                vmg vmgVar = (vmg) rngVar;
                Parcel X = vmgVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = tmg.a;
                X.writeStrongBinder(kvgVar);
                vmgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            awgVar.E(95, 28, exg.p);
            mug.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            okiVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
