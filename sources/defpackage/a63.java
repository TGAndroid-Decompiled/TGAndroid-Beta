package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class a63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public a63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fkb fkbVar = (fkb) obj;
                fkbVar.a = true;
                fkbVar.notifyDataSetChanged();
                return;
            case 1:
                wa6 wa6Var = (wa6) obj;
                if (wa6Var.P.isShowing()) {
                    wa6Var.h();
                    return;
                }
                return;
            case 2:
                nw8 nw8Var = (nw8) obj;
                ProfileActivity profileActivity = nw8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                nw8Var.a(false);
                nw8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new xi8(nw8Var, (byte) 15), 500L);
                        return;
                    } else {
                        nw8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((enc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fkb fkbVar = (fkb) obj;
                fkbVar.a = false;
                fkbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((wa6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((enc) obj).f();
                return;
        }
    }
}
