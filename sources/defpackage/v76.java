package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class v76 implements im3 {
    public final byte a = 1;
    public final LaunchActivity b;
    public final String c;
    public final int d;
    public final TLRPC.User e;

    public v76(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.c = str;
        this.d = i;
        this.e = user;
    }

    @Override
    public final boolean H() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        byte b = this.a;
        TLRPC.User user = this.e;
        int i3 = this.d;
        String str = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.G1;
                long j = ((dn7) arrayList.get(0)).a;
                Bundle j2 = xu2.j("scrollToTopOnResume", true);
                if (qi3.B(j)) {
                    j2.putInt("enc_id", (int) (j & 4294967295L));
                } else if (qi3.D(j)) {
                    j2.putLong("user_id", j);
                } else {
                    j2.putLong("chat_id", -j);
                }
                j2.putString("attach_bot", moc.p(user));
                if (str != null) {
                    j2.putString("attach_bot_start_command", str);
                }
                if (pk7.u1(i3).C(j2, om3Var, null, null)) {
                    xw7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).T(new zv1(j2), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.G1;
                long j3 = ((dn7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = pk7.u1(i3).s1(user);
                pia.B(i3).o0(pk7.u1(i3).l1(j3), tL_inputMediaGame, 0L, 0L);
                Bundle j4 = xu2.j("scrollToTopOnResume", true);
                if (qi3.B(j3)) {
                    j4.putInt("enc_id", (int) (j3 & 4294967295L));
                } else if (qi3.D(j3)) {
                    j4.putLong("user_id", j3);
                } else {
                    j4.putLong("chat_id", -j3);
                }
                if (pk7.u1(i3).C(j4, om3Var, null, null)) {
                    xw7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).T(new zv1(j4), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean t(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    public v76(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.e = user;
        this.c = str;
        this.d = i;
    }
}
