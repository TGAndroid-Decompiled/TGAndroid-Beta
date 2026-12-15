package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class gt2 implements a69 {
    public final byte a;

    public gt2(byte b) {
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
                x86 x86Var = ExecutorsRegistrar.a;
                return new wg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new l83("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                x86 x86Var2 = ExecutorsRegistrar.a;
                return new wg3(Executors.newCachedThreadPool(new l83("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                x86 x86Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new l83("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
