package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class r03 implements Callable {
    public final long a;
    public final s03 b;

    public r03(s03 s03Var, long j) {
        this.b = s03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        g59.i(1, "fatal").putLong("timestamp", this.a);
        ((g8h) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
