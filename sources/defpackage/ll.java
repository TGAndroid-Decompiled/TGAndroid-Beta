package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class ll {
    public final ml a;

    public ll(ml mlVar) {
        this.a = mlVar;
    }

    public final void a(yr2 yr2Var) {
        ml mlVar = this.a;
        synchronized (mlVar) {
            ((ArrayList) mlVar.b).add(yr2Var);
            Object obj = mlVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}
