package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class gz2 implements Callable {
    public final long a;
    public final hz2 b;

    public gz2(hz2 hz2Var, long j) {
        this.b = hz2Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        uv6.j(1, "fatal").putLong("timestamp", this.a);
        ((og5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
