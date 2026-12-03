package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class nx0 implements Runnable {
    public final byte a;
    public final px0 b;

    public nx0(px0 px0Var, byte b) {
        this.a = b;
        this.b = px0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px0 px0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                ux0 ux0Var = px0Var.d;
                toggleuseremojistatuspermission.bot = yg7.s1(ux0Var.I).o1(ux0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(ux0Var.I).sendRequest(toggleuseremojistatuspermission, new ox0(px0Var, (byte) 1));
                return;
            case 1:
                ux0 ux0Var2 = px0Var.d;
                qr0.d(ux0Var2.getContext(), ux0Var2.I, ux0Var2.J).k(false, null);
                return;
            default:
                ux0 ux0Var3 = px0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    qo5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.Q2(ux0Var3.J));
                    ol.g3(parentLayout, "botPermissionLocation");
                    ux0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
