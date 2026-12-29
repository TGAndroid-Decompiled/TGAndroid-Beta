package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class s63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public s63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spb spbVar = (spb) obj;
                spbVar.a = true;
                spbVar.notifyDataSetChanged();
                return;
            case 1:
                re6 re6Var = (re6) obj;
                if (re6Var.S.isShowing()) {
                    re6Var.g();
                    return;
                }
                return;
            case 2:
                b29 b29Var = (b29) obj;
                ProfileActivity profileActivity = b29Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                b29Var.a(false);
                b29Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.z()) {
                        nm.i3(new gz8(b29Var, (byte) 5), 500L);
                        return;
                    } else {
                        b29Var.c();
                        return;
                    }
                }
                return;
            default:
                ((ajf) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spb spbVar = (spb) obj;
                spbVar.a = false;
                spbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((re6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((ajf) obj).f();
                return;
        }
    }
}
