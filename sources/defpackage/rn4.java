package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class rn4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public rn4(FirebaseMessaging firebaseMessaging, byte b) {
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
                qve qveVar = (qve) obj;
                if (firebaseMessaging.f.A() && qveVar.g.a() != null) {
                    synchronized (qveVar) {
                        z = qveVar.f;
                    }
                    if (!z) {
                        qveVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                pl2 pl2Var = (pl2) obj;
                if (pl2Var != null) {
                    fsh.b(pl2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
