package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class ms2 implements m39 {
    public final byte a;

    public ms2(byte b) {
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
                p66 p66Var = ExecutorsRegistrar.a;
                return new ag3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new p73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                p66 p66Var2 = ExecutorsRegistrar.a;
                return new ag3(Executors.newCachedThreadPool(new p73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                p66 p66Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new p73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
