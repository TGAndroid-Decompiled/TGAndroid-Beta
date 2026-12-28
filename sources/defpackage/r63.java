package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class r63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public r63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                knb knbVar = (knb) obj;
                knbVar.a = true;
                knbVar.notifyDataSetChanged();
                return;
            case 1:
                ne6 ne6Var = (ne6) obj;
                if (ne6Var.S.isShowing()) {
                    ne6Var.g();
                    return;
                }
                return;
            case 2:
                k09 k09Var = (k09) obj;
                ProfileActivity profileActivity = k09Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                k09Var.a(false);
                k09Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        nm.i3(new qy8(k09Var, (byte) 3), 500L);
                        return;
                    } else {
                        k09Var.c();
                        return;
                    }
                }
                return;
            default:
                ((dff) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                knb knbVar = (knb) obj;
                knbVar.a = false;
                knbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((ne6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((dff) obj).f();
                return;
        }
    }
}
