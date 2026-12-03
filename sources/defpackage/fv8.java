package defpackage;

import android.graphics.RectF;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class fv8 implements gj7, yv2 {
    public final ProfileActivity a;
    public final TLRPC.User b;

    public fv8(ProfileActivity profileActivity, TLRPC.User user) {
        this.a = profileActivity;
        this.b = user;
    }

    @Override
    public final void a() {
        RectF rectF = ProfileActivity.a7;
        this.a.H2(this.b);
    }

    @Override
    public final void i(boolean z) {
        e eVar;
        RectF rectF = ProfileActivity.a7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (fragmentStack != null && fragmentStack.size() >= 2) {
                eVar = (e) dq1.n(2, fragmentStack);
            } else {
                eVar = null;
            }
            if (eVar instanceof cw1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.N1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(es7.J2, Long.valueOf(profileActivity.i1), this.b, profileActivity.F2, Boolean.valueOf(z));
    }
}
