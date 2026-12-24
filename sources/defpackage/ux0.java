package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ux0 implements Runnable {
    public final byte a;
    public final wx0 b;

    public ux0(wx0 wx0Var, byte b) {
        this.a = b;
        this.b = wx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx0 wx0Var = this.b;
        switch (b) {
            case 0:
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                by0 by0Var = wx0Var.d;
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = pk7.u1(by0Var.I).q1(by0Var.J);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = false;
                ConnectionsManager.getInstance(by0Var.I).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new vx0(wx0Var, (byte) 1));
                return;
            case 1:
                by0 by0Var2 = wx0Var.d;
                as0.d(by0Var2.getContext(), by0Var2.I, by0Var2.J).k(false, null);
                return;
            default:
                by0 by0Var3 = wx0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    tr5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.d3(by0Var3.J));
                    bm.j3(parentLayout, "botPermissionLocation");
                    by0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
