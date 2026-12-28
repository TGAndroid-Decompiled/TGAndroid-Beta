package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class peg {
    public static Task a(BasePendingResult basePendingResult, ff8 ff8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new r5g(basePendingResult, taskCompletionSource, ff8Var));
        return taskCompletionSource.getTask();
    }
}
