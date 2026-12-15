package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class j66 implements im3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public j66(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, dac dacVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                long j = ((bm7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = oj7.s1(i3).q1(user);
                tga.B(i3).o0(oj7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle j2 = zu2.j("scrollToTopOnResume", true);
                if (si3.B(j)) {
                    j2.putInt("enc_id", (int) (j & 4294967295L));
                } else if (si3.D(j)) {
                    j2.putLong("user_id", j);
                } else {
                    j2.putLong("chat_id", -j);
                }
                if (oj7.s1(i3).C(j2, om3Var, null, null)) {
                    uv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new gw1(j2), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.D1;
                long j3 = ((bm7) arrayList.get(0)).a;
                Bundle j4 = zu2.j("scrollToTopOnResume", true);
                if (si3.B(j3)) {
                    j4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (si3.D(j3)) {
                    j4.putLong("user_id", j3);
                } else {
                    j4.putLong("chat_id", -j3);
                }
                j4.putString("attach_bot", wlc.p(user));
                if (str != null) {
                    j4.putString("attach_bot_start_command", str);
                }
                if (oj7.s1(i3).C(j4, om3Var, null, null)) {
                    uv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new gw1(j4), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public j66(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
