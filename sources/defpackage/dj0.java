package defpackage;

import android.os.Parcel;
public final class dj0 {
    public byte a;
    public Object b;

    public dj0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(pif pifVar) {
        String str;
        utd utdVar = (utd) this.b;
        byte b = this.a;
        try {
            if (utdVar.E != null) {
                kld kldVar = utdVar.E;
                String packageName = utdVar.C.getPackageName();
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
                etd etdVar = new etd(pifVar);
                okd okdVar = (okd) kldVar;
                Parcel X = okdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = mkd.a;
                X.writeStrongBinder(etdVar);
                okdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            utdVar.F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            pifVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
