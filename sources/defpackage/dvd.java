package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class dvd {
    public static Task a(BasePendingResult basePendingResult, zg8 zg8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new kmd(basePendingResult, taskCompletionSource, zg8Var));
        return taskCompletionSource.getTask();
    }
}
