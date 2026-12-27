package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class mr4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public mr4(FirebaseMessaging firebaseMessaging, byte b) {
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
                q4e q4eVar = (q4e) obj;
                if (firebaseMessaging.f.y() && q4eVar.g.a() != null) {
                    synchronized (q4eVar) {
                        z = q4eVar.f;
                    }
                    if (!z) {
                        q4eVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                eo2 eo2Var = (eo2) obj;
                if (eo2Var != null) {
                    m1h.b(eo2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
