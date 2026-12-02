package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ak {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ak(yy7 yy7Var) {
        raf rafVar = new raf((byte) 18);
        kj5 kj5Var = new kj5((byte) 28);
        this.c = rafVar;
        this.b = new ArrayList();
        this.a = kj5Var;
        yy7Var.a(new ig(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            hsd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public ak(Object obj) {
        this.b = obj;
    }
}
