package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class k13 implements Callable {
    public final long a;
    public final l13 b;

    public k13(l13 l13Var, long j) {
        this.b = l13Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        j47.j(1, "fatal").putLong("timestamp", this.a);
        ((nm5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
