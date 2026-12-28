package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class ae0 implements uv7 {
    public final byte a;
    public final Object b;

    public ae0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd0 yd0Var = (yd0) obj;
                if (yd0Var.g && i == yd0Var.e) {
                    switch (yd0Var.h) {
                        case 0:
                            vub vubVar = (vub) objArr[0];
                            if (vubVar != null && vubVar.id == ((tub) yd0Var.c).id && (z = yd0Var.g)) {
                                if (z) {
                                    yd0Var.g = false;
                                    yd0Var.b.n(yd0Var.a, yd0Var.e);
                                }
                                yd0Var.f.accept(vubVar);
                                return;
                            }
                            return;
                        default:
                            if (((Long) objArr[0]).longValue() == ((qzc) yd0Var.c).id) {
                                rzc rzcVar = (rzc) objArr[1];
                                boolean z2 = yd0Var.g;
                                if (z2) {
                                    if (z2) {
                                        yd0Var.g = false;
                                        yd0Var.b.n(yd0Var.a, yd0Var.e);
                                    }
                                    yd0Var.f.accept(rzcVar);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
                return;
            case 1:
                bm6 bm6Var = (bm6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                yv7.e().n(this, 315);
                if (intValue == 200) {
                    try {
                        bm6Var.J = (GoogleSignInAccount) umh.b(intent).getResult(np.class);
                        bm6Var.h(null);
                        return;
                    } catch (np e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                en6 en6Var = (en6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                yv7.e().n(this, 315);
                if (intValue2 == 200) {
                    try {
                        en6Var.H = (GoogleSignInAccount) umh.b(intent2).getResult(np.class);
                        en6Var.h(null);
                        return;
                    } catch (np e2) {
                        tg4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
