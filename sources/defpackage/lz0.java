package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_bots_toggleUserEmojiStatusPermission;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class lz0 implements Runnable {
    public final byte a;
    public final nz0 b;

    public lz0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                TLMethod_bots_toggleUserEmojiStatusPermission tLMethod_bots_toggleUserEmojiStatusPermission = new TLMethod_bots_toggleUserEmojiStatusPermission();
                sz0 sz0Var = nz0Var.d;
                tLMethod_bots_toggleUserEmojiStatusPermission.bot = pq7.v1(sz0Var.L).r1(sz0Var.M);
                tLMethod_bots_toggleUserEmojiStatusPermission.enabled = false;
                ConnectionsManager.getInstance(sz0Var.L).sendRequest(tLMethod_bots_toggleUserEmojiStatusPermission, new mz0(nz0Var, (byte) 1));
                return;
            case 1:
                sz0 sz0Var2 = nz0Var.d;
                st0.d(sz0Var2.getContext(), sz0Var2.L, sz0Var2.M).k(false, null);
                return;
            default:
                sz0 sz0Var3 = nz0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    hx5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(sz0Var3.M));
                    cn.j3(parentLayout, "botPermissionLocation");
                    sz0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
