package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class iub extends i37 {
    public final jub g;

    public iub(jub jubVar) {
        super((byte) 1);
        this.g = jubVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            MediaController.y().f0(bb7Var, (float) ((j / 1000.0d) / bb7Var.M0()));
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
        hoa.D(i2);
        this.g.f();
        bm.f3(new fub(this, (byte) 1));
    }

    @Override
    public final void P(int i) {
        boolean z;
        int i2 = 0;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        if (z != hoa.J0) {
            MediaController y = MediaController.y();
            if (z) {
                i2 = 2;
            }
            y.j0(i2);
        }
        this.g.b.r0(hoa.J0 ? 1 : 0);
        bm.f3(new fub(this, (byte) 1));
    }

    @Override
    public final void S() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null && bb7Var.K3()) {
            MediaController.y().S(false);
        }
    }

    @Override
    public final void V() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null && bb7Var.K3()) {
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
        jub jubVar = this.g;
        if (equals) {
            hoa.D((hoa.O0 + 1) % 3);
            jubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController y = MediaController.y();
            if (hoa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            y.j0(i);
            jubVar.b.r0(hoa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override
    public final void n() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null) {
            jub jubVar = this.g;
            if (jubVar.d != 0) {
                q(e37.p(new StringBuilder(), jubVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.y().Q(bb7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        jub jubVar = this.g;
        w37 w37Var = jubVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) jubVar.j.f(parseLong);
                    if (arrayList == null) {
                        jubVar.e(new hub(this, str, bundle, (byte) 0), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) jubVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        jubVar.d = parseLong;
                        mj7.s1(jubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.y().m0(arrayList, (bb7) arrayList.get(parseInt), 0L, false, null, 0L);
                        w37Var.p0(arrayList2);
                        if (si3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) jubVar.h.f(parseLong);
                            if (user != null) {
                                str3 = by2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((j37) w37Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) jubVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((j37) w37Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        jub jubVar = this.g;
        ArrayList arrayList = jubVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (si3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) jubVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) jubVar.i.f(-longValue);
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
