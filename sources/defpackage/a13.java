package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class a13 implements Callable {
    public final long a;
    public final b13 b;

    public a13(b13 b13Var, long j) {
        this.b = b13Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        xz6.j(1, "fatal").putLong("timestamp", this.a);
        ((cl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
