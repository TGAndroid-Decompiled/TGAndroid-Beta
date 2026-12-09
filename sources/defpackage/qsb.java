package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class qsb extends v27 {
    public final rsb g;

    public qsb(rsb rsbVar) {
        super((byte) 1);
        this.g = rsbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().k0(pa7Var, (float) ((j / 1000.0d) / pa7Var.M0()));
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
        bna.D(i2);
        this.g.f();
        bm.f3(new psb(this, (byte) 0));
    }

    @Override
    public final void P(int i) {
        int i2 = 2;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != bna.I0) {
            MediaController z2 = MediaController.z();
            if (!z) {
                i2 = 0;
            }
            z2.n0(i2);
        }
        this.g.b.w0(bna.I0 ? 1 : 0);
        bm.f3(new psb(this, (byte) 0));
    }

    @Override
    public final void S() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && pa7Var.J3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null && pa7Var.J3()) {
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
        rsb rsbVar = this.g;
        if (equals) {
            bna.D((bna.N0 + 1) % 3);
            rsbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (bna.I0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            rsbVar.b.w0(bna.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null) {
            rsb rsbVar = this.g;
            if (rsbVar.d != 0) {
                q(j07.p(new StringBuilder(), rsbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(pa7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        rsb rsbVar = this.g;
        j37 j37Var = rsbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) rsbVar.j.f(parseLong);
                    if (arrayList == null) {
                        rsbVar.e(new n0b(this, str, bundle, (byte) 27), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) rsbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        rsbVar.d = parseLong;
                        xi7.s1(rsbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (pa7) arrayList.get(parseInt), 0L, false, null, 0L);
                        j37Var.u0(arrayList2);
                        if (gi3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) rsbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = sx2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((w27) j37Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) rsbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((w27) j37Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        rsb rsbVar = this.g;
        ArrayList arrayList = rsbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (gi3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) rsbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) rsbVar.i.f(-longValue);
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
