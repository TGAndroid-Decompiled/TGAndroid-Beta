package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class k4c extends na7 {
    public final l4c g;

    public k4c(l4c l4cVar) {
        super((byte) 1);
        this.g = l4cVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().f0(fi7Var, (float) ((j / 1000.0d) / fi7Var.P0()));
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
        yxa.F(i2);
        this.g.f();
        cn.g3(new vub(this, (byte) 10));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != yxa.J0) {
            MediaController x = MediaController.x();
            if (z) {
                i2 = 2;
            }
            x.j0(i2);
        }
        this.g.b.A0(yxa.J0 ? 1 : 0);
        cn.g3(new vub(this, (byte) 10));
    }

    @Override
    public final void S() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.U3()) {
            MediaController.x().S(false);
        }
    }

    @Override
    public final void V() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null && fi7Var.U3()) {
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
        l4c l4cVar = this.g;
        if (equals) {
            yxa.F((yxa.O0 + 1) % 3);
            l4cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController x = MediaController.x();
            if (yxa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            x.j0(i);
            l4cVar.b.A0(yxa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override
    public final void n() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            l4c l4cVar = this.g;
            if (l4cVar.d != 0) {
                q(yz6.p(new StringBuilder(), l4cVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.x().Q(fi7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        l4c l4cVar = this.g;
        bb7 bb7Var = l4cVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) l4cVar.j.f(parseLong);
                    if (arrayList == null) {
                        l4cVar.e(new fpb(this, str, bundle, (byte) 10), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) l4cVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        l4cVar.d = parseLong;
                        pq7.v1(l4cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.x().m0(arrayList, (fi7) arrayList.get(parseInt), 0L, false, null, 0L);
                        bb7Var.w0(arrayList2);
                        if (km3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) l4cVar.h.f(parseLong);
                            if (user != null) {
                                str3 = j03.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((oa7) bb7Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((oa7) bb7Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        l4c l4cVar = this.g;
        ArrayList arrayList = l4cVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (km3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) l4cVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) l4cVar.i.f(-longValue);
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
