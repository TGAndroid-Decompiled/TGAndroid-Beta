package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class q56 implements vl3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final TLRPC.User c;
    public final String d;
    public final int e;

    public q56(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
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
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        TLRPC.User user = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                long j = ((ll7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = xi7.s1(i3).q1(user);
                qfa.B(i3).o0(xi7.s1(i3).j1(j), tL_inputMediaGame, 0L, 0L);
                Bundle k = lu2.k("scrollToTopOnResume", true);
                if (gi3.B(j)) {
                    k.putInt("enc_id", (int) (j & 4294967295L));
                } else if (gi3.D(j)) {
                    k.putLong("user_id", j);
                } else {
                    k.putLong("chat_id", -j);
                }
                if (xi7.s1(i3).C(k, bm3Var, null, null)) {
                    dv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new kw1(k), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.C1;
                long j2 = ((ll7) arrayList.get(0)).a;
                Bundle k2 = lu2.k("scrollToTopOnResume", true);
                if (gi3.B(j2)) {
                    k2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (gi3.D(j2)) {
                    k2.putLong("user_id", j2);
                } else {
                    k2.putLong("chat_id", -j2);
                }
                k2.putString("attach_bot", bkc.p(user));
                if (str != null) {
                    k2.putString("attach_bot_start_command", str);
                }
                if (xi7.s1(i3).C(k2, bm3Var, null, null)) {
                    dv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.N()).U(new kw1(k2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean u(bm3 bm3Var) {
        byte b = this.a;
        return false;
    }

    public q56(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.c = user;
        this.d = str;
        this.e = i;
    }
}
