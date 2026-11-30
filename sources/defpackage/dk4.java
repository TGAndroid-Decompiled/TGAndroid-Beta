package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class dk4 {
    public final gj4 a;
    public final oda b;

    public dk4(gj4 gj4Var, oda odaVar, vx2 vx2Var, mda mdaVar) {
        gj4Var.getClass();
        odaVar.getClass();
        vx2Var.getClass();
        mdaVar.getClass();
        this.a = gj4Var;
        this.b = odaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        gj4Var.a();
        Context applicationContext = gj4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(mdaVar);
            cxd.b(uge.a(vx2Var), new ck4(this, mdaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
