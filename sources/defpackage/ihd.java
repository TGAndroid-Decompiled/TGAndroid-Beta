package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class ihd implements Continuation, w8c, gqf {
    public static final ihd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((a0f) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ml2(intent);
        }
        return null;
    }
}
