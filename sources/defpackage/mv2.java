package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class mv2 implements od9 {
    public final byte a;

    public mv2(byte b) {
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
                kf6 kf6Var = ExecutorsRegistrar.a;
                return new nk3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new qa3("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                kf6 kf6Var2 = ExecutorsRegistrar.a;
                return new nk3(Executors.newCachedThreadPool(new qa3("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                kf6 kf6Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new qa3("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
