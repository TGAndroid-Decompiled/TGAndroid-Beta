package defpackage;

import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class ae0 implements ax7 {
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
                            dxb dxbVar = (dxb) objArr[0];
                            if (dxbVar != null && dxbVar.id == ((bxb) yd0Var.c).id && (z = yd0Var.g)) {
                                if (z) {
                                    yd0Var.g = false;
                                    yd0Var.b.n(yd0Var.a, yd0Var.e);
                                }
                                yd0Var.f.accept(dxbVar);
                                return;
                            }
                            return;
                        default:
                            if (((Long) objArr[0]).longValue() == ((k2d) yd0Var.c).id) {
                                l2d l2dVar = (l2d) objArr[1];
                                boolean z2 = yd0Var.g;
                                if (z2) {
                                    if (z2) {
                                        yd0Var.g = false;
                                        yd0Var.b.n(yd0Var.a, yd0Var.e);
                                    }
                                    yd0Var.f.accept(l2dVar);
                                    return;
                                }
                                return;
                            }
                            return;
                    }
                }
                return;
            case 1:
                vm6 vm6Var = (vm6) obj;
                int intValue = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent = (Intent) objArr[2];
                ex7.e().n(this, 315);
                if (intValue == 200) {
                    try {
                        vm6Var.J = (GoogleSignInAccount) nqh.b(intent).getResult(np.class);
                        vm6Var.h(null);
                        return;
                    } catch (np e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                bo6 bo6Var = (bo6) obj;
                int intValue2 = ((Integer) objArr[0]).intValue();
                ((Integer) objArr[1]).getClass();
                Intent intent2 = (Intent) objArr[2];
                ex7.e().n(this, 315);
                if (intValue2 == 200) {
                    try {
                        bo6Var.H = (GoogleSignInAccount) nqh.b(intent2).getResult(np.class);
                        bo6Var.h(null);
                        return;
                    } catch (np e2) {
                        ug4.g(e2, true);
                        return;
                    }
                }
                return;
        }
    }
}
