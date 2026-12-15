package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class dn4 {
    public final gm4 a;
    public final eka b;

    public dn4(gm4 gm4Var, eka ekaVar, d03 d03Var, cka ckaVar) {
        gm4Var.getClass();
        ekaVar.getClass();
        d03Var.getClass();
        ckaVar.getClass();
        this.a = gm4Var;
        this.b = ekaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        gm4Var.a();
        Context applicationContext = gm4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ckaVar);
            i5e.b(lpe.a(d03Var), new cn4(this, ckaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
