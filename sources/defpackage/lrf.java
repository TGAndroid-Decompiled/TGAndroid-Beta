package defpackage;

import android.os.Parcel;
public final class lrf {
    public byte a;
    public Object b;

    public lrf(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final String a(ajh ajhVar) {
        String str;
        juf jufVar = (juf) this.b;
        byte b = this.a;
        try {
            if (jufVar.E != null) {
                amf amfVar = jufVar.E;
                String packageName = jufVar.C.getPackageName();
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
                ttf ttfVar = new ttf(ajhVar);
                elf elfVar = (elf) amfVar;
                Parcel X = elfVar.X();
                X.writeString(packageName);
                X.writeString(str);
                int i = clf.a;
                X.writeStrongBinder(ttfVar);
                elfVar.b.transact(1, X, null, 1);
                X.recycle();
                return "billingOverrideService.getBillingOverride";
            }
            throw null;
        } catch (Exception e) {
            jufVar.E(95, 28, pvf.p);
            vsf.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            ajhVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }
}
