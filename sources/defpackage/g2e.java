package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class g2e {
    public static Task a(BasePendingResult basePendingResult, bm8 bm8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new otd(basePendingResult, taskCompletionSource, bm8Var));
        return taskCompletionSource.getTask();
    }
}
