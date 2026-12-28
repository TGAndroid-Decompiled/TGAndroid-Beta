package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class t66 implements tm3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final qzc c;
    public final String d;
    public final int e;

    public t66(LaunchActivity launchActivity, qzc qzcVar, String str, int i) {
        this.b = launchActivity;
        this.c = qzcVar;
        this.d = str;
        this.e = i;
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        qzc qzcVar = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((wl7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                ?? tLObject = new TLObject();
                tL_inputMediaGame.id = tLObject;
                tLObject.short_name = str;
                tLObject.bot_id = gj7.w1(i3).u1(qzcVar);
                vfa.B(i3).o0(gj7.w1(i3).n1(j), tL_inputMediaGame, 0L, 0L);
                Bundle m = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (fj3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (gj7.w1(i3).C(m, zm3Var, null, null)) {
                    yv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yv1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((wl7) arrayList.get(0)).a;
                Bundle m2 = du2.m("scrollToTopOnResume", true);
                if (fj3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (fj3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", n6f.p(qzcVar));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (gj7.w1(i3).C(m2, zm3Var, null, null)) {
                    yv7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yv1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean w(zm3 zm3Var) {
        byte b = this.a;
        return false;
    }

    public t66(LaunchActivity launchActivity, String str, int i, qzc qzcVar) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = qzcVar;
    }
}
