package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
public final class rm4 implements OnSuccessListener {
    public final byte a;
    public final FirebaseMessaging b;

    public rm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                odc odcVar = (odc) obj;
                if (firebaseMessaging.f.z() && odcVar.g.a() != null) {
                    synchronized (odcVar) {
                        z = odcVar.f;
                    }
                    if (!z) {
                        odcVar.e(0L);
                        return;
                    }
                    return;
                }
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    f8f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
