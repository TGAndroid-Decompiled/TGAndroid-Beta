package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class oq4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public oq4(FirebaseMessaging firebaseMessaging, byte b) {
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
                ijc ijcVar = (ijc) obj;
                if (firebaseMessaging.f.x() && ijcVar.g.a() != null) {
                    synchronized (ijcVar) {
                        z = ijcVar.f;
                    }
                    if (!z) {
                        ijcVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                jn2 jn2Var = (jn2) obj;
                if (jn2Var != null) {
                    sff.b(jn2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
