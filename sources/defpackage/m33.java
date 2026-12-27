package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class m33 implements Callable {
    public final long a;
    public final n33 b;

    public m33(n33 n33Var, long j) {
        this.b = n33Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        de9.i(1, "fatal").putLong("timestamp", this.a);
        ((zn2) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
