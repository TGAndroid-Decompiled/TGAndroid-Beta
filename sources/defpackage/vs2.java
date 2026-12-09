package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class vs2 implements g59 {
    public final byte a;

    public vs2(byte b) {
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
                b86 b86Var = ExecutorsRegistrar.a;
                return new lg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new z73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                b86 b86Var2 = ExecutorsRegistrar.a;
                return new lg3(Executors.newCachedThreadPool(new z73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                b86 b86Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new z73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
