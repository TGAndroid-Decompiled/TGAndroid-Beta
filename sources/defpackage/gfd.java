package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
public final class gfd implements Continuation, w6c, eof {
    public static final gfd a = new Object();

    @Override
    public final Object apply(Object obj) {
        return ((aye) obj).a();
    }

    @Override
    public final Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new fk2(intent);
        }
        return null;
    }
}
