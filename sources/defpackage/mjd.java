package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class mjd {
    public static Task a(BasePendingResult basePendingResult, q88 q88Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new uad(basePendingResult, taskCompletionSource, q88Var));
        return taskCompletionSource.getTask();
    }
}
