package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class eq7 extends i37 {
    public final byte g;
    public final Object h;

    public eq7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void A(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                t(str);
                return;
            default:
                super.A(str, bundle);
                return;
        }
    }

    @Override
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    MediaController.x().f0(xa7Var, ((float) (j / 1000)) / ((float) xa7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null) {
                    MediaController.x().f0(xa7Var2, (float) ((j / 1000.0d) / xa7Var2.P0()));
                    return;
                }
                return;
            default:
                kii.v.b("onSeekTo %d", Long.valueOf(j));
                ai9 ai9Var = ((kii) obj).n;
                if (ai9Var != null) {
                    ai9Var.q(new x27(j));
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(int i) {
        byte b = this.g;
        Object obj = this.h;
        int i2 = 0;
        int i3 = 1;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        i3 = 0;
                    }
                } else {
                    i3 = 2;
                }
                fna.F(i3);
                MusicPlayerService.g();
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    return;
                }
                return;
            case 1:
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        i2 = 1;
                    }
                } else {
                    i2 = 2;
                }
                fna.F(i2);
                ((dfe) obj).f();
                nm.h3(new ghb(this, (byte) 13));
                return;
            default:
                super.M(i);
                return;
        }
    }

    @Override
    public final void P(int i) {
        byte b = this.g;
        Object obj = this.h;
        boolean z = true;
        int i2 = 2;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if (i != 1 && i != 2) {
                    if (fna.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!fna.J0) {
                    MediaController.x().j0(2);
                }
                w37 w37Var = MusicPlayerService.w;
                if (w37Var != null) {
                    w37Var.o0(fna.J0 ? 1 : 0);
                }
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != fna.J0) {
                    MediaController x = MediaController.x();
                    if (!z) {
                        i2 = 0;
                    }
                    x.j0(i2);
                }
                ((dfe) obj).b.o0(fna.J0 ? 1 : 0);
                nm.h3(new ghb(this, (byte) 13));
                return;
            default:
                super.P(i);
                return;
        }
    }

    @Override
    public final void S() {
        switch (this.g) {
            case 0:
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null && xa7Var.V3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null && xa7Var2.V3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                kii.v.b("onSkipToNext", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    dvh.e("Must be called from the main thread.");
                    if (!ai9Var.w()) {
                        ai9.t();
                        return;
                    } else {
                        ai9.x(new j8g(ai9Var, (byte) 2));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void V() {
        switch (this.g) {
            case 0:
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null && xa7Var.V3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            case 1:
                xa7 xa7Var2 = MediaController.x().y0;
                if (xa7Var2 != null && xa7Var2.V3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                kii.v.b("onSkipToPrevious", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    dvh.e("Must be called from the main thread.");
                    if (!ai9Var.w()) {
                        ai9.t();
                        return;
                    } else {
                        ai9.x(new j8g(ai9Var, (byte) 1));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void Y(long j) {
        switch (this.g) {
            case 1:
                MediaController.x().R((int) j);
                return;
            default:
                super.Y(j);
                return;
        }
    }

    @Override
    public final void f(String str) {
        byte b = this.g;
        int i = 2;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    fna.F((fna.O0 + 1) % 3);
                    MusicPlayerService.g();
                    j40 j40Var = j40.R2;
                    if (j40Var != null) {
                        j40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (fna.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    w37 w37Var = MusicPlayerService.w;
                    if (w37Var != null) {
                        w37Var.o0(fna.J0 ? 1 : 0);
                    }
                    j40 j40Var2 = j40.R2;
                    if (j40Var2 != null) {
                        j40Var2.T0();
                    }
                }
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(xa7Var, false);
                    return;
                }
                return;
            case 1:
                dfe dfeVar = (dfe) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    fna.F((fna.O0 + 1) % 3);
                    dfeVar.f();
                    return;
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    MediaController x = MediaController.x();
                    if (fna.J0) {
                        i = 0;
                    }
                    x.j0(i);
                    dfeVar.b.o0(fna.J0 ? 1 : 0);
                    return;
                } else {
                    return;
                }
            default:
                kii kiiVar = (kii) obj;
                kii.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -kiiVar.e.c;
                            ai9 ai9Var = kiiVar.n;
                            if (ai9Var != null) {
                                long min = Math.min(ai9Var.g(), Math.max(0L, ai9Var.a() + j));
                                ai9 ai9Var2 = kiiVar.n;
                                if (ai9Var2 != null) {
                                    ai9Var2.q(new x27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            hia hiaVar = kiiVar.d;
                            if (hiaVar != null) {
                                hiaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            hia hiaVar2 = kiiVar.d;
                            if (hiaVar2 != null) {
                                hiaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = kiiVar.e.c;
                            ai9 ai9Var3 = kiiVar.n;
                            if (ai9Var3 != null) {
                                long min2 = Math.min(ai9Var3.g(), Math.max(0L, ai9Var3.a() + j2));
                                ai9 ai9Var4 = kiiVar.n;
                                if (ai9Var4 != null) {
                                    ai9Var4.q(new x27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(kiiVar.g);
                kiiVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ai9 ai9Var;
        switch (this.g) {
            case 2:
                kii.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ai9Var = ((kii) this.h).n) != null) {
                        ai9Var.r();
                        return true;
                    }
                    return true;
                }
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                return;
            case 1:
                MediaController.x().P(MediaController.x().y0, true);
                return;
            default:
                kii.v.b("onPause", new Object[0]);
                ai9 ai9Var = ((kii) this.h).n;
                if (ai9Var != null) {
                    ai9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                return;
            case 1:
                dfe dfeVar = (dfe) obj;
                xa7 xa7Var = MediaController.x().y0;
                if (xa7Var == null) {
                    if (dfeVar.d != 0) {
                        q(ss6.r(new StringBuilder(), dfeVar.d, "_0"), null);
                        return;
                    }
                    return;
                }
                MediaController.x().Q(xa7Var);
                return;
            default:
                kii.v.b("onPlay", new Object[0]);
                ai9 ai9Var = ((kii) obj).n;
                if (ai9Var != null) {
                    ai9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(String str, Bundle bundle) {
        String str2;
        String str3;
        switch (this.g) {
            case 1:
                dfe dfeVar = (dfe) this.h;
                w37 w37Var = dfeVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) dfeVar.j.f(parseLong);
                            if (arrayList == null) {
                                dfeVar.e(new pdb(this, str, bundle, (byte) 9), parseLong);
                                return;
                            }
                            ArrayList arrayList2 = (ArrayList) dfeVar.k.f(parseLong);
                            if (parseInt >= 0 && parseInt < arrayList.size()) {
                                dfeVar.d = parseLong;
                                gj7.w1(dfeVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                MediaController.x().m0(arrayList, (xa7) arrayList.get(parseInt), 0L, false, null, 0L);
                                w37Var.l0(arrayList2);
                                if (fj3.D(parseLong)) {
                                    qzc qzcVar = (qzc) dfeVar.h.f(parseLong);
                                    if (qzcVar != null) {
                                        str3 = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                                    } else {
                                        str3 = "DELETED USER";
                                    }
                                    ((j37) w37Var.b).a.setQueueTitle(str3);
                                    return;
                                }
                                tub tubVar = (tub) dfeVar.i.f(-parseLong);
                                if (tubVar != null) {
                                    str2 = tubVar.title;
                                } else {
                                    str2 = "DELETED CHAT";
                                }
                                ((j37) w37Var.b).a.setQueueTitle(str2);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                super.q(str, bundle);
                return;
        }
    }

    @Override
    public final void t(String str) {
        String str2;
        String str3;
        String str4;
        switch (this.g) {
            case 1:
                dfe dfeVar = (dfe) this.h;
                ArrayList arrayList = dfeVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (fj3.D(longValue)) {
                            qzc qzcVar = (qzc) dfeVar.h.f(longValue);
                            if (qzcVar == null) {
                                continue;
                            } else {
                                String str5 = qzcVar.first_name;
                                if (str5 != null) {
                                    str3 = str5.toLowerCase();
                                } else {
                                    str3 = null;
                                }
                                String str6 = qzcVar.last_name;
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
                            tub tubVar = (tub) dfeVar.i.f(-longValue);
                            if (tubVar != null && (str2 = tubVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
                                q(longValue + "_0", null);
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void x(String str, Bundle bundle) {
        switch (this.g) {
            case 1:
                q(str, bundle);
                return;
            default:
                super.x(str, bundle);
                return;
        }
    }
}
