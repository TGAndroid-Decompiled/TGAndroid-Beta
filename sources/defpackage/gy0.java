package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class gy0 implements Runnable {
    public final byte a;
    public final iy0 b;

    public gy0(iy0 iy0Var, byte b) {
        this.a = b;
        this.b = iy0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iy0 iy0Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                ny0 ny0Var = iy0Var.d;
                tLMethod.bot = mk7.w1(ny0Var.L).s1(ny0Var.M);
                tLMethod.enabled = false;
                ConnectionsManager.getInstance(ny0Var.L).sendRequest(tLMethod, new hy0(iy0Var, (byte) 1));
                return;
            case 1:
                ny0 ny0Var2 = iy0Var.d;
                ps0.d(ny0Var2.getContext(), ny0Var2.L, ny0Var2.M).k(false, null);
                return;
            default:
                ny0 ny0Var3 = iy0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    lr5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(ny0Var3.M));
                    nm.k3(parentLayout, "botPermissionLocation");
                    ny0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
