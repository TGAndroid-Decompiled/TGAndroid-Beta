package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bk(yy7 yy7Var) {
        qaf qafVar = new qaf((byte) 18);
        lj5 lj5Var = new lj5((byte) 28);
        this.c = qafVar;
        this.b = new ArrayList();
        this.a = lj5Var;
        yy7Var.a(new jg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            gsd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public bk(Object obj) {
        this.b = obj;
    }
}
