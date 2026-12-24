package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a96 implements ek7 {
    public final n86 a;
    public final boolean[] b;
    public final Bundle c;
    public final TLRPC.ChatInvite d;
    public final LaunchActivity e;

    public a96(LaunchActivity launchActivity, n86 n86Var, boolean[] zArr, Bundle bundle, TLRPC.ChatInvite chatInvite) {
        this.e = launchActivity;
        this.a = n86Var;
        this.b = zArr;
        this.c = bundle;
        this.d = chatInvite;
    }

    @Override
    public final void a() {
        LaunchActivity launchActivity = this.e;
        if (!launchActivity.isFinishing()) {
            dk.r0((e) o40.h(1, launchActivity.e0), null, wi6.M0(2131748747, null), null);
        }
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void e() {
        try {
            this.a.run();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        if (this.b[0]) {
            return;
        }
        zv1 zv1Var = new zv1(this.c);
        TLRPC.ChatInvite chatInvite = this.d;
        if (chatInvite instanceof TLRPC.TL_chatInvitePeek) {
            zv1Var.d6 = chatInvite;
        }
        ((ActionBarLayout) this.e.O()).R(zv1Var);
    }
}
