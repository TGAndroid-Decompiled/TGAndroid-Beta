package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class n13 implements Callable {
    public final long a;
    public final o13 b;

    public n13(o13 o13Var, long j) {
        this.b = o13Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        a37.j(1, "fatal").putLong("timestamp", this.a);
        ((xl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
