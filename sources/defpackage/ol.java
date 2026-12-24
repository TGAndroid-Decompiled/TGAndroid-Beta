package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class ol {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public ol(qa8 qa8Var) {
        Object obj = new Object();
        ho2 ho2Var = new ho2((byte) 29);
        this.c = obj;
        this.b = new ArrayList();
        this.a = ho2Var;
        qa8Var.a(new wh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            o9e.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public ol(Object obj) {
        this.b = obj;
    }
}
