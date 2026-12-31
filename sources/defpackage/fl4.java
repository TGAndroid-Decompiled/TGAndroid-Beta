package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class fl4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public fl4(FirebaseMessaging firebaseMessaging, byte b) {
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
                e7f e7fVar = (e7f) obj;
                if (firebaseMessaging.f.D() && e7fVar.g.a() != null) {
                    synchronized (e7fVar) {
                        z = e7fVar.f;
                    }
                    if (!z) {
                        e7fVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                dk2 dk2Var = (dk2) obj;
                if (dk2Var != null) {
                    a4i.b(dk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
