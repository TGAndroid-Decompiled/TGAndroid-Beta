package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class fr2 implements k09 {
    public final byte a;

    public fr2(byte b) {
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
                n46 n46Var = ExecutorsRegistrar.a;
                return new ne3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new b63("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                n46 n46Var2 = ExecutorsRegistrar.a;
                return new ne3(Executors.newCachedThreadPool(new b63("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                n46 n46Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new b63("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
