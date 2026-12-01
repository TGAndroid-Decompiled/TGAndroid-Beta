package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class sj {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public sj(ey7 ey7Var) {
        n9f n9fVar = new n9f((byte) 18);
        pi5 pi5Var = new pi5((byte) 28);
        this.c = n9fVar;
        this.b = new ArrayList();
        this.a = pi5Var;
        ey7Var.a(new ag(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            drd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public sj(Object obj) {
        this.b = obj;
    }
}
