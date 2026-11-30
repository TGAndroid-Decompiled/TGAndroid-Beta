package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class f53 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public f53(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                djb djbVar = (djb) obj;
                djbVar.a = true;
                djbVar.notifyDataSetChanged();
                return;
            case 1:
                y96 y96Var = (y96) obj;
                if (y96Var.P.isShowing()) {
                    y96Var.g();
                    return;
                }
                return;
            case 2:
                nv8 nv8Var = (nv8) obj;
                ProfileActivity profileActivity = nv8Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                nv8Var.a(false);
                nv8Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        hl.e3(new hk8(nv8Var, (byte) 11), 500L);
                        return;
                    } else {
                        nv8Var.c();
                        return;
                    }
                }
                return;
            default:
                ((emc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                djb djbVar = (djb) obj;
                djbVar.a = false;
                djbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((y96) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((emc) obj).f();
                return;
        }
    }
}
