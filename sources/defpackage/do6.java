package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class do6 {
    public static volatile uq3 a;
    public static volatile uq3 b;
    public static final mc c = new mc((byte) 1);

    public static uq3 a() {
        if (b == null) {
            synchronized (do6.class) {
                if (b == null) {
                    b = new uq3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static uq3 b() {
        if (a == null) {
            synchronized (do6.class) {
                if (a == null) {
                    a = new uq3("mapNetwork", true);
                }
            }
        }
        return a;
    }

    public static Task c(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        qu2 qu2Var = new qu2(taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource, (byte) 1);
        mc mcVar = c;
        task.continueWithTask(mcVar, qu2Var);
        task2.continueWithTask(mcVar, qu2Var);
        return taskCompletionSource.getTask();
    }
}
