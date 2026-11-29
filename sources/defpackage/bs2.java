package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class bs2 implements kz8 {
    public final byte a;

    public bs2(byte b) {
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
                f46 f46Var = ExecutorsRegistrar.a;
                return new kf3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new x63("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                f46 f46Var2 = ExecutorsRegistrar.a;
                return new kf3(Executors.newCachedThreadPool(new x63("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                f46 f46Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new x63("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
