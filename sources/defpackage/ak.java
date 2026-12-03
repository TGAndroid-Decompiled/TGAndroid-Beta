package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ak {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ak(xy7 xy7Var) {
        qaf qafVar = new qaf((byte) 18);
        jj5 jj5Var = new jj5((byte) 28);
        this.c = qafVar;
        this.b = new ArrayList();
        this.a = jj5Var;
        xy7Var.a(new ig(this));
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

    public ak(Object obj) {
        this.b = obj;
    }
}
