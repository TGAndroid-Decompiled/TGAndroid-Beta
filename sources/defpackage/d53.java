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
                hib hibVar = (hib) obj;
                hibVar.a = true;
                hibVar.notifyDataSetChanged();
                return;
            case 1:
                db6 db6Var = (db6) obj;
                if (db6Var.S.isShowing()) {
                    db6Var.e();
                    return;
                }
                return;
            case 2:
                yw8 yw8Var = (yw8) obj;
                ProfileActivity profileActivity = yw8Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                yw8Var.a(false);
                yw8Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.z()) {
                        pm.i3(new nv8(yw8Var, (byte) 2), 500L);
                        return;
                    } else {
                        yw8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((erf) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                hib hibVar = (hib) obj;
                hibVar.a = false;
                hibVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((db6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((erf) obj).f();
                return;
        }
    }
}
