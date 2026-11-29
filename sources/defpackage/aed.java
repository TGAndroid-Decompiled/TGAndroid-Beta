package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class aed implements Continuation, z5c, ymf {
    public static final aed a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((twe) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new dl2(intent);
        }
        return null;
    }
}
