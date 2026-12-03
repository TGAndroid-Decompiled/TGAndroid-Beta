package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class u03 implements Callable {
    public final long a;
    public final v03 b;

    public u03(v03 v03Var, long j) {
        this.b = v03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        x07.j(1, "fatal").putLong("timestamp", this.a);
        ((lj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
