package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class ol4 {
    public final rk4 a;
    public final rea b;

    public ol4(rk4 rk4Var, rea reaVar, ux2 ux2Var, pea peaVar) {
        rk4Var.getClass();
        reaVar.getClass();
        ux2Var.getClass();
        peaVar.getClass();
        this.a = rk4Var;
        this.b = reaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        rk4Var.a();
        Context applicationContext = rk4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(peaVar);
            w4h.b(arh.a(ux2Var), new nl4(this, peaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
