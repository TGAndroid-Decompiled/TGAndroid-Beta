package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class j2c extends b97 {
    public final k2c g;

    public j2c(k2c k2cVar) {
        super((byte) 1);
        this.g = k2cVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            MediaController.x().f0(ug7Var, (float) ((j / 1000.0d) / ug7Var.M0()));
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
        hwa.D(i2);
        this.g.f();
        cm.f3(new stb(this, (byte) 7));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != hwa.J0) {
            MediaController x = MediaController.x();
            if (z) {
                i2 = 2;
            }
            x.j0(i2);
        }
        this.g.b.z0(hwa.J0 ? 1 : 0);
        cm.f3(new stb(this, (byte) 7));
    }

    @Override
    public final void S() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ug7Var.N3()) {
            MediaController.x().S(false);
        }
    }

    @Override
    public final void V() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null && ug7Var.N3()) {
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
        k2c k2cVar = this.g;
        if (equals) {
            hwa.D((hwa.O0 + 1) % 3);
            k2cVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController x = MediaController.x();
            if (hwa.J0) {
                i = 0;
            } else {
                i = 2;
            }
            x.j0(i);
            k2cVar.b.z0(hwa.J0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.x().P(MediaController.x().y0, true);
    }

    @Override
    public final void n() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null) {
            k2c k2cVar = this.g;
            if (k2cVar.d != 0) {
                q(ny6.p(new StringBuilder(), k2cVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.x().Q(ug7Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        k2c k2cVar = this.g;
        p97 p97Var = k2cVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) k2cVar.j.f(parseLong);
                    if (arrayList == null) {
                        k2cVar.e(new hsb(this, str, bundle, (byte) 3), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) k2cVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        k2cVar.d = parseLong;
                        ep7.s1(k2cVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.x().m0(arrayList, (ug7) arrayList.get(parseInt), 0L, false, null, 0L);
                        p97Var.v0(arrayList2);
                        if (gl3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) k2cVar.h.f(parseLong);
                            if (user != null) {
                                str3 = gz2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((c97) p97Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) k2cVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((c97) p97Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        k2c k2cVar = this.g;
        ArrayList arrayList = k2cVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (gl3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) k2cVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) k2cVar.i.f(-longValue);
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
