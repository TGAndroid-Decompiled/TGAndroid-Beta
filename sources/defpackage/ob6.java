package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class ob6 implements vo3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public ob6(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override
    public final boolean I() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                long j = ((rr7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = ep7.s1(i3).q1(user);
                noa.B(i3).o0(ep7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle m = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (gl3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (ep7.s1(i3).C(m, bp3Var, null, null)) {
                    v18.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new zw1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.G1;
                long j2 = ((rr7) arrayList.get(0)).a;
                Bundle m2 = xv2.m("scrollToTopOnResume", true);
                if (gl3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (gl3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", muc.p(user));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (ep7.s1(i3).C(m2, bp3Var, null, null)) {
                    v18.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new zw1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        byte b = this.a;
        return false;
    }

    public ob6(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
