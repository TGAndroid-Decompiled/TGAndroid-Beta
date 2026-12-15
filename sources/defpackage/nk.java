package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class nk {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public nk(o28 o28Var) {
        aff affVar = new aff((byte) 18);
        am5 am5Var = new am5((byte) 28);
        this.c = affVar;
        this.b = new ArrayList();
        this.a = am5Var;
        o28Var.a(new vg(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            qwd.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public nk(Object obj) {
        this.b = obj;
    }
}
