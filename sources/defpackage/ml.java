package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ml {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ml(ma8 ma8Var) {
        Object obj = new Object();
        zn2 zn2Var = new zn2((byte) 29);
        this.c = obj;
        this.b = new ArrayList();
        this.a = zn2Var;
        ma8Var.a(new vh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            vsf.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public ml(Object obj) {
        this.b = obj;
    }
}
