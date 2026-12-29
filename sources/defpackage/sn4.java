package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class sn4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public sn4(FirebaseMessaging firebaseMessaging, byte b) {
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
                uye uyeVar = (uye) obj;
                if (firebaseMessaging.f.A() && uyeVar.g.a() != null) {
                    synchronized (uyeVar) {
                        z = uyeVar.f;
                    }
                    if (!z) {
                        uyeVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ql2 ql2Var = (ql2) obj;
                if (ql2Var != null) {
                    xvh.b(ql2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
