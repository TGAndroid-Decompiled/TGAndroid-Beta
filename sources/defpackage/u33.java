package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class u33 implements Callable {
    public final long a;
    public final v33 b;

    public u33(v33 v33Var, long j) {
        this.b = v33Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        dg9.i(1, "fatal").putLong("timestamp", this.a);
        ((ho2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
