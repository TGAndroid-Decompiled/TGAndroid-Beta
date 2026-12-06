package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class tx0 implements Runnable {
    public final byte a;
    public final vx0 b;

    public tx0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                ay0 ay0Var = vx0Var.d;
                toggleuseremojistatuspermission.bot = qh7.s1(ay0Var.I).o1(ay0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(ay0Var.I).sendRequest(toggleuseremojistatuspermission, new ux0(vx0Var, (byte) 1));
                return;
            case 1:
                ay0 ay0Var2 = vx0Var.d;
                wr0.d(ay0Var2.getContext(), ay0Var2.I, ay0Var2.J).k(false, null);
                return;
            default:
                ay0 ay0Var3 = vx0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    fp5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.a3(ay0Var3.J));
                    ul.h3(parentLayout, "botPermissionLocation");
                    ay0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
