package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class lk {
    public final mk a;

    public final void a(lw2 lw2Var) {
        mk mkVar = this.a;
        synchronized (mkVar) {
            ((ArrayList) mkVar.b).add(lw2Var);
            Object obj = mkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
