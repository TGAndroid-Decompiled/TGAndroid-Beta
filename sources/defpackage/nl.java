package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class nl {
    public final ol a;

    public nl(ol olVar) {
        this.a = olVar;
    }

    public final void a(es2 es2Var) {
        ol olVar = this.a;
        synchronized (olVar) {
            ((ArrayList) olVar.b).add(es2Var);
            Object obj = olVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
