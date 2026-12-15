package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class gub extends h37 {
    public final hub g;

    public gub(hub hubVar) {
        super((byte) 1);
        this.g = hubVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            MediaController.y().f0(ab7Var, (float) ((j / 1000.0d) / ab7Var.M0()));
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
        goa.D(i2);
        this.g.f();
        bm.f3(new cub(this, (byte) 1));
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
        if (z != goa.J0) {
            MediaController y = MediaController.y();
            if (z) {
                i2 = 2;
            }
            y.j0(i2);
        }
        this.g.b.r0(goa.J0 ? 1 : 0);
        bm.f3(new cub(this, (byte) 1));
    }

    @Override
    public final void S() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null && ab7Var.K3()) {
            MediaController.y().S(false);
        }
    }

    @Override
    public final void V() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null && ab7Var.K3()) {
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
        hub hubVar = this.g;
        if (equals) {
            goa.D((goa.O0 + 1) % 3);
            hubVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController y = MediaController.y();
            if (goa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            y.j0(i);
            hubVar.b.r0(goa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.y().P(MediaController.y().v0, true);
    }

    @Override
    public final void n() {
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var == null) {
            hub hubVar = this.g;
            if (hubVar.d != 0) {
                q(d37.p(new StringBuilder(), hubVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.y().Q(ab7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        hub hubVar = this.g;
        v37 v37Var = hubVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) hubVar.j.f(parseLong);
                    if (arrayList == null) {
                        hubVar.e(new fub(this, str, bundle, (byte) 0), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) hubVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        hubVar.d = parseLong;
                        lj7.s1(hubVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.y().m0(arrayList, (ab7) arrayList.get(parseInt), 0L, false, null, 0L);
                        v37Var.p0(arrayList2);
                        if (si3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) hubVar.h.f(parseLong);
                            if (user != null) {
                                str3 = by2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((i37) v37Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) hubVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((i37) v37Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        hub hubVar = this.g;
        ArrayList arrayList = hubVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (si3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) hubVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) hubVar.i.f(-longValue);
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
