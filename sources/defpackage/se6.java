package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class se6 implements zp7 {
    public final hc6 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public se6(LaunchActivity launchActivity, hc6 hc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = hc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dl.r0((e) w50.g(1, launchActivity.h0), null, qo6.M0(2131748717, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void b() {
        try {
            this.a.run();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        rx1 rx1Var = new rx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            rx1Var.h6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(rx1Var);
    }
}
