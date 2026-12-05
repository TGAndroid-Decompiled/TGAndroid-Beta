package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bk(g08 g08Var) {
        fcf fcfVar = new fcf((byte) 18);
        tj5 tj5Var = new tj5((byte) 28);
        this.c = fcfVar;
        this.b = new ArrayList();
        this.a = tj5Var;
        g08Var.a(new jg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            wtd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public bk(Object obj) {
        this.b = obj;
    }
}
