package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class s33 implements Callable {
    public final long a;
    public final t33 b;

    public s33(t33 t33Var, long j) {
        this.b = t33Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        hd9.i(1, "fatal").putLong("timestamp", this.a);
        ((fo2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
