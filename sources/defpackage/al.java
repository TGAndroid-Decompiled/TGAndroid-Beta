package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class al {
    public final bl a;

    public al(bl blVar) {
        this.a = blVar;
    }

    public final void a(wn2 wn2Var) {
        bl blVar = this.a;
        synchronized (blVar) {
            ((ArrayList) blVar.b).add(wn2Var);
            Object obj = blVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
