package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class mnd {
    public static Task a(BasePendingResult basePendingResult, sb8 sb8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new ped(basePendingResult, taskCompletionSource, sb8Var));
        return taskCompletionSource.getTask();
    }
}
