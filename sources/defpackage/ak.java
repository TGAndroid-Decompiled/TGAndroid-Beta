package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class ak {
    public final bk a;

    public final void a(ew2 ew2Var) {
        bk bkVar = this.a;
        synchronized (bkVar) {
            ((ArrayList) bkVar.b).add(ew2Var);
            Object obj = bkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
