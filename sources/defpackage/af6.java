package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class af6 implements eq7 {
    public final pc6 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public af6(LaunchActivity launchActivity, pc6 pc6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = pc6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            el.r0((e) y50.g(1, launchActivity.h0), null, xo6.M0(2131748714, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void f(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        yx1 yx1Var = new yx1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            yx1Var.g6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).S(yx1Var);
    }
}
