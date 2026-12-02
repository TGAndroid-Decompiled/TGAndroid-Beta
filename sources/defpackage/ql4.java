package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class ql4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public ql4(FirebaseMessaging firebaseMessaging, byte b) {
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
                o6c o6cVar = (o6c) obj;
                if (firebaseMessaging.f.z() && o6cVar.g.a() != null) {
                    synchronized (o6cVar) {
                        z = o6cVar.f;
                    }
                    if (!z) {
                        o6cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ll2 ll2Var = (ll2) obj;
                if (ll2Var != null) {
                    l0f.b(ll2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
