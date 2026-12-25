package defpackage;

import android.graphics.RectF;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class b69 implements hs7, yy2 {
    public final ProfileActivity a;
    public final TLRPC.User b;

    public b69(ProfileActivity profileActivity, TLRPC.User user) {
        this.a = profileActivity;
        this.b = user;
    }

    @Override
    public final void b() {
        RectF rectF = ProfileActivity.o7;
        this.a.d3(this.b);
    }

    @Override
    public final void p(boolean z) {
        e eVar;
        RectF rectF = ProfileActivity.o7;
        ProfileActivity profileActivity = this.a;
        if (profileActivity.getParentLayout() != null) {
            List fragmentStack = profileActivity.getParentLayout().getFragmentStack();
            if (fragmentStack != null && fragmentStack.size() >= 2) {
                eVar = (e) bs1.n(2, fragmentStack);
            } else {
                eVar = null;
            }
            if (eVar instanceof wx1) {
                ((ActionBarLayout) profileActivity.getParentLayout()).a0(fragmentStack.size() - 2);
            }
        }
        profileActivity.Q1 = true;
        profileActivity.finishFragment();
        profileActivity.getNotificationCenter().k(v28.L2, Long.valueOf(profileActivity.l1), this.b, profileActivity.I2, Boolean.valueOf(z));
    }
}
