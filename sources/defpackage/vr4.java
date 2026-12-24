package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class vr4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public vr4(FirebaseMessaging firebaseMessaging, byte b) {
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
                mlc mlcVar = (mlc) obj;
                if (firebaseMessaging.f.x() && mlcVar.g.a() != null) {
                    synchronized (mlcVar) {
                        z = mlcVar.f;
                    }
                    if (!z) {
                        mlcVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                mo2 mo2Var = (mo2) obj;
                if (mo2Var != null) {
                    fif.b(mo2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
