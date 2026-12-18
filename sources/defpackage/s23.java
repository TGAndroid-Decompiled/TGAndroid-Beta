package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class s23 implements Callable {
    public final long a;
    public final t23 b;

    public s23(t23 t23Var, long j) {
        this.b = t23Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        le9.j(1, "fatal").putLong("timestamp", this.a);
        ((en2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
