package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class e3c extends y97 {
    public final f3c g;

    public e3c(f3c f3cVar) {
        super((byte) 1);
        this.g = f3cVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().f0(qh7Var, (float) ((j / 1000.0d) / qh7Var.P0()));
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
        xwa.F(i2);
        this.g.f();
        cn.g3(new tsb(this, (byte) 12));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != xwa.J0) {
            MediaController x = MediaController.x();
            if (z) {
                i2 = 2;
            }
            x.j0(i2);
        }
        this.g.b.B0(xwa.J0 ? 1 : 0);
        cn.g3(new tsb(this, (byte) 12));
    }

    @Override
    public final void S() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.U3()) {
            MediaController.x().S(false);
        }
    }

    @Override
    public final void V() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null && qh7Var.U3()) {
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
        f3c f3cVar = this.g;
        if (equals) {
            xwa.F((xwa.O0 + 1) % 3);
            f3cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController x = MediaController.x();
            if (xwa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            x.j0(i);
            f3cVar.b.B0(xwa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override
    public final void n() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            f3c f3cVar = this.g;
            if (f3cVar.d != 0) {
                q(jz6.q(new StringBuilder(), f3cVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.x().Q(qh7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        f3c f3cVar = this.g;
        ma7 ma7Var = f3cVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) f3cVar.j.f(parseLong);
                    if (arrayList == null) {
                        f3cVar.e(new gob(this, str, bundle, (byte) 9), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) f3cVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        f3cVar.d = parseLong;
                        cq7.w1(f3cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.x().m0(arrayList, (qh7) arrayList.get(parseInt), 0L, false, null, 0L);
                        ma7Var.w0(arrayList2);
                        if (im3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) f3cVar.h.f(parseLong);
                            if (user != null) {
                                str3 = h03.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((z97) ma7Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) f3cVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((z97) ma7Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        f3c f3cVar = this.g;
        ArrayList arrayList = f3cVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (im3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) f3cVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) f3cVar.i.f(-longValue);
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
