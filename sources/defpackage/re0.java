package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class re0 implements a38 {
    public final byte a;
    public final Object b;

    public re0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                se0 se0Var = (se0) obj;
                if (se0Var.g && i == se0Var.e) {
                    se0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                js6 js6Var = (js6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                e38.e().n(this, 315);
                if (intValue == 200) {
                    try {
                        js6Var.J = (GoogleSignInAccount) yvg.b(intent).getResult(aq.class);
                        js6Var.h(null);
                        return;
                    } catch (aq e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                mt6 mt6Var = (mt6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                e38.e().n(this, 315);
                if (intValue2 == 200) {
                    try {
                        mt6Var.H = (GoogleSignInAccount) yvg.b(intent2).getResult(aq.class);
                        mt6Var.h(null);
                        return;
                    } catch (aq e2) {
                        mk4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
