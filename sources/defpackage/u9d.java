package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class u9d extends Binder {
    public final hf9 a;

    public u9d(hf9 hf9Var) {
        this.a = hf9Var;
    }

    public final void a(v9d v9dVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = v9dVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new dx2(firebaseMessagingService, intent, taskCompletionSource, (byte) 21));
            taskCompletionSource.getTask().addOnCompleteListener(new pc((byte) 1), new dzb(v9dVar, (byte) 25));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
