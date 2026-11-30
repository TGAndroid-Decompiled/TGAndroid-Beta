package defpackage;

import android.os.Parcel;
public final class tod {
    public byte a;
    public Object b;

    public tod(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ngf ngfVar) {
        String str;
        rrd rrdVar = (rrd) this.b;
        byte b = this.a;
        try {
            if (rrdVar.E != null) {
                hjd hjdVar = rrdVar.E;
                String packageName = rrdVar.C.getPackageName();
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
                brd brdVar = new brd(ngfVar);
                lid lidVar = (lid) hjdVar;
                Parcel X = lidVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = jid.a;
                X.writeStrongBinder(brdVar);
                lidVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            rrdVar.E(95, 28, wsd.p);
            dqd.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ngfVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
