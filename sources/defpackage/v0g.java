package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class v0g extends Binder {
    public final yd3 a;

    public v0g(yd3 yd3Var) {
        this.a = yd3Var;
    }

    public final void a(w0g w0gVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = w0gVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new u03(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
            taskCompletionSource.getTask().addOnCompleteListener(new lc((byte) 1), new fqf(w0gVar, (byte) 8));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
