package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l76 implements zh7 {
    public final b76 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public l76(LaunchActivity launchActivity, b76 b76Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = b76Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ck.r0((e) j10.g(1, launchActivity.e0), null, jh6.M0(2131748805, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        hw1 hw1Var = new hw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            hw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).R(hw1Var);
    }
}
