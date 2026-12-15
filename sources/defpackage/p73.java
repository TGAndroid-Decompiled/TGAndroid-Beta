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
                lpb lpbVar = (lpb) obj;
                lpbVar.a = true;
                lpbVar.notifyDataSetChanged();
                return;
            case 1:
                je6 je6Var = (je6) obj;
                if (je6Var.P.isShowing()) {
                    je6Var.f();
                    return;
                }
                return;
            case 2:
                c19 c19Var = (c19) obj;
                ProfileActivity profileActivity = c19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                c19Var.a(false);
                c19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new hl8(c19Var, (byte) 24), 500L);
                        return;
                    } else {
                        c19Var.c();
                        return;
                    }
                }
                return;
            default:
                ((psc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lpb lpbVar = (lpb) obj;
                lpbVar.a = false;
                lpbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((je6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((psc) obj).f();
                return;
        }
    }
}
