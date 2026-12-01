package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class imd {
    public static Task a(BasePendingResult basePendingResult, ya8 ya8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new mdd(basePendingResult, taskCompletionSource, ya8Var));
        return taskCompletionSource.getTask();
    }
}
