package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class krd {
    public static Task a(BasePendingResult basePendingResult, ff8 ff8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new oid(basePendingResult, taskCompletionSource, ff8Var));
        return taskCompletionSource.getTask();
    }
}
