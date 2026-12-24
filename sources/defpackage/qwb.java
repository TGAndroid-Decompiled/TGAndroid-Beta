package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class qwb extends n47 {
    public final rwb g;

    public qwb(rwb rwbVar) {
        super((byte) 1);
        this.g = rwbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().f0(fc7Var, (float) ((j / 1000.0d) / fc7Var.P0()));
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
        hqa.F(i2);
        this.g.f();
        bm.g3(new mcb(this, (byte) 29));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != hqa.K0) {
            MediaController y = MediaController.y();
            if (z) {
                i2 = 2;
            }
            y.j0(i2);
        }
        this.g.b.w0(hqa.K0 ? 1 : 0);
        bm.g3(new mcb(this, (byte) 29));
    }

    @Override
    public final void S() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7Var.S3()) {
            MediaController.y().S(false);
        }
    }

    @Override
    public final void V() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null && fc7Var.S3()) {
            MediaController.y().T();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.y().R((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        rwb rwbVar = this.g;
        if (equals) {
            hqa.F((hqa.P0 + 1) % 3);
            rwbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController y = MediaController.y();
            if (hqa.K0) {
                i = 0;
            } else {
                i = 2;
            }
            y.j0(i);
            rwbVar.b.w0(hqa.K0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override
    public final void n() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            rwb rwbVar = this.g;
            if (rwbVar.d != 0) {
                q(j47.p(new StringBuilder(), rwbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.y().Q(fc7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        rwb rwbVar = this.g;
        b57 b57Var = rwbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) rwbVar.j.f(parseLong);
                    if (arrayList == null) {
                        rwbVar.e(new djb(this, str, bundle, (byte) 8), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) rwbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        rwbVar.d = parseLong;
                        pk7.u1(rwbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.y().m0(arrayList, (fc7) arrayList.get(parseInt), 0L, false, null, 0L);
                        b57Var.t0(arrayList2);
                        if (qi3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) rwbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = yx2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((o47) b57Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((o47) b57Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        rwb rwbVar = this.g;
        ArrayList arrayList = rwbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (qi3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) rwbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) rwbVar.i.f(-longValue);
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
