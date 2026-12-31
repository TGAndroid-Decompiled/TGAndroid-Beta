package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class n36 implements dl3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final s8d c;
    public final String d;
    public final int e;

    public n36(LaunchActivity launchActivity, s8d s8dVar, String str, int i) {
        this.b = launchActivity;
        this.c = s8dVar;
        this.d = str;
        this.e = i;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        s8d s8dVar = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((vi7) arrayList.get(0)).a;
                ?? v2cVar = new v2c();
                ?? tLObject = new TLObject();
                v2cVar.id = tLObject;
                tLObject.short_name = str;
                tLObject.bot_id = gg7.w1(i3).u1(s8dVar);
                hba.B(i3).o0(gg7.w1(i3).n1(j), v2cVar, 0L, 0L);
                Bundle m = os2.m("scrollToTopOnResume", true);
                if (nth.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (nth.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (gg7.w1(i3).C(m, jl3Var, null, null)) {
                    ws7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wu1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((vi7) arrayList.get(0)).a;
                Bundle m2 = os2.m("scrollToTopOnResume", true);
                if (nth.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (nth.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", iif.p(s8dVar));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (gg7.w1(i3).C(m2, jl3Var, null, null)) {
                    ws7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new wu1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        byte b = this.a;
        return false;
    }

    public n36(LaunchActivity launchActivity, String str, int i, s8d s8dVar) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = s8dVar;
    }
}
