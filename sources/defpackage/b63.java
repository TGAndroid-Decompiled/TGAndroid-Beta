package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class b63 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public b63(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gib gibVar = (gib) obj;
                gibVar.a = true;
                gibVar.notifyDataSetChanged();
                return;
            case 1:
                q96 q96Var = (q96) obj;
                if (q96Var.P.isShowing()) {
                    q96Var.g();
                    return;
                }
                return;
            case 2:
                nu8 nu8Var = (nu8) obj;
                ProfileActivity profileActivity = nu8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                nu8Var.a(false);
                nu8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        hm.d3(new aj8(nu8Var, (byte) 12), 500L);
                        return;
                    } else {
                        nu8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((hlc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gib gibVar = (gib) obj;
                gibVar.a = false;
                gibVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((q96) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((hlc) obj).f();
                return;
        }
    }
}
