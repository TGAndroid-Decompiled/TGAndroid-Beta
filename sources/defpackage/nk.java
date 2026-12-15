package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(j28 j28Var) {
        oef oefVar = new oef((byte) 18);
        xl5 xl5Var = new xl5((byte) 28);
        this.c = oefVar;
        this.b = new ArrayList();
        this.a = xl5Var;
        j28Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            ewd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public nk(Object obj) {
        this.b = obj;
    }
}
