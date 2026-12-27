package defpackage;

import android.database.DataSetObserver;
import org.telegram.ui.ProfileActivity;
public final class n93 extends DataSetObserver {
    public final byte a;
    public final Object b;

    public n93(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                izb izbVar = (izb) obj;
                izbVar.a = true;
                izbVar.notifyDataSetChanged();
                return;
            case 1:
                sk6 sk6Var = (sk6) obj;
                if (sk6Var.S.isShowing()) {
                    sk6Var.f();
                    return;
                }
                return;
            case 2:
                e99 e99Var = (e99) obj;
                ProfileActivity profileActivity = e99Var.n;
                int realCount = profileActivity.r0.getRealCount();
                if (profileActivity.E0 == 0 && realCount > 1 && realCount <= 20 && profileActivity.Q.I) {
                    profileActivity.E0 = (byte) 1;
                }
                e99Var.a(false);
                e99Var.b(1.0f);
                if (profileActivity.u0 != null) {
                    if (profileActivity.W0.y()) {
                        an.i3(new d99(e99Var, (byte) 0), 500L);
                        return;
                    } else {
                        e99Var.c();
                        return;
                    }
                }
                return;
            default:
                ((poe) obj).f();
                return;
        }
    }

    @Override
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                izb izbVar = (izb) obj;
                izbVar.a = false;
                izbVar.notifyDataSetInvalidated();
                return;
            case 1:
                ((sk6) obj).dismiss();
                return;
            case 2:
            default:
                super.onInvalidated();
                return;
            case 3:
                ((poe) obj).f();
                return;
        }
    }
}
