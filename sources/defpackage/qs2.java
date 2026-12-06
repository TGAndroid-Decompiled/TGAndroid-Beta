package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class qs2 implements v39 {
    public final byte a;

    public qs2(byte b) {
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
                u66 u66Var = ExecutorsRegistrar.a;
                return new gg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new t73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                u66 u66Var2 = ExecutorsRegistrar.a;
                return new gg3(Executors.newCachedThreadPool(new t73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                u66 u66Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new t73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
