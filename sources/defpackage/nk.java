package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class nk {
    public final ok a;

    public nk(ok okVar) {
        this.a = okVar;
    }

    public final void a(dr2 dr2Var) {
        ok okVar = this.a;
        synchronized (okVar) {
            ((ArrayList) okVar.b).add(dr2Var);
            Object obj = okVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
