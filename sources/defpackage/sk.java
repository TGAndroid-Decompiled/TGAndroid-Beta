package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class sk {
    public final tk a;

    public final void a(mv2 mv2Var) {
        tk tkVar = this.a;
        synchronized (tkVar) {
            ((ArrayList) tkVar.b).add(mv2Var);
            Object obj = tkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
