package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ol {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ol(t98 t98Var) {
        Object obj = new Object();
        fo2 fo2Var = new fo2((byte) 29);
        this.c = obj;
        this.b = new ArrayList();
        this.a = fo2Var;
        t98Var.a(new wh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            f8e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public ol(Object obj) {
        this.b = obj;
    }
}
