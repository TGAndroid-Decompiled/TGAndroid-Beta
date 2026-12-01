package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class fpb extends h07 {
    public final gpb g;

    public fpb(gpb gpbVar) {
        super((byte) 1);
        this.g = gpbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().k0(a87Var, (float) ((j / 1000.0d) / a87Var.L0()));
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
        vja.D(i2);
        this.g.f();
        gl.d3(new ubb(this, (byte) 18));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != vja.J0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.w0(vja.J0 ? 1 : 0);
        gl.d3(new ubb(this, (byte) 18));
    }

    @Override
    public final void S() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null && a87Var.I3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null && a87Var.I3()) {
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
        gpb gpbVar = this.g;
        if (equals) {
            vja.D((vja.O0 + 1) % 3);
            gpbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (vja.J0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            gpbVar.b.w0(vja.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null) {
            gpb gpbVar = this.g;
            if (gpbVar.d != 0) {
                q(sw6.q(new StringBuilder(), gpbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(a87Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        gpb gpbVar = this.g;
        v07 v07Var = gpbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) gpbVar.j.f(parseLong);
                    if (arrayList == null) {
                        gpbVar.e(new pxa(this, str, bundle, (byte) 24), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) gpbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        gpbVar.d = parseLong;
                        fg7.s1(gpbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (a87) arrayList.get(parseInt), 0L, false, null, 0L);
                        v07Var.u0(arrayList2);
                        if (bh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) gpbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = pw2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((i07) v07Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) gpbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((i07) v07Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        gpb gpbVar = this.g;
        ArrayList arrayList = gpbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (bh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) gpbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) gpbVar.i.f(-longValue);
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
