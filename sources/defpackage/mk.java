package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class mk {
    public final nk a;

    public final void a(nw2 nw2Var) {
        nk nkVar = this.a;
        synchronized (nkVar) {
            ((ArrayList) nkVar.b).add(nw2Var);
            Object obj = nkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
