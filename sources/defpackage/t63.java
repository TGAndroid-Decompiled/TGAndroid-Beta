package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class t63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public t63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                clb clbVar = (clb) obj;
                clbVar.a = true;
                clbVar.notifyDataSetChanged();
                return;
            case 1:
                qb6 qb6Var = (qb6) obj;
                if (qb6Var.P.isShowing()) {
                    qb6Var.h();
                    return;
                }
                return;
            case 2:
                ix8 ix8Var = (ix8) obj;
                ProfileActivity profileActivity = ix8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                ix8Var.a(false);
                ix8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        ol.e3(new rj8(ix8Var, (byte) 14), 500L);
                        return;
                    } else {
                        ix8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((goc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                clb clbVar = (clb) obj;
                clbVar.a = false;
                clbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((qb6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((goc) obj).f();
                return;
        }
    }
}
