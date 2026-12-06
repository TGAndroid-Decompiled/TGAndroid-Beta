package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class pbd extends Binder {
    public final v35 a;

    public pbd(v35 v35Var) {
        this.a = v35Var;
    }

    public final void a(qbd qbdVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = qbdVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new ix2(firebaseMessagingService, intent, taskCompletionSource, (byte) 21));
            taskCompletionSource.getTask().addOnCompleteListener(new sc((byte) 1), new a1c(qbdVar, (byte) 25));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
