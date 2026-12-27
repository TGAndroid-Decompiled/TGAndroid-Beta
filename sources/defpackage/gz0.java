package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class gz0 implements Runnable {
    public final byte a;
    public final iz0 b;

    public gz0(iz0 iz0Var, byte b) {
        this.a = b;
        this.b = iz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz0 iz0Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                nz0 nz0Var = iz0Var.d;
                tLMethod.bot = kq7.w1(nz0Var.L).s1(nz0Var.M);
                tLMethod.enabled = false;
                ConnectionsManager.getInstance(nz0Var.L).sendRequest(tLMethod, new hz0(iz0Var, (byte) 1));
                return;
            case 1:
                nz0 nz0Var2 = iz0Var.d;
                nt0.d(nz0Var2.getContext(), nz0Var2.L, nz0Var2.M).k(false, null);
                return;
            default:
                nz0 nz0Var3 = iz0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    yw5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(nz0Var3.M));
                    an.k3(parentLayout, "botPermissionLocation");
                    nz0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
