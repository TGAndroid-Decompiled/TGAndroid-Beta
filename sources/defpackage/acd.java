package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class acd extends Binder {
    public final no6 a;

    public acd(no6 no6Var) {
        this.a = no6Var;
    }

    public final void a(bcd bcdVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = bcdVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new d13(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
            taskCompletionSource.getTask().addOnCompleteListener(new sc((byte) 1), new cyb(bcdVar, (byte) 27));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
