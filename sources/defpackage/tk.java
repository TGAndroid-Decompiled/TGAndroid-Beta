package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class tk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public tk(fw7 fw7Var) {
        i7f i7fVar = new i7f((byte) 18);
        jh5 jh5Var = new jh5((byte) 28);
        this.c = i7fVar;
        this.b = new ArrayList();
        this.a = jh5Var;
        fw7Var.a(new bh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            xod.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public tk(Object obj) {
        this.b = obj;
    }
}
