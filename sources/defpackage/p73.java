package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class p73 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public p73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                npb npbVar = (npb) obj;
                npbVar.a = true;
                npbVar.notifyDataSetChanged();
                return;
            case 1:
                le6 le6Var = (le6) obj;
                if (le6Var.P.isShowing()) {
                    le6Var.f();
                    return;
                }
                return;
            case 2:
                e19 e19Var = (e19) obj;
                ProfileActivity profileActivity = e19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                e19Var.a(false);
                e19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new il8(e19Var, (byte) 25), 500L);
                        return;
                    } else {
                        e19Var.c();
                        return;
                    }
                }
                return;
            default:
                ((rsc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                npb npbVar = (npb) obj;
                npbVar.a = false;
                npbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((le6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((rsc) obj).f();
                return;
        }
    }
}
