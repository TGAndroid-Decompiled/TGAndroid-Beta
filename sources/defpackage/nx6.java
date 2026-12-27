package defpackage;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicBoolean;
public abstract class nx6 {
    public static volatile kv3 a;
    public static volatile kv3 b;
    public static final oc c = new oc((byte) 1);

    public static kv3 a() {
        if (b == null) {
            synchronized (nx6.class) {
                if (b == null) {
                    b = new kv3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static kv3 b() {
        if (a == null) {
            synchronized (nx6.class) {
                if (a == null) {
                    a = new kv3("mapNetwork", true);
                }
            }
        }
        return a;
    }

    public static Task c(Task task, Task task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        wy2 wy2Var = new wy2(taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource, (byte) 1);
        oc ocVar = c;
        task.continueWithTask(ocVar, wy2Var);
        task2.continueWithTask(ocVar, wy2Var);
        return taskCompletionSource.getTask();
    }
}
