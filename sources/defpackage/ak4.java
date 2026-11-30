package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class ak4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public ak4(FirebaseMessaging firebaseMessaging, byte b) {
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
                o4c o4cVar = (o4c) obj;
                if (firebaseMessaging.f.z() && o4cVar.g.a() != null) {
                    synchronized (o4cVar) {
                        z = o4cVar.f;
                    }
                    if (!z) {
                        o4cVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                fk2 fk2Var = (fk2) obj;
                if (fk2Var != null) {
                    jye.b(fk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
