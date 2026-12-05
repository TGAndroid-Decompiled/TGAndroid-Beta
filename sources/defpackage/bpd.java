package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class bpd {
    public static Task a(BasePendingResult basePendingResult, ad8 ad8Var) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        basePendingResult.b(new dgd(basePendingResult, taskCompletionSource, ad8Var));
        return taskCompletionSource.getTask();
    }
}
