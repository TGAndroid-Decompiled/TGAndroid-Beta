package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class k6d extends Binder {
    public final a54 a;

    public k6d(a54 a54Var) {
        this.a = a54Var;
    }

    public final void a(l6d l6dVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = l6dVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new iw2(firebaseMessagingService, intent, taskCompletionSource, (byte) 22));
            taskCompletionSource.getTask().addOnCompleteListener(new lc((byte) 1), new lrb(l6dVar, (byte) 28));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
