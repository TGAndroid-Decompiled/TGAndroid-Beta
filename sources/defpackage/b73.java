package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class b73 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public b73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pnb pnbVar = (pnb) obj;
                pnbVar.a = true;
                pnbVar.notifyDataSetChanged();
                return;
            case 1:
                kd6 kd6Var = (kd6) obj;
                if (kd6Var.P.isShowing()) {
                    kd6Var.f();
                    return;
                }
                return;
            case 2:
                wz8 wz8Var = (wz8) obj;
                ProfileActivity profileActivity = wz8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                wz8Var.a(false);
                wz8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        am.g3(new ok8(wz8Var, (byte) 22), 500L);
                        return;
                    } else {
                        wz8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((mqc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pnb pnbVar = (pnb) obj;
                pnbVar.a = false;
                pnbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((kd6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((mqc) obj).f();
                return;
        }
    }
}
