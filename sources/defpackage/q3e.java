package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class q3e {
    public static Task a(BasePendingResult basePendingResult, nm8 nm8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new sud(basePendingResult, taskCompletionSource, nm8Var));
        return taskCompletionSource.getTask();
    }
}
