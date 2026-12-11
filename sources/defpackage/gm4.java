package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class gm4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public gm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                v8c v8cVar = (v8c) obj;
                if (firebaseMessaging.f.z() && v8cVar.g.a() != null) {
                    synchronized (v8cVar) {
                        z = v8cVar.f;
                    }
                    if (!z) {
                        v8cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ul2 ul2Var = (ul2) obj;
                if (ul2Var != null) {
                    t2f.b(ul2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
