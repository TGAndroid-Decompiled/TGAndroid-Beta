package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class lk4 {
    public final oj4 a;
    public final uda b;

    public lk4(oj4 oj4Var, uda udaVar, sy2 sy2Var, sda sdaVar) {
        oj4Var.getClass();
        udaVar.getClass();
        sy2Var.getClass();
        sdaVar.getClass();
        this.a = oj4Var;
        this.b = udaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        oj4Var.a();
        Context applicationContext = oj4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(sdaVar);
            vxd.b(nhe.a(sy2Var), new kk4(this, sdaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
