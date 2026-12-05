package defpackage;

import android.content.Intent;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kbd {
    public final Intent a;
    public final TaskCompletionSource b = new TaskCompletionSource();

    public kbd(Intent intent) {
        this.a = intent;
    }
}
