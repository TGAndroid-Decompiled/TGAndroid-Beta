package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class i6d implements Continuation, pmc, c6g {
    public static final i6d a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((zff) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ko2(intent);
        }
        return null;
    }
}
