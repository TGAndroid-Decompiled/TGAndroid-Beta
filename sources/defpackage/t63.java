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
                blb blbVar = (blb) obj;
                blbVar.a = true;
                blbVar.notifyDataSetChanged();
                return;
            case 1:
                pb6 pb6Var = (pb6) obj;
                if (pb6Var.P.isShowing()) {
                    pb6Var.h();
                    return;
                }
                return;
            case 2:
                hx8 hx8Var = (hx8) obj;
                ProfileActivity profileActivity = hx8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                hx8Var.a(false);
                hx8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        ol.e3(new qj8(hx8Var, (byte) 14), 500L);
                        return;
                    } else {
                        hx8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((foc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                blb blbVar = (blb) obj;
                blbVar.a = false;
                blbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((pb6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((foc) obj).f();
                return;
        }
    }
}
