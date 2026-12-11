package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class hd0 implements nu7 {
    public final byte a;
    public final Object b;

    public hd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                id0 id0Var = (id0) obj;
                if (id0Var.g && i == id0Var.e) {
                    id0Var.b(objArr);
                    return;
                }
                return;
            case 1:
                zk6 zk6Var = (zk6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                ru7.e().n(this, 311);
                if (intValue == 200) {
                    try {
                        zk6Var.G = (GoogleSignInAccount) dxe.b(intent).getResult(ap.class);
                        zk6Var.h(null);
                        return;
                    } catch (ap e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                cm6 cm6Var = (cm6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                ru7.e().n(this, 311);
                if (intValue2 == 200) {
                    try {
                        cm6Var.E = (GoogleSignInAccount) dxe.b(intent2).getResult(ap.class);
                        cm6Var.h(null);
                        return;
                    } catch (ap e2) {
                        lf4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
