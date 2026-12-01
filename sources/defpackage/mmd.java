package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class mmd {
    public static Task a(BasePendingResult basePendingResult, cb8 cb8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new qdd(basePendingResult, taskCompletionSource, cb8Var));
        return taskCompletionSource.getTask();
    }
}
