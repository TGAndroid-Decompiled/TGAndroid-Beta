package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class er2 implements bz8 {
    public final byte a;

    public er2(byte b) {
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
                k36 k36Var = ExecutorsRegistrar.a;
                return new ke3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new z53("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                k36 k36Var2 = ExecutorsRegistrar.a;
                return new ke3(Executors.newCachedThreadPool(new z53("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                k36 k36Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new z53("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
