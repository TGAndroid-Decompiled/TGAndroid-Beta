package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class p76 implements mi7 {
    public final g76 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public p76(LaunchActivity launchActivity, g76 g76Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = g76Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) k10.g(1, launchActivity.e0), null, kh6.M0(2131748813, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void m(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        kw1 kw1Var = new kw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            kw1Var.c6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).S(kw1Var);
    }
}
