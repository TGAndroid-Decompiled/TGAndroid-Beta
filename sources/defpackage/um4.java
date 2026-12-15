package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class um4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public um4(FirebaseMessaging firebaseMessaging, byte b) {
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
                oac oacVar = (oac) obj;
                if (firebaseMessaging.f.z() && oacVar.g.a() != null) {
                    synchronized (oacVar) {
                        z = oacVar.f;
                    }
                    if (!z) {
                        oacVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    r4f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
