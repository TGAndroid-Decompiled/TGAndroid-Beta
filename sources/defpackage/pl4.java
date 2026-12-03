package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class pl4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public pl4(FirebaseMessaging firebaseMessaging, byte b) {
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
                n6c n6cVar = (n6c) obj;
                if (firebaseMessaging.f.z() && n6cVar.g.a() != null) {
                    synchronized (n6cVar) {
                        z = n6cVar.f;
                    }
                    if (!z) {
                        n6cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ll2 ll2Var = (ll2) obj;
                if (ll2Var != null) {
                    k0f.b(ll2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
