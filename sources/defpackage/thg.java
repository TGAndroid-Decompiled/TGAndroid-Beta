package defpackage;

import android.os.Parcel;
public final class thg {
    public byte a;
    public Object b;

    public thg(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(i9i i9iVar) {
        String str;
        rkg rkgVar = (rkg) this.b;
        byte b = this.a;
        try {
            if (rkgVar.E != null) {
                icg icgVar = rkgVar.E;
                String packageName = rkgVar.C.getPackageName();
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
                bkg bkgVar = new bkg(i9iVar);
                mbg mbgVar = (mbg) icgVar;
                Parcel X = mbgVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = kbg.a;
                X.writeStrongBinder(bkgVar);
                mbgVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            rkgVar.E(95, 28, wlg.p);
            djg.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            i9iVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
