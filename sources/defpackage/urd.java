package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class urd {
    public static Task a(BasePendingResult basePendingResult, if8 if8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new xid(basePendingResult, taskCompletionSource, if8Var));
        return taskCompletionSource.getTask();
    }
}
