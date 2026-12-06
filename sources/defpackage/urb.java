package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class urb extends r17 {
    public final vrb g;

    public urb(vrb vrbVar) {
        super((byte) 1);
        this.g = vrbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            MediaController.z().k0(k97Var, (float) ((j / 1000.0d) / k97Var.M0()));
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
        fma.D(i2);
        this.g.f();
        ul.e3(new rcb(this, (byte) 24));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != fma.I0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.v0(fma.I0 ? 1 : 0);
        ul.e3(new rcb(this, (byte) 24));
    }

    @Override
    public final void S() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && k97Var.J3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null && k97Var.J3()) {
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
        vrb vrbVar = this.g;
        if (equals) {
            fma.D((fma.N0 + 1) % 3);
            vrbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (fma.I0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            vrbVar.b.v0(fma.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null) {
            vrb vrbVar = this.g;
            if (vrbVar.d != 0) {
                q(ez6.p(new StringBuilder(), vrbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(k97Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        vrb vrbVar = this.g;
        f27 f27Var = vrbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) vrbVar.j.f(parseLong);
                    if (arrayList == null) {
                        vrbVar.e(new vza(this, str, bundle, (byte) 27), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) vrbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        vrbVar.d = parseLong;
                        qh7.s1(vrbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (k97) arrayList.get(parseInt), 0L, false, null, 0L);
                        f27Var.t0(arrayList2);
                        if (ai3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) vrbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = nx2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((s17) f27Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) vrbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((s17) f27Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        vrb vrbVar = this.g;
        ArrayList arrayList = vrbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (ai3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) vrbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) vrbVar.i.f(-longValue);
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
