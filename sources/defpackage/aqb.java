package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
public final class aqb extends b17 {
    public final bqb g;

    public aqb(bqb bqbVar) {
        super((byte) 1);
        this.g = bqbVar;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        t(str);
    }

    @Override
    public final void G(long j) {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            MediaController.z().k0(u87Var, (float) ((j / 1000.0d) / u87Var.M0()));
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
        mka.D(i2);
        this.g.f();
        pl.e3(new jcb(this, (byte) 19));
    }

    @Override
    public final void P(int i) {
        int i2 = 0;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z != mka.I0) {
            MediaController z2 = MediaController.z();
            if (z) {
                i2 = 2;
            }
            z2.n0(i2);
        }
        this.g.b.x0(mka.I0 ? 1 : 0);
        pl.e3(new jcb(this, (byte) 19));
    }

    @Override
    public final void S() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && u87Var.J3()) {
            MediaController.z().X(false);
        }
    }

    @Override
    public final void V() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null && u87Var.J3()) {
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
        bqb bqbVar = this.g;
        if (equals) {
            mka.D((mka.N0 + 1) % 3);
            bqbVar.f();
        } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
            MediaController z = MediaController.z();
            if (mka.I0) {
                i = 0;
            } else {
                i = 2;
            }
            z.n0(i);
            bqbVar.b.x0(mka.I0 ? 1 : 0);
        }
    }

    @Override
    public final void k() {
        MediaController.z().U(MediaController.z().v0, true);
    }

    @Override
    public final void n() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null) {
            bqb bqbVar = this.g;
            if (bqbVar.d != 0) {
                q(x07.p(new StringBuilder(), bqbVar.d, "_0"), null);
                return;
            }
            return;
        }
        MediaController.z().V(u87Var);
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        bqb bqbVar = this.g;
        p17 p17Var = bqbVar.b;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("_");
            if (split.length == 2) {
                try {
                    long parseLong = Long.parseLong(split[0]);
                    int parseInt = Integer.parseInt(split[1]);
                    ArrayList arrayList = (ArrayList) bqbVar.j.f(parseLong);
                    if (arrayList == null) {
                        bqbVar.e(new jya(this, str, bundle, (byte) 25), parseLong);
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) bqbVar.k.f(parseLong);
                    if (parseInt >= 0 && parseInt < arrayList.size()) {
                        bqbVar.d = parseLong;
                        ah7.s1(bqbVar.c).Z3.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                        MediaController.z().q0(arrayList, (u87) arrayList.get(parseInt), 0L, false, null, 0L);
                        p17Var.v0(arrayList2);
                        if (vh3.D(parseLong)) {
                            TLRPC.User user = (TLRPC.User) bqbVar.h.f(parseLong);
                            if (user != null) {
                                str3 = jx2.m(0, user.first_name, user.last_name);
                            } else {
                                str3 = "DELETED USER";
                            }
                            ((c17) p17Var.b).a.setQueueTitle(str3);
                            return;
                        }
                        TLRPC.Chat chat = (TLRPC.Chat) bqbVar.i.f(-parseLong);
                        if (chat != null) {
                            str2 = chat.title;
                        } else {
                            str2 = "DELETED CHAT";
                        }
                        ((c17) p17Var.b).a.setQueueTitle(str2);
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        bqb bqbVar = this.g;
        ArrayList arrayList = bqbVar.g;
        if (str != null && str.length() != 0) {
            String lowerCase = str.toLowerCase();
            for (int i = 0; i < arrayList.size(); i++) {
                long longValue = ((Long) arrayList.get(i)).longValue();
                if (vh3.D(longValue)) {
                    TLRPC.User user = (TLRPC.User) bqbVar.h.f(longValue);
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
                    TLRPC.Chat chat = (TLRPC.Chat) bqbVar.i.f(-longValue);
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
