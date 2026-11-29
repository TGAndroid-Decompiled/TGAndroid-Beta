package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class c03 implements Callable {
    public final long a;
    public final d03 b;

    public c03(d03 d03Var, long j) {
        this.b = d03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        ow6.j(1, "fatal").putLong("timestamp", this.a);
        ((jh5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
