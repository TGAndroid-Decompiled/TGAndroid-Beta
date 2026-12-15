package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class tdd extends Binder {
    public final t64 a;

    public tdd(t64 t64Var) {
        this.a = t64Var;
    }

    public final void a(udd uddVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = uddVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new g33(firebaseMessagingService, intent, taskCompletionSource, (byte) 19));
            taskCompletionSource.getTask().addOnCompleteListener(new tc((byte) 1), new v2c(uddVar, (byte) 26));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
