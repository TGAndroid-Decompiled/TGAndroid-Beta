package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class sd6 implements to7 {
    public final xb6 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public sd6(LaunchActivity launchActivity, xb6 xb6Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = xb6Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            ek.r0((e) y40.g(1, launchActivity.h0), null, on6.M0(2131748760, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void i(boolean z) {
        try {
            this.a.run();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zw1 zw1Var = new zw1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zw1Var.f6 = chatInvite;
        }
        ((ActionBarLayout) this.e.N()).R(zw1Var);
    }
}
