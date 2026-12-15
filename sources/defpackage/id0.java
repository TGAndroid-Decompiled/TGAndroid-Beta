package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class id0 implements nv7 {
    public final byte a;
    public final Object b;

    public id0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jd0 jd0Var = (jd0) obj;
                if (jd0Var.g && i == jd0Var.e) {
                    jd0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                xl6 xl6Var = (xl6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                rv7.e().n(this, 311);
                if (intValue == 200) {
                    try {
                        xl6Var.G = (GoogleSignInAccount) hze.b(intent).getResult(bp.class);
                        xl6Var.h(null);
                        return;
                    } catch (bp e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                an6 an6Var = (an6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                rv7.e().n(this, 311);
                if (intValue2 == 200) {
                    try {
                        an6Var.E = (GoogleSignInAccount) hze.b(intent2).getResult(bp.class);
                        an6Var.h(null);
                        return;
                    } catch (bp e2) {
                        bg4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
