package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class ak {
    public final bk a;

    public final void a(dw2 dw2Var) {
        bk bkVar = this.a;
        synchronized (bkVar) {
            ((ArrayList) bkVar.b).add(dw2Var);
            Object obj = bkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
