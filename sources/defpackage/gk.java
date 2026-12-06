package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class gk {
    public final hk a;

    public final void a(iw2 iw2Var) {
        hk hkVar = this.a;
        synchronized (hkVar) {
            ((ArrayList) hkVar.b).add(iw2Var);
            Object obj = hkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
