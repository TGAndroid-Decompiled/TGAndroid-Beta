package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class s56 implements og7 {
    public final ok5 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public s56(LaunchActivity launchActivity, ok5 ok5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = ok5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            qj.r0((e) z00.g(1, launchActivity.e0), null, pf6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        bw1 bw1Var = new bw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            bw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(bw1Var);
    }
}
