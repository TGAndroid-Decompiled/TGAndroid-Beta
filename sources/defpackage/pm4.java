package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class pm4 {
    public final sl4 a;
    public final uia b;

    public pm4(sl4 sl4Var, uia uiaVar, qz2 qz2Var, sia siaVar) {
        sl4Var.getClass();
        uiaVar.getClass();
        qz2Var.getClass();
        siaVar.getClass();
        this.a = sl4Var;
        this.b = uiaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        sl4Var.a();
        Context applicationContext = sl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(siaVar);
            q3e.b(nne.a(qz2Var), new om4(this, siaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
