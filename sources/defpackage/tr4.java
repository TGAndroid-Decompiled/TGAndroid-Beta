package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class tr4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public tr4(FirebaseMessaging firebaseMessaging, byte b) {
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
                ckc ckcVar = (ckc) obj;
                if (firebaseMessaging.f.x() && ckcVar.g.a() != null) {
                    synchronized (ckcVar) {
                        z = ckcVar.f;
                    }
                    if (!z) {
                        ckcVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ko2 ko2Var = (ko2) obj;
                if (ko2Var != null) {
                    xgf.b(ko2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
