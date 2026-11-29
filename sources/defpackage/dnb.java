package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class dnb extends az6 {
    public final enb g;

    public dnb(enb enbVar) {
        super((byte) 1);
        this.g = enbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().k0(s67Var, (float) ((j / 1000.0d) / s67Var.L0()));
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
        rha.D(i2);
        this.g.f();
        hm.c3(new bab(this, (byte) 17));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != rha.J0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.s0(rha.J0 ? 1 : 0);
        hm.c3(new bab(this, (byte) 17));
    }

    @Override
    public final void S() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67Var.I3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null && s67Var.I3()) {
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
        enb enbVar = this.g;
        if (equals) {
            rha.D((rha.O0 + 1) % 3);
            enbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (rha.J0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            enbVar.b.s0(rha.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null) {
            enb enbVar = this.g;
            if (enbVar.d != 0) {
                q(ow6.p(new StringBuilder(), enbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(s67Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        enb enbVar = this.g;
        oz6 oz6Var = enbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) enbVar.j.f(parseLong);
                    if (arrayList == null) {
                        enbVar.e(new kza(this, str, bundle, (byte) 19), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) enbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        enbVar.d = parseLong;
                        ye7.t1(enbVar.c).X3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (s67) arrayList.get(parseInt), 0L, false, null, 0L);
                        oz6Var.q0(arrayList2);
                        if (fh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) enbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = rw2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((bz6) oz6Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) enbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((bz6) oz6Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        enb enbVar = this.g;
        ArrayList arrayList = enbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (fh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) enbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) enbVar.i.f(-longValue);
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
