package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class icd extends Binder {
    public final a55 a;

    public icd(a55 a55Var) {
        this.a = a55Var;
    }

    public final void a(jcd jcdVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = jcdVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new nx2(firebaseMessagingService, intent, taskCompletionSource, (byte) 21));
            taskCompletionSource.getTask().addOnCompleteListener(new tc((byte) 1), new j1c(jcdVar, (byte) 26));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
