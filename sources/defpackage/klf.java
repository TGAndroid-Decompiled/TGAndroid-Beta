package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class klf implements Continuation, g1f, tki {
    public static final klf a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((puh) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new ql2(intent);
        }
        return null;
    }
}
