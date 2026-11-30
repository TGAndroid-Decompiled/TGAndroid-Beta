package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class tj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public tj(dx7 dx7Var) {
        o8f o8fVar = new o8f((byte) 18);
        sh5 sh5Var = new sh5((byte) 28);
        this.c = o8fVar;
        this.b = new ArrayList();
        this.a = sh5Var;
        dx7Var.a(new bg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            dqd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public tj(Object obj) {
        this.b = obj;
    }
}
