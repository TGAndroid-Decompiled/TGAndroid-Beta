package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class s7d implements Continuation, xnc, l7g {
    public static final s7d a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((ihf) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new mo2(intent);
        }
        return null;
    }
}
