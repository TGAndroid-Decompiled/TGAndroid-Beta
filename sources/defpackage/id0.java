package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class id0 implements qv7 {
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
                am6 am6Var = (am6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                uv7.e().n(this, 311);
                if (intValue == 200) {
                    try {
                        am6Var.G = (GoogleSignInAccount) lze.b(intent).getResult(bp.class);
                        am6Var.h(null);
                        return;
                    } catch (bp e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                dn6 dn6Var = (dn6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                uv7.e().n(this, 311);
                if (intValue2 == 200) {
                    try {
                        dn6Var.E = (GoogleSignInAccount) lze.b(intent2).getResult(bp.class);
                        dn6Var.h(null);
                        return;
                    } catch (bp e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
