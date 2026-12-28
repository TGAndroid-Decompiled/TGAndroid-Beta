package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class ao4 {
    public final dn4 a;
    public final hja b;

    public ao4(dn4 dn4Var, hja hjaVar, hz2 hz2Var, fja fjaVar) {
        dn4Var.getClass();
        hjaVar.getClass();
        hz2Var.getClass();
        fjaVar.getClass();
        this.a = dn4Var;
        this.b = hjaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        dn4Var.a();
        Context applicationContext = dn4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(fjaVar);
            atg.b(bfh.a(hz2Var), new zn4(this, fjaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
