package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class vld implements Continuation, idc, tuf {
    public static final vld a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((n4f) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new gm2(intent);
        }
        return null;
    }
}
