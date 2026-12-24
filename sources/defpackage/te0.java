package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class te0 implements f38 {
    public final byte a;
    public final Object b;

    public te0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue0 ue0Var = (ue0) obj;
                if (ue0Var.g && i == ue0Var.e) {
                    ue0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                ps6 ps6Var = (ps6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                j38.e().n(this, 315);
                if (intValue == 200) {
                    try {
                        ps6Var.J = (GoogleSignInAccount) ocf.b(intent).getResult(cq.class);
                        ps6Var.h(null);
                        return;
                    } catch (cq e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                tt6 tt6Var = (tt6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                j38.e().n(this, 315);
                if (intValue2 == 200) {
                    try {
                        tt6Var.H = (GoogleSignInAccount) ocf.b(intent2).getResult(cq.class);
                        tt6Var.h(null);
                        return;
                    } catch (cq e2) {
                        tk4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
