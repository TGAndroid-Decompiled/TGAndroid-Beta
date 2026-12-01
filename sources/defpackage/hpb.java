package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class hpb extends g07 {
    public final ipb g;

    public hpb(ipb ipbVar) {
        super((byte) 1);
        this.g = ipbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().k0(z77Var, (float) ((j / 1000.0d) / z77Var.L0()));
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
        wja.D(i2);
        this.g.f();
        gl.d3(new pbb(this, (byte) 20));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != wja.J0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.w0(wja.J0 ? 1 : 0);
        gl.d3(new pbb(this, (byte) 20));
    }

    @Override
    public final void S() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && z77Var.I3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null && z77Var.I3()) {
            MediaController.z().Y();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.z().W((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        ipb ipbVar = this.g;
        if (equals) {
            wja.D((wja.O0 + 1) % 3);
            ipbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (wja.J0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            ipbVar.b.w0(wja.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            ipb ipbVar = this.g;
            if (ipbVar.d != 0) {
                q(rw6.q(new StringBuilder(), ipbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(z77Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        ipb ipbVar = this.g;
        u07 u07Var = ipbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) ipbVar.j.f(parseLong);
                    if (arrayList == null) {
                        ipbVar.e(new qxa(this, str, bundle, (byte) 25), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) ipbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        ipbVar.d = parseLong;
                        fg7.s1(ipbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (z77) arrayList.get(parseInt), 0L, false, null, 0L);
                        u07Var.u0(arrayList2);
                        if (bh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) ipbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = pw2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((h07) u07Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) ipbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((h07) u07Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        ipb ipbVar = this.g;
        ArrayList arrayList = ipbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (bh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) ipbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) ipbVar.i.f(-longValue);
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
