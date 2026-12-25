package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class vc6 implements yp3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public vc6(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((ps7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = cq7.w1(i3).u1(user);
                epa.B(i3).o0(cq7.w1(i3).n1(j), tL_inputMediaGame, 0L, 0L);
                Bundle m = yw2.m("scrollToTopOnResume", true);
                if (im3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (im3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (cq7.w1(i3).C(m, eq3Var, null, null)) {
                    v28.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wx1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((ps7) arrayList.get(0)).a;
                Bundle m2 = yw2.m("scrollToTopOnResume", true);
                if (im3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (im3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", lvc.p(user));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (cq7.w1(i3).C(m2, eq3Var, null, null)) {
                    v28.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wx1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    public vc6(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
