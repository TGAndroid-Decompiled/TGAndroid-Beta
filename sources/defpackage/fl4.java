package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class fl4 {
    public final ik4 a;
    public final vfa b;

    public fl4(ik4 ik4Var, vfa vfaVar, qy2 qy2Var, tfa tfaVar) {
        ik4Var.getClass();
        vfaVar.getClass();
        qy2Var.getClass();
        tfaVar.getClass();
        this.a = ik4Var;
        this.b = vfaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        ik4Var.a();
        Context applicationContext = ik4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(tfaVar);
            g0e.b(fke.a(qy2Var), new el4(this, tfaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
