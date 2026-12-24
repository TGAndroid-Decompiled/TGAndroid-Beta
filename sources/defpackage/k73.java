package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class k73 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public k73(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                trb trbVar = (trb) obj;
                trbVar.a = true;
                trbVar.notifyDataSetChanged();
                return;
            case 1:
                xe6 xe6Var = (xe6) obj;
                if (xe6Var.P.isShowing()) {
                    xe6Var.f();
                    return;
                }
                return;
            case 2:
                q29 q29Var = (q29) obj;
                ProfileActivity profileActivity = q29Var.n;
                int realCount = profileActivity.o0.getRealCount();
                if (profileActivity.B0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.N.F) {
                    profileActivity.B0 = (byte) 1;
                }
                q29Var.a(false);
                q29Var.b(1.0f);
                if (profileActivity.r0 != null) {
                    if (profileActivity.T0.y()) {
                        bm.h3(new zm8(q29Var, (byte) 23), 500L);
                        return;
                    } else {
                        q29Var.c();
                        return;
                    }
                }
                return;
            default:
                ((yvc) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                trb trbVar = (trb) obj;
                trbVar.a = false;
                trbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((xe6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((yvc) obj).f();
                return;
        }
    }
}
