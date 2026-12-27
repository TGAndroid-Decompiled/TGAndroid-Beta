package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class gof {
    public static Task a(BasePendingResult basePendingResult, jn8 jn8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new hff(basePendingResult, taskCompletionSource, jn8Var));
        return taskCompletionSource.getTask();
    }
}
