package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class pm4 {
    public final sl4 a;
    public final bja b;

    public pm4(sl4 sl4Var, bja bjaVar, tz2 tz2Var, zia ziaVar) {
        sl4Var.getClass();
        bjaVar.getClass();
        tz2Var.getClass();
        ziaVar.getClass();
        this.a = sl4Var;
        this.b = bjaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        sl4Var.a();
        Context applicationContext = sl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(ziaVar);
            x3e.b(vne.a(tz2Var), new om4(this, ziaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
