package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class jr7 extends p47 {
    public final byte g;
    public final Object h;

    public jr7(Object obj, byte b) {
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
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    MediaController.x().f0(dc7Var, ((float) (j / 1000)) / ((float) dc7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null) {
                    MediaController.x().f0(dc7Var2, (float) ((j / 1000.0d) / dc7Var2.P0()));
                    return;
                }
                return;
            default:
                emi.v.b("onSeekTo %d", Long.valueOf(j));
                sj9 sj9Var = ((emi) obj).n;
                if (sj9Var != null) {
                    sj9Var.q(new e47(j));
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
                apa.F(i3);
                MusicPlayerService.g();
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    musicPlayerService.a(dc7Var, false);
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
                apa.F(i2);
                ((zhe) obj).f();
                nm.h3(new vib(this, (byte) 15));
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
                    if (apa.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!apa.J0) {
                    MediaController.x().j0(2);
                }
                d57 d57Var = MusicPlayerService.w;
                if (d57Var != null) {
                    d57Var.p0(apa.J0 ? 1 : 0);
                }
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    musicPlayerService.a(dc7Var, false);
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != apa.J0) {
                    MediaController x = MediaController.x();
                    if (!z) {
                        i2 = 0;
                    }
                    x.j0(i2);
                }
                ((zhe) obj).b.p0(apa.J0 ? 1 : 0);
                nm.h3(new vib(this, (byte) 15));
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
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.W3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null && dc7Var2.W3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                emi.v.b("onSkipToNext", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    ryh.e("Must be called from the main thread.");
                    if (!sj9Var.w()) {
                        sj9.t();
                        return;
                    } else {
                        sj9.x(new dcg(sj9Var, (byte) 2));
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
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.W3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            case 1:
                dc7 dc7Var2 = MediaController.x().y0;
                if (dc7Var2 != null && dc7Var2.W3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                emi.v.b("onSkipToPrevious", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    ryh.e("Must be called from the main thread.");
                    if (!sj9Var.w()) {
                        sj9.t();
                        return;
                    } else {
                        sj9.x(new dcg(sj9Var, (byte) 1));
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
                    apa.F((apa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    j40 j40Var = j40.R2;
                    if (j40Var != null) {
                        j40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (apa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    d57 d57Var = MusicPlayerService.w;
                    if (d57Var != null) {
                        d57Var.p0(apa.J0 ? 1 : 0);
                    }
                    j40 j40Var2 = j40.R2;
                    if (j40Var2 != null) {
                        j40Var2.T0();
                    }
                }
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(dc7Var, false);
                    return;
                }
                return;
            case 1:
                zhe zheVar = (zhe) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    apa.F((apa.O0 + 1) % 3);
                    zheVar.f();
                    return;
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    MediaController x = MediaController.x();
                    if (apa.J0) {
                        i = 0;
                    }
                    x.j0(i);
                    zheVar.b.p0(apa.J0 ? 1 : 0);
                    return;
                } else {
                    return;
                }
            default:
                emi emiVar = (emi) obj;
                emi.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -emiVar.e.c;
                            sj9 sj9Var = emiVar.n;
                            if (sj9Var != null) {
                                long min = Math.min(sj9Var.g(), Math.max(0L, sj9Var.a() + j));
                                sj9 sj9Var2 = emiVar.n;
                                if (sj9Var2 != null) {
                                    sj9Var2.q(new e47(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            bka bkaVar = emiVar.d;
                            if (bkaVar != null) {
                                bkaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            bka bkaVar2 = emiVar.d;
                            if (bkaVar2 != null) {
                                bkaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = emiVar.e.c;
                            sj9 sj9Var3 = emiVar.n;
                            if (sj9Var3 != null) {
                                long min2 = Math.min(sj9Var3.g(), Math.max(0L, sj9Var3.a() + j2));
                                sj9 sj9Var4 = emiVar.n;
                                if (sj9Var4 != null) {
                                    sj9Var4.q(new e47(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(emiVar.g);
                emiVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        sj9 sj9Var;
        switch (this.g) {
            case 2:
                emi.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (sj9Var = ((emi) this.h).n) != null) {
                        sj9Var.r();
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
                emi.v.b("onPause", new Object[0]);
                sj9 sj9Var = ((emi) this.h).n;
                if (sj9Var != null) {
                    sj9Var.r();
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
                zhe zheVar = (zhe) obj;
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var == null) {
                    if (zheVar.d != 0) {
                        q(zt6.r(new StringBuilder(), zheVar.d, "_0"), null);
                        return;
                    }
                    return;
                }
                MediaController.x().Q(dc7Var);
                return;
            default:
                emi.v.b("onPlay", new Object[0]);
                sj9 sj9Var = ((emi) obj).n;
                if (sj9Var != null) {
                    sj9Var.r();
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
                zhe zheVar = (zhe) this.h;
                d57 d57Var = zheVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) zheVar.j.f(parseLong);
                            if (arrayList == null) {
                                zheVar.e(new bfb(this, str, bundle, (byte) 11), parseLong);
                                return;
                            }
                            ArrayList arrayList2 = (ArrayList) zheVar.k.f(parseLong);
                            if (parseInt >= 0 && parseInt < arrayList.size()) {
                                zheVar.d = parseLong;
                                mk7.w1(zheVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                MediaController.x().m0(arrayList, (dc7) arrayList.get(parseInt), 0L, false, null, 0L);
                                d57Var.l0(arrayList2);
                                if (gj3.D(parseLong)) {
                                    k2d k2dVar = (k2d) zheVar.h.f(parseLong);
                                    if (k2dVar != null) {
                                        str3 = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                                    } else {
                                        str3 = "DELETED USER";
                                    }
                                    ((q47) d57Var.b).a.setQueueTitle(str3);
                                    return;
                                }
                                bxb bxbVar = (bxb) zheVar.i.f(-parseLong);
                                if (bxbVar != null) {
                                    str2 = bxbVar.title;
                                } else {
                                    str2 = "DELETED CHAT";
                                }
                                ((q47) d57Var.b).a.setQueueTitle(str2);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
                zhe zheVar = (zhe) this.h;
                ArrayList arrayList = zheVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (gj3.D(longValue)) {
                            k2d k2dVar = (k2d) zheVar.h.f(longValue);
                            if (k2dVar == null) {
                                continue;
                            } else {
                                String str5 = k2dVar.first_name;
                                if (str5 != null) {
                                    str3 = str5.toLowerCase();
                                } else {
                                    str3 = null;
                                }
                                String str6 = k2dVar.last_name;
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
                            bxb bxbVar = (bxb) zheVar.i.f(-longValue);
                            if (bxbVar != null && (str2 = bxbVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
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
