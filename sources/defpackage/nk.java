package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(n28 n28Var) {
        yef yefVar = new yef((byte) 18);
        zl5 zl5Var = new zl5((byte) 28);
        this.c = yefVar;
        this.b = new ArrayList();
        this.a = zl5Var;
        n28Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            owd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public nk(Object obj) {
        this.b = obj;
    }
}
