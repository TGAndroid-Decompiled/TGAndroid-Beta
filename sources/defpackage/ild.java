package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class ild {
    public static Task a(BasePendingResult basePendingResult, x98 x98Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new mcd(basePendingResult, taskCompletionSource, x98Var));
        return taskCompletionSource.getTask();
    }
}
