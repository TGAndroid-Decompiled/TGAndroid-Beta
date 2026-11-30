package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class d53 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public d53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                whb whbVar = (whb) obj;
                whbVar.a = true;
                whbVar.notifyDataSetChanged();
                return;
            case 1:
                v86 v86Var = (v86) obj;
                if (v86Var.P.isShowing()) {
                    v86Var.g();
                    return;
                }
                return;
            case 2:
                eu8 eu8Var = (eu8) obj;
                ProfileActivity profileActivity = eu8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                eu8Var.a(false);
                eu8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        gl.e3(new om8(eu8Var, (byte) 11), 500L);
                        return;
                    } else {
                        eu8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((wkc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                whb whbVar = (whb) obj;
                whbVar.a = false;
                whbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((v86) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((wkc) obj).f();
                return;
        }
    }
}
