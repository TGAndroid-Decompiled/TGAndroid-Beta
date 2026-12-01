package defpackage;

import android.os.Parcel;
public final class pi0 {
    public byte a;
    public Object b;

    public pi0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(mhf mhfVar) {
        String str;
        ssd ssdVar = (ssd) this.b;
        byte b = this.a;
        try {
            if (ssdVar.E != null) {
                hkd hkdVar = ssdVar.E;
                String packageName = ssdVar.C.getPackageName();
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
                bsd bsdVar = new bsd(mhfVar);
                ljd ljdVar = (ljd) hkdVar;
                Parcel X = ljdVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = jjd.a;
                X.writeStrongBinder(bsdVar);
                ljdVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            ssdVar.F(95, 28, xtd.p);
            drd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            mhfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
