package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class cd0 implements ut7 {
    public final byte a;
    public final Object b;

    public cd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dd0 dd0Var = (dd0) obj;
                if (dd0Var.g && i == dd0Var.e) {
                    dd0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                vj6 vj6Var = (vj6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                yt7.e().n(this, 311);
                if (intValue == 200) {
                    try {
                        vj6Var.G = (GoogleSignInAccount) mwe.b(intent).getResult(to.class);
                        vj6Var.h(null);
                        return;
                    } catch (to e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                xk6 xk6Var = (xk6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                yt7.e().n(this, 311);
                if (intValue2 == 200) {
                    try {
                        xk6Var.E = (GoogleSignInAccount) mwe.b(intent2).getResult(to.class);
                        xk6Var.h(null);
                        return;
                    } catch (to e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
