package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class r7d extends Binder {
    public final h44 a;

    public r7d(h44 h44Var) {
        this.a = h44Var;
    }

    public final void a(t7d t7dVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = t7dVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new nv2(firebaseMessagingService, intent, taskCompletionSource, (byte) 22));
            taskCompletionSource.getTask().addOnCompleteListener(new ic((byte) 1), new dxb(t7dVar, (byte) 25));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
