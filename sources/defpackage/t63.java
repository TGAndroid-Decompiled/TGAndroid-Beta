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
                pmb pmbVar = (pmb) obj;
                pmbVar.a = true;
                pmbVar.notifyDataSetChanged();
                return;
            case 1:
                bc6 bc6Var = (bc6) obj;
                if (bc6Var.P.isShowing()) {
                    bc6Var.g();
                    return;
                }
                return;
            case 2:
                oy8 oy8Var = (oy8) obj;
                ProfileActivity profileActivity = oy8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                oy8Var.a(false);
                oy8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        pl.f3(new vj8(oy8Var, (byte) 19), 500L);
                        return;
                    } else {
                        oy8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((vpc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pmb pmbVar = (pmb) obj;
                pmbVar.a = false;
                pmbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((bc6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((vpc) obj).f();
                return;
        }
    }
}
