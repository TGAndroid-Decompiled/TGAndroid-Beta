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
                apb apbVar = (apb) obj;
                apbVar.a = true;
                apbVar.notifyDataSetChanged();
                return;
            case 1:
                ge6 ge6Var = (ge6) obj;
                if (ge6Var.P.isShowing()) {
                    ge6Var.f();
                    return;
                }
                return;
            case 2:
                y09 y09Var = (y09) obj;
                ProfileActivity profileActivity = y09Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                y09Var.a(false);
                y09Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new dl8(y09Var, (byte) 24), 500L);
                        return;
                    } else {
                        y09Var.c();
                        return;
                    }
                }
                return;
            default:
                ((fsc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                apb apbVar = (apb) obj;
                apbVar.a = false;
                apbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((ge6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((fsc) obj).f();
                return;
        }
    }
}
