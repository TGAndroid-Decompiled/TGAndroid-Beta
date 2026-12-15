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
                hpb hpbVar = (hpb) obj;
                hpbVar.a = true;
                hpbVar.notifyDataSetChanged();
                return;
            case 1:
                ie6 ie6Var = (ie6) obj;
                if (ie6Var.P.isShowing()) {
                    ie6Var.f();
                    return;
                }
                return;
            case 2:
                b19 b19Var = (b19) obj;
                ProfileActivity profileActivity = b19Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                b19Var.a(false);
                b19Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.g3(new gl8(b19Var, (byte) 24), 500L);
                        return;
                    } else {
                        b19Var.c();
                        return;
                    }
                }
                return;
            default:
                ((nsc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hpb hpbVar = (hpb) obj;
                hpbVar.a = false;
                hpbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((ie6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((nsc) obj).f();
                return;
        }
    }
}
