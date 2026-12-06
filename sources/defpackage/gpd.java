package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class gpd {
    public static Task a(BasePendingResult basePendingResult, hd8 hd8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new jgd(basePendingResult, taskCompletionSource, hd8Var));
        return taskCompletionSource.getTask();
    }
}
