package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class kz0 implements Runnable {
    public final byte a;
    public final mz0 b;

    public kz0(mz0 mz0Var, byte b) {
        this.a = b;
        this.b = mz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mz0 mz0Var = this.b;
        switch (b) {
            case 0:
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                rz0 rz0Var = mz0Var.d;
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = cq7.w1(rz0Var.L).s1(rz0Var.M);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = false;
                ConnectionsManager.getInstance(rz0Var.L).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new lz0(mz0Var, (byte) 1));
                return;
            case 1:
                rz0 rz0Var2 = mz0Var.d;
                rt0.d(rz0Var2.getContext(), rz0Var2.L, rz0Var2.M).k(false, null);
                return;
            default:
                rz0 rz0Var3 = mz0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    dx5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(rz0Var3.M));
                    cn.j3(parentLayout, "botPermissionLocation");
                    rz0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
