package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class odd implements Continuation, p5c, mmf {
    public static final odd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((hwe) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ek2(intent);
        }
        return null;
    }
}
