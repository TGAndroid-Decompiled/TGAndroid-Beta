package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class d73 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public d73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tnb tnbVar = (tnb) obj;
                tnbVar.a = true;
                tnbVar.notifyDataSetChanged();
                return;
            case 1:
                ld6 ld6Var = (ld6) obj;
                if (ld6Var.P.isShowing()) {
                    ld6Var.g();
                    return;
                }
                return;
            case 2:
                g09 g09Var = (g09) obj;
                ProfileActivity profileActivity = g09Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                g09Var.a(false);
                g09Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new mk8(g09Var, (byte) 24), 500L);
                        return;
                    } else {
                        g09Var.c();
                        return;
                    }
                }
                return;
            default:
                ((wqc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tnb tnbVar = (tnb) obj;
                tnbVar.a = false;
                tnbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((ld6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((wqc) obj).f();
                return;
        }
    }
}
