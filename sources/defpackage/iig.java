package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class iig {
    public static Task a(BasePendingResult basePendingResult, xg8 xg8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new l9g(basePendingResult, taskCompletionSource, xg8Var));
        return taskCompletionSource.getTask();
    }
}
