package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class jgd implements Continuation, b8c, gpf {
    public static final jgd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((cze) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new yk2(intent);
        }
        return null;
    }
}
