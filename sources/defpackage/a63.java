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
                jkb jkbVar = (jkb) obj;
                jkbVar.a = true;
                jkbVar.notifyDataSetChanged();
                return;
            case 1:
                wa6 wa6Var = (wa6) obj;
                if (wa6Var.P.isShowing()) {
                    wa6Var.h();
                    return;
                }
                return;
            case 2:
                rw8 rw8Var = (rw8) obj;
                ProfileActivity profileActivity = rw8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                rw8Var.a(false);
                rw8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new bj8(rw8Var, (byte) 15), 500L);
                        return;
                    } else {
                        rw8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((lnc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jkb jkbVar = (jkb) obj;
                jkbVar.a = false;
                jkbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((wa6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((lnc) obj).f();
                return;
        }
    }
}
