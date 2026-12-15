package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(r28 r28Var) {
        cff cffVar = new cff((byte) 18);
        cm5 cm5Var = new cm5((byte) 28);
        this.c = cffVar;
        this.b = new ArrayList();
        this.a = cm5Var;
        r28Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            swd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public nk(Object obj) {
        this.b = obj;
    }
}
