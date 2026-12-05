package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class am4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public am4(FirebaseMessaging firebaseMessaging, byte b) {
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
                c8c c8cVar = (c8c) obj;
                if (firebaseMessaging.f.z() && c8cVar.g.a() != null) {
                    synchronized (c8cVar) {
                        z = c8cVar.f;
                    }
                    if (!z) {
                        c8cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ll2 ll2Var = (ll2) obj;
                if (ll2Var != null) {
                    b2f.b(ll2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
