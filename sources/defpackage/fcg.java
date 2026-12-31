package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class fcg extends Binder {
    public final lh3 a;

    public fcg(lh3 lh3Var) {
        this.a = lh3Var;
    }

    public final void a(gcg gcgVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = gcgVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new ov2(firebaseMessagingService, intent, taskCompletionSource, (byte) 21));
            taskCompletionSource.getTask().addOnCompleteListener(new mc((byte) 1), new gpf(gcgVar, (byte) 14));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
