package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class i56 implements ul3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public i56(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = user;
    }

    @Override
    public final boolean F() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(am3 am3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z7c z7cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.D1;
                long j = ((yk7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = li7.s1(i3).q1(user);
                ifa.B(i3).o0(li7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle k = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j)) {
                    k.putInt("enc_id", (int) (j & 4294967295L));
                } else if (fi3.D(j)) {
                    k.putLong("user_id", j);
                } else {
                    k.putLong("chat_id", -j);
                }
                if (li7.s1(i3).C(k, am3Var, null, null)) {
                    ru7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new hw1(k), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.D1;
                long j2 = ((yk7) arrayList.get(0)).a;
                Bundle k2 = ku2.k("scrollToTopOnResume", true);
                if (fi3.B(j2)) {
                    k2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (fi3.D(j2)) {
                    k2.putLong("user_id", j2);
                } else {
                    k2.putLong("chat_id", -j2);
                }
                k2.putString("attach_bot", rjc.p(user));
                if (str != null) {
                    k2.putString("attach_bot_start_command", str);
                }
                if (li7.s1(i3).C(k2, am3Var, null, null)) {
                    ru7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).T(new hw1(k2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean u(am3 am3Var) {
        byte b = this.a;
        return false;
    }

    public i56(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
