package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class cs4 {
    public final fr4 a;
    public final ysa b;

    public cs4(fr4 fr4Var, ysa ysaVar, i23 i23Var, wsa wsaVar) {
        fr4Var.getClass();
        ysaVar.getClass();
        i23Var.getClass();
        wsaVar.getClass();
        this.a = fr4Var;
        this.b = ysaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        fr4Var.a();
        Context applicationContext = fr4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(wsaVar);
            the.b(q2f.a(i23Var), new bs4(this, wsaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
