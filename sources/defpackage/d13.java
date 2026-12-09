package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class d13 implements Callable {
    public final long a;
    public final e13 b;

    public d13(e13 e13Var, long j) {
        this.b = e13Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        j07.j(1, "fatal").putLong("timestamp", this.a);
        ((dl5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
