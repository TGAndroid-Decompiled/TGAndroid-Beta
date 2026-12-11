package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class ojd implements Continuation, ebc, msf {
    public static final ojd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((g2f) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ul2(intent);
        }
        return null;
    }
}
