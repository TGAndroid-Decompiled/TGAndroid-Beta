package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class a16 implements xj3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public a16(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean q(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, k2c k2cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                long j = ((qg7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = ce7.s1(i3).q1(user);
                eaa.B(i3).o0(ce7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle l = ks2.l("scrollToTopOnResume", true);
                if (fg3.B(j)) {
                    l.putInt("enc_id", (int) (j & 4294967295L));
                } else if (fg3.D(j)) {
                    l.putLong("user_id", j);
                } else {
                    l.putLong("chat_id", -j);
                }
                if (ce7.s1(i3).C(l, dk3Var, null, null)) {
                    ep7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cv1(l), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.C1;
                long j2 = ((qg7) arrayList.get(0)).a;
                Bundle l2 = ks2.l("scrollToTopOnResume", true);
                if (fg3.B(j2)) {
                    l2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (fg3.D(j2)) {
                    l2.putLong("user_id", j2);
                } else {
                    l2.putLong("chat_id", -j2);
                }
                l2.putString("attach_bot", cec.p(user));
                if (str != null) {
                    l2.putString("attach_bot_start_command", str);
                }
                if (ce7.s1(i3).C(l2, dk3Var, null, null)) {
                    ep7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new cv1(l2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean s(dk3 dk3Var) {
        byte b = this.a;
        return false;
    }

    public a16(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
