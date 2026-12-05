package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class nrb extends l17 {
    public final orb g;

    public nrb(orb orbVar) {
        super((byte) 1);
        this.g = orbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            MediaController.z().k0(e97Var, (float) ((j / 1000.0d) / e97Var.M0()));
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
        tla.D(i2);
        this.g.f();
        pl.e3(new icb(this, (byte) 24));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != tla.I0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.x0(tla.I0 ? 1 : 0);
        pl.e3(new icb(this, (byte) 24));
    }

    @Override
    public final void S() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null && e97Var.J3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null && e97Var.J3()) {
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
        orb orbVar = this.g;
        if (equals) {
            tla.D((tla.N0 + 1) % 3);
            orbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (tla.I0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            orbVar.b.x0(tla.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        e97 e97Var = MediaController.z().v0;
        if (e97Var == null) {
            orb orbVar = this.g;
            if (orbVar.d != 0) {
                q(wx6.q(new StringBuilder(), orbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(e97Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        orb orbVar = this.g;
        z17 z17Var = orbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) orbVar.j.f(parseLong);
                    if (arrayList == null) {
                        orbVar.e(new mza(this, str, bundle, (byte) 27), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) orbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        orbVar.d = parseLong;
                        kh7.s1(orbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (e97) arrayList.get(parseInt), 0L, false, null, 0L);
                        z17Var.v0(arrayList2);
                        if (uh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) orbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = ix2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((m17) z17Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) orbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((m17) z17Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        orb orbVar = this.g;
        ArrayList arrayList = orbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (uh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) orbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) orbVar.i.f(-longValue);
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
