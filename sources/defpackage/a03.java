package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class a03 implements Callable {
    public final long a;
    public final b03 b;

    public a03(b03 b03Var, long j) {
        this.b = b03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        sw6.j(1, "fatal").putLong("timestamp", this.a);
        ((qi5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
