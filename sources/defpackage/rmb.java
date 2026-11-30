package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class rmb extends hy6 {
    public final smb g;

    public rmb(smb smbVar) {
        super((byte) 1);
        this.g = smbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            MediaController.z().l0(y57Var, (float) ((j / 1000.0d) / y57Var.L0()));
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
        kha.D(i2);
        this.g.f();
        gl.d3(new ibb(this, (byte) 15));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != kha.J0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.o0(i2);
        }
        this.g.b.v0(kha.J0 ? 1 : 0);
        gl.d3(new ibb(this, (byte) 15));
    }

    @Override
    public final void S() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && y57Var.I3()) {
            MediaController.z().Y(false);
        }
    }

    @Override
    public final void V() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null && y57Var.I3()) {
            MediaController.z().Z();
        }
    }

    @Override
    public final void Y(long j) {
        MediaController.z().X((int) j);
    }

    @Override
    public final void f(String str) {
        int i;
        boolean equals = "org.telegram.android.musicplayer.repeat".equals(str);
        smb smbVar = this.g;
        if (equals) {
            kha.D((kha.O0 + 1) % 3);
            smbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (kha.J0) {
                i = 0;
            } else {
                i = 2;
            }
            z.o0(i);
            smbVar.b.v0(kha.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().V(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null) {
            smb smbVar = this.g;
            if (smbVar.d != 0) {
                q(uv6.p(new StringBuilder(), smbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().W(y57Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        smb smbVar = this.g;
        vy6 vy6Var = smbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) smbVar.j.f(parseLong);
                    if (arrayList == null) {
                        smbVar.e(new dva(this, str, bundle, (byte) 25), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) smbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        smbVar.d = parseLong;
                        ce7.s1(smbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().r0(arrayList, (y57) arrayList.get(parseInt), 0L, false, null, 0L);
                        vy6Var.t0(arrayList2);
                        if (fg3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) smbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = uv2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((iy6) vy6Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) smbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((iy6) vy6Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        smb smbVar = this.g;
        ArrayList arrayList = smbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (fg3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) smbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) smbVar.i.f(-longValue);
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
