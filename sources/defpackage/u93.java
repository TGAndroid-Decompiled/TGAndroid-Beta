package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class u93 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public u93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iyb iybVar = (iyb) obj;
                iybVar.a = true;
                iybVar.notifyDataSetChanged();
                return;
            case 1:
                wk6 wk6Var = (wk6) obj;
                if (wk6Var.S.isShowing()) {
                    wk6Var.g();
                    return;
                }
                return;
            case 2:
                j89 j89Var = (j89) obj;
                ProfileActivity profileActivity = j89Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                j89Var.a(false);
                j89Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cn.h3(new s69(j89Var, (byte) 2), 500L);
                        return;
                    } else {
                        j89Var.c();
                        return;
                    }
                }
                return;
            default:
                ((y3d) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iyb iybVar = (iyb) obj;
                iybVar.a = false;
                iybVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((wk6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((y3d) obj).f();
                return;
        }
    }
}
