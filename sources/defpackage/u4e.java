package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class u4e {
    public static Task a(BasePendingResult basePendingResult, nn8 nn8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new bwd(basePendingResult, taskCompletionSource, nn8Var));
        return taskCompletionSource.getTask();
    }
}
