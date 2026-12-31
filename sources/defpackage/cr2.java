package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class cr2 implements x19 {
    public final byte a;

    public cr2(byte b) {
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
                w56 w56Var = ExecutorsRegistrar.a;
                return new vf3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new y53("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                w56 w56Var2 = ExecutorsRegistrar.a;
                return new vf3(Executors.newCachedThreadPool(new y53("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                w56 w56Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new y53("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
