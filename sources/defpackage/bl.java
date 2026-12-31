package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class bl {
    public volatile Object a;
    public final Object b;
    public volatile Object c;

    public bl(c08 c08Var) {
        qci qciVar = new qci((byte) 19);
        wii wiiVar = new wii((byte) 29);
        this.c = qciVar;
        this.b = new ArrayList();
        this.a = wiiVar;
        c08Var.a(new uh(this));
    }

    public final boolean a() {
        try {
            Context context = (Context) this.b;
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
        } catch (Exception e) {
            mug.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e);
            return false;
        }
    }

    public bl(Object obj) {
        this.b = obj;
    }
}
