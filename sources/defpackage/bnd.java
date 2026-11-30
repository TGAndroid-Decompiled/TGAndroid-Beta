package defpackage;

import android.os.Parcel;
public final class bnd {
    public byte a;
    public Object b;

    public bnd(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(vef vefVar) {
        String str;
        zpd zpdVar = (zpd) this.b;
        byte b = this.a;
        try {
            if (zpdVar.E != null) {
                phd phdVar = zpdVar.E;
                String packageName = zpdVar.C.getPackageName();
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
                jpd jpdVar = new jpd(vefVar);
                tgd tgdVar = (tgd) phdVar;
                Parcel X = tgdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = rgd.a;
                X.writeStrongBinder(jpdVar);
                tgdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            zpdVar.E(95, 28, erd.p);
            lod.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            vefVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
