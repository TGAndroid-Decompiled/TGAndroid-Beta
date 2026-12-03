package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ox0 implements Runnable {
    public final byte a;
    public final qx0 b;

    public ox0(qx0 qx0Var, byte b) {
        this.a = b;
        this.b = qx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx0 qx0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                vx0 vx0Var = qx0Var.d;
                toggleuseremojistatuspermission.bot = ah7.s1(vx0Var.I).o1(vx0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(vx0Var.I).sendRequest(toggleuseremojistatuspermission, new px0(qx0Var, (byte) 1));
                return;
            case 1:
                vx0 vx0Var2 = qx0Var.d;
                rr0.d(vx0Var2.getContext(), vx0Var2.I, vx0Var2.J).k(false, null);
                return;
            default:
                vx0 vx0Var3 = qx0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    so5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.Q2(vx0Var3.J));
                    pl.h3(parentLayout, "botPermissionLocation");
                    vx0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
