package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class j5d implements Continuation, tlc, z4g {
    public static final j5d a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((vef) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new jn2(intent);
        }
        return null;
    }
}
