package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class t03 implements Callable {
    public final long a;
    public final u03 b;

    public t03(u03 u03Var, long j) {
        this.b = u03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        my6.j(1, "fatal").putLong("timestamp", this.a);
        ((jj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
