package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class lm4 {
    public final ol4 a;
    public final gia b;

    public lm4(ol4 ol4Var, gia giaVar, oz2 oz2Var, eia eiaVar) {
        ol4Var.getClass();
        giaVar.getClass();
        oz2Var.getClass();
        eiaVar.getClass();
        this.a = ol4Var;
        this.b = giaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        ol4Var.a();
        Context applicationContext = ol4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(eiaVar);
            e3e.b(cne.a(oz2Var), new km4(this, eiaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
