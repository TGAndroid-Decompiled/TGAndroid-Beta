package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class bo4 {
    public final en4 a;
    public final cla b;

    public bo4(en4 en4Var, cla claVar, jz2 jz2Var, ala alaVar) {
        en4Var.getClass();
        claVar.getClass();
        jz2Var.getClass();
        alaVar.getClass();
        this.a = en4Var;
        this.b = claVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        en4Var.a();
        Context applicationContext = en4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(alaVar);
            uwg.b(pih.a(jz2Var), new ao4(this, alaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
