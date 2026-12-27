package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class pnd extends fa7 {
    public final qnd g;

    public pnd(qnd qndVar) {
        super((byte) 1);
        this.g = qndVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            MediaController.x().f0(vh7Var, (float) ((j / 1000.0d) / vh7Var.P0()));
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
        pxa.F(i2);
        this.g.f();
        an.h3(new oub(this, (byte) 10));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != pxa.J0) {
            MediaController x = MediaController.x();
            if (z) {
                i2 = 2;
            }
            x.j0(i2);
        }
        this.g.b.y0(pxa.J0 ? 1 : 0);
        an.h3(new oub(this, (byte) 10));
    }

    @Override
    public final void S() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.U3()) {
            MediaController.x().S(false);
        }
    }

    @Override
    public final void V() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null && vh7Var.U3()) {
            MediaController.x().T();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.x().R((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        qnd qndVar = this.g;
        if (equals) {
            pxa.F((pxa.O0 + 1) % 3);
            qndVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController x = MediaController.x();
            if (pxa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            x.j0(i);
            qndVar.b.y0(pxa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override
    public final void n() {
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var == null) {
            qnd qndVar = this.g;
            if (qndVar.d != 0) {
                q(qz6.q(new StringBuilder(), qndVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.x().Q(vh7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        qnd qndVar = this.g;
        ta7 ta7Var = qndVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) qndVar.j.f(parseLong);
                    if (arrayList == null) {
                        qndVar.e(new yob(this, str, bundle, (byte) 10), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) qndVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        qndVar.d = parseLong;
                        kq7.w1(qndVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.x().m0(arrayList, (vh7) arrayList.get(parseInt), 0L, false, null, 0L);
                        ta7Var.v0(arrayList2);
                        if (dm3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) qndVar.h.f(parseLong);
                            if (user != null) {
                                str3 = b03.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((ga7) ta7Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((ga7) ta7Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        qnd qndVar = this.g;
        ArrayList arrayList = qndVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (dm3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) qndVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) qndVar.i.f(-longValue);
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
