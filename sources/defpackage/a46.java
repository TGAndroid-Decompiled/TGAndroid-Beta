package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a46 implements te7 {
    public final qi5 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public a46(LaunchActivity launchActivity, qi5 qi5Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = qi5Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            jj.r0((e) b00.g(1, launchActivity.e0), null, xd6.M0(2131748821, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void l(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        cv1 cv1Var = new cv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            cv1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(cv1Var);
    }
}
