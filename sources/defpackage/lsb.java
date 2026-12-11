package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class lsb extends j27 {
    public final msb g;

    public lsb(msb msbVar) {
        super((byte) 1);
        this.g = msbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            MediaController.y().g0(ca7Var, (float) ((j / 1000.0d) / ca7Var.M0()));
        }
    }

    @Override
    public final void M(int i) {
        int i2 = 2;
        if (i != 1) {
            if (i != 2 && i != 3) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        uma.D(i2);
        this.g.f();
        am.f3(new lab(this, (byte) 28));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != uma.I0) {
            MediaController y = MediaController.y();
            if (z) {
                i2 = 2;
            }
            y.k0(i2);
        }
        this.g.b.u0(uma.I0 ? 1 : 0);
        am.f3(new lab(this, (byte) 28));
    }

    @Override
    public final void S() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7Var.J3()) {
            MediaController.y().T(false);
        }
    }

    @Override
    public final void V() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null && ca7Var.J3()) {
            MediaController.y().U();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.y().S((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        msb msbVar = this.g;
        if (equals) {
            uma.D((uma.N0 + 1) % 3);
            msbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController y = MediaController.y();
            if (uma.I0) {
                i = 0;
            } else {
                i = 2;
            }
            y.k0(i);
            msbVar.b.u0(uma.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.y().Q(MediaController.y().v0, true);
    }

    @Override
    public final void n() {
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var == null) {
            msb msbVar = this.g;
            if (msbVar.d != 0) {
                q(xz6.p(new StringBuilder(), msbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.y().R(ca7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        msb msbVar = this.g;
        x27 x27Var = msbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) msbVar.j.f(parseLong);
                    if (arrayList == null) {
                        msbVar.e(new j0b(this, str, bundle, (byte) 28), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) msbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        msbVar.d = parseLong;
                        li7.s1(msbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.y().n0(arrayList, (ca7) arrayList.get(parseInt), 0L, false, null, 0L);
                        x27Var.s0(arrayList2);
                        if (fi3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) msbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = px2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((k27) x27Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) msbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((k27) x27Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        msb msbVar = this.g;
        ArrayList arrayList = msbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (fi3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) msbVar.h.f(longValue);
                    if (user == null) {
                        continue;
                    } else {
                        String str5 = user.first_name;
                        if (str5 != null) {
                            str3 = str5.toLowerCase();
                        } else {
                            str3 = null;
                        }
                        String str6 = user.last_name;
                        if (str6 != null) {
                            str4 = str6.toLowerCase();
                        } else {
                            str4 = null;
                        }
                        if ((str3 != null && str3.contains(lowerCase)) || (str4 != null && str4.contains(lowerCase))) {
                            q(longValue + "_0", null);
                            return;
                        }
                    }
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) msbVar.i.f(-longValue);
                    if (chat != null && (str2 = chat.title) != null && str2.toLowerCase().contains(lowerCase)) {
                        q(longValue + "_0", null);
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void x(String str, Bundle bundle) {
        q(str, bundle);
    }
}
