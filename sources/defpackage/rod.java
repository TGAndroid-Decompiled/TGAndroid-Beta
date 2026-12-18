package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class rod extends Binder {
    public final ah3 a;

    public rod(ah3 ah3Var) {
        this.a = ah3Var;
    }

    public final void a(sod sodVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = sodVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new l43(firebaseMessagingService, intent, taskCompletionSource, (byte) 19));
            taskCompletionSource.getTask().addOnCompleteListener(new tc((byte) 1), new emd(sodVar, (byte) 2));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
