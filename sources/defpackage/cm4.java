package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class cm4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public cm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                i8c i8cVar = (i8c) obj;
                if (firebaseMessaging.f.z() && i8cVar.g.a() != null) {
                    synchronized (i8cVar) {
                        z = i8cVar.f;
                    }
                    if (!z) {
                        i8cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                ql2 ql2Var = (ql2) obj;
                if (ql2Var != null) {
                    f2f.b(ql2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
