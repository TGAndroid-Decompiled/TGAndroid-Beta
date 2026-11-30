package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class tj4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public tj4(FirebaseMessaging firebaseMessaging, byte b) {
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
                h3c h3cVar = (h3c) obj;
                if (firebaseMessaging.f.x() && h3cVar.g.a() != null) {
                    synchronized (h3cVar) {
                        z = h3cVar.f;
                    }
                    if (!z) {
                        h3cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ek2 ek2Var = (ek2) obj;
                if (ek2Var != null) {
                    owe.b(ek2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
