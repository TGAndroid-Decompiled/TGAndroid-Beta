package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class sj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public sj(hy7 hy7Var) {
        q9f q9fVar = new q9f((byte) 18);
        qi5 qi5Var = new qi5((byte) 28);
        this.c = q9fVar;
        this.b = new ArrayList();
        this.a = qi5Var;
        hy7Var.a(new ag(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            grd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public sj(Object obj) {
        this.b = obj;
    }
}
