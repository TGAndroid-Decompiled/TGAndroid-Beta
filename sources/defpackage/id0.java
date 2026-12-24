package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class id0 implements tw7 {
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
                nm6 nm6Var = (nm6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                xw7.e().n(this, 314);
                if (intValue == 200) {
                    try {
                        nm6Var.G = (GoogleSignInAccount) m2f.b(intent).getResult(bp.class);
                        nm6Var.h(null);
                        return;
                    } catch (bp e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                qn6 qn6Var = (qn6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                xw7.e().n(this, 314);
                if (intValue2 == 200) {
                    try {
                        qn6Var.E = (GoogleSignInAccount) m2f.b(intent2).getResult(bp.class);
                        qn6Var.h(null);
                        return;
                    } catch (bp e2) {
                        zf4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
