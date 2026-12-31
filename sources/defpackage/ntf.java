package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class ntf implements Continuation, q9f, esi {
    public static final ntf a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((d2i) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new dk2(intent);
        }
        return null;
    }
}
