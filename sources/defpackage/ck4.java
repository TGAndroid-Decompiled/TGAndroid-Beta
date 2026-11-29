package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class ck4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public ck4(FirebaseMessaging firebaseMessaging, byte b) {
        this.a = b;
        this.b = firebaseMessaging;
    }

    @Override
    public final void onSuccess(Object obj) {
        boolean z;
        byte b = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (b) {
            case 0:
                r3c r3cVar = (r3c) obj;
                if (firebaseMessaging.f.z() && r3cVar.g.a() != null) {
                    synchronized (r3cVar) {
                        z = r3cVar.f;
                    }
                    if (!z) {
                        r3cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                dl2 dl2Var = (dl2) obj;
                if (dl2Var != null) {
                    bxe.b(dl2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
