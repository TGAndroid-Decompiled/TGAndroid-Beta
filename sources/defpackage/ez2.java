package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class ez2 implements Callable {
    public final long a;
    public final fz2 b;

    public ez2(fz2 fz2Var, long j) {
        this.b = fz2Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        dd8.h(1, "fatal").putLong("timestamp", this.a);
        ((wii) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
