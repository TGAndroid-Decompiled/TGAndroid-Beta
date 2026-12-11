package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class spd {
    public static Task a(BasePendingResult basePendingResult, de8 de8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new vgd(basePendingResult, taskCompletionSource, de8Var));
        return taskCompletionSource.getTask();
    }
}
