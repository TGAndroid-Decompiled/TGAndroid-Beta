package defpackage;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
public final class laf extends Binder {
    public final kb5 a;

    public laf(kb5 kb5Var) {
        this.a = kb5Var;
    }

    public final void a(maf mafVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "service received new intent via bind strategy");
            }
            Intent intent = mafVar.a;
            FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.a.a;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            firebaseMessagingService.a.execute(new p33(firebaseMessagingService, intent, taskCompletionSource, (byte) 20));
            taskCompletionSource.getTask().addOnCompleteListener(new oc((byte) 1), new xxe(mafVar, (byte) 10));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
