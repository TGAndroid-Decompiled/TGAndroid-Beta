package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class lmd {
    public static Task a(BasePendingResult basePendingResult, bb8 bb8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new pdd(basePendingResult, taskCompletionSource, bb8Var));
        return taskCompletionSource.getTask();
    }
}
