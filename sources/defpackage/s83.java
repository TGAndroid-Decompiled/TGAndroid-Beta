package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class s83 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public s83(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mxb mxbVar = (mxb) obj;
                mxbVar.a = true;
                mxbVar.notifyDataSetChanged();
                return;
            case 1:
                pj6 pj6Var = (pj6) obj;
                if (pj6Var.S.isShowing()) {
                    pj6Var.g();
                    return;
                }
                return;
            case 2:
                w79 w79Var = (w79) obj;
                ProfileActivity profileActivity = w79Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                w79Var.a(false);
                w79Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        cm.g3(new pr8(w79Var, (byte) 25), 500L);
                        return;
                    } else {
                        w79Var.c();
                        return;
                    }
                }
                return;
            default:
                ((z2d) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mxb mxbVar = (mxb) obj;
                mxbVar.a = false;
                mxbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((pj6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((z2d) obj).f();
                return;
        }
    }
}
