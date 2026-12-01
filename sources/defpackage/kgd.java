package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class kgd implements Continuation, d8c, hpf {
    public static final kgd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((dze) obj).a();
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
