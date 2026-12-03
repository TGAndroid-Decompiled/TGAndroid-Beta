package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class u63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public u63(Object obj, byte b) {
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
                rb6 rb6Var = (rb6) obj;
                if (rb6Var.P.isShowing()) {
                    rb6Var.h();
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
                        pl.f3(new rj8(ix8Var, (byte) 15), 500L);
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
                ((rb6) obj).dismiss();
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
