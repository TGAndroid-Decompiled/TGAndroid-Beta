package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class jk4 {
    public final mj4 a;
    public final uea b;

    public jk4(mj4 mj4Var, uea ueaVar, xx2 xx2Var, sea seaVar) {
        mj4Var.getClass();
        ueaVar.getClass();
        xx2Var.getClass();
        seaVar.getClass();
        this.a = mj4Var;
        this.b = ueaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        mj4Var.a();
        Context applicationContext = mj4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(seaVar);
            czd.b(yie.a(xx2Var), new ik4(this, seaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
