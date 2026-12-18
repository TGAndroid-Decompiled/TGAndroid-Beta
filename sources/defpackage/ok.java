package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ok {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ok(b98 b98Var) {
        Object obj = new Object();
        en2 en2Var = new en2((byte) 29);
        this.c = obj;
        this.b = new ArrayList();
        this.a = en2Var;
        b98Var.a(new wg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            z6e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public ok(Object obj) {
        this.b = obj;
    }
}
