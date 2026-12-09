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
                c9c c9cVar = (c9c) obj;
                if (firebaseMessaging.f.y() && c9cVar.g.a() != null) {
                    synchronized (c9cVar) {
                        z = c9cVar.f;
                    }
                    if (!z) {
                        c9cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ul2 ul2Var = (ul2) obj;
                if (ul2Var != null) {
                    c3f.b(ul2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
