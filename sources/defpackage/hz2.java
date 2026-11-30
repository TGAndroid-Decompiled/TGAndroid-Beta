package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class hz2 implements Callable {
    public final long a;
    public final iz2 b;

    public hz2(iz2 iz2Var, long j) {
        this.b = iz2Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        uv6.j(1, "fatal").putLong("timestamp", this.a);
        ((sh5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
