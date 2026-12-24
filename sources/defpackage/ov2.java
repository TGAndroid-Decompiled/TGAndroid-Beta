package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class ov2 implements ne9 {
    public final byte a;

    public ov2(byte b) {
        this.a = b;
    }

    @Override
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                nf6 nf6Var = ExecutorsRegistrar.a;
                return new pk3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new sa3("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                nf6 nf6Var2 = ExecutorsRegistrar.a;
                return new pk3(Executors.newCachedThreadPool(new sa3("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                nf6 nf6Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new sa3("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
