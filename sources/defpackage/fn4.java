package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class fn4 {
    public final im4 a;
    public final hka b;

    public fn4(im4 im4Var, hka hkaVar, d03 d03Var, fka fkaVar) {
        im4Var.getClass();
        hkaVar.getClass();
        d03Var.getClass();
        fkaVar.getClass();
        this.a = im4Var;
        this.b = hkaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        im4Var.a();
        Context applicationContext = im4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(fkaVar);
            s5e.b(vpe.a(d03Var), new en4(this, fkaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
