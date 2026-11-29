package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s36 implements ne7 {
    public final hi5 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public s36(LaunchActivity launchActivity, hi5 hi5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = hi5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            jk.r0((e) b10.g(1, launchActivity.e0), null, nd6.M0(2131748797, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zv1 zv1Var = new zv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zv1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(zv1Var);
    }
}
