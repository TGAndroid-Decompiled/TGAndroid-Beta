package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class en7 extends r07 {
    public final byte g;
    public final Object h;

    public en7(Object obj, byte b) {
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
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null) {
                    MediaController.x().f0(z77Var, ((float) (j / 1000)) / ((float) z77Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            case 1:
                z77 z77Var2 = MediaController.x().y0;
                if (z77Var2 != null) {
                    MediaController.x().f0(z77Var2, (float) ((j / 1000.0d) / z77Var2.P0()));
                    return;
                }
                return;
            default:
                pti.v.b("onSeekTo %d", Long.valueOf(j));
                ie9 ie9Var = ((pti) obj).n;
                if (ie9Var != null) {
                    ie9Var.q(new g07(j));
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
                oia.F(i3);
                MusicPlayerService.g();
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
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
                oia.F(i2);
                ((bre) obj).f();
                pm.h3(new ocb(this, (byte) 12));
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
                    if (oia.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!oia.J0) {
                    MediaController.x().j0(2);
                }
                f17 f17Var = MusicPlayerService.w;
                if (f17Var != null) {
                    f17Var.v0(oia.J0 ? 1 : 0);
                }
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    z = false;
                }
                if (z != oia.J0) {
                    MediaController x = MediaController.x();
                    if (!z) {
                        i2 = 0;
                    }
                    x.j0(i2);
                }
                ((bre) obj).b.v0(oia.J0 ? 1 : 0);
                pm.h3(new ocb(this, (byte) 12));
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
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null && z77Var.W3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            case 1:
                z77 z77Var2 = MediaController.x().y0;
                if (z77Var2 != null && z77Var2.W3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                pti.v.b("onSkipToNext", new Object[0]);
                ie9 ie9Var = ((pti) this.h).n;
                if (ie9Var != null) {
                    z6i.e("Must be called from the main thread.");
                    if (!ie9Var.w()) {
                        ie9.t();
                        return;
                    } else {
                        ie9.x(new sjg(ie9Var, (byte) 2));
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
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null && z77Var.W3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            case 1:
                z77 z77Var2 = MediaController.x().y0;
                if (z77Var2 != null && z77Var2.W3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                pti.v.b("onSkipToPrevious", new Object[0]);
                ie9 ie9Var = ((pti) this.h).n;
                if (ie9Var != null) {
                    z6i.e("Must be called from the main thread.");
                    if (!ie9Var.w()) {
                        ie9.t();
                        return;
                    } else {
                        ie9.x(new sjg(ie9Var, (byte) 1));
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
                    oia.F((oia.O0 + 1) % 3);
                    MusicPlayerService.g();
                    e40 e40Var = e40.R2;
                    if (e40Var != null) {
                        e40Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (oia.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    f17 f17Var = MusicPlayerService.w;
                    if (f17Var != null) {
                        f17Var.v0(oia.J0 ? 1 : 0);
                    }
                    e40 e40Var2 = e40.R2;
                    if (e40Var2 != null) {
                        e40Var2.T0();
                    }
                }
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(z77Var, false);
                    return;
                }
                return;
            case 1:
                bre breVar = (bre) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    oia.F((oia.O0 + 1) % 3);
                    breVar.f();
                    return;
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    MediaController x = MediaController.x();
                    if (oia.J0) {
                        i = 0;
                    }
                    x.j0(i);
                    breVar.b.v0(oia.J0 ? 1 : 0);
                    return;
                } else {
                    return;
                }
            default:
                pti ptiVar = (pti) obj;
                pti.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -ptiVar.e.c;
                            ie9 ie9Var = ptiVar.n;
                            if (ie9Var != null) {
                                long min = Math.min(ie9Var.g(), Math.max(0L, ie9Var.a() + j));
                                ie9 ie9Var2 = ptiVar.n;
                                if (ie9Var2 != null) {
                                    ie9Var2.q(new g07(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            tda tdaVar = ptiVar.d;
                            if (tdaVar != null) {
                                tdaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            tda tdaVar2 = ptiVar.d;
                            if (tdaVar2 != null) {
                                tdaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = ptiVar.e.c;
                            ie9 ie9Var3 = ptiVar.n;
                            if (ie9Var3 != null) {
                                long min2 = Math.min(ie9Var3.g(), Math.max(0L, ie9Var3.a() + j2));
                                ie9 ie9Var4 = ptiVar.n;
                                if (ie9Var4 != null) {
                                    ie9Var4.q(new g07(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(ptiVar.g);
                ptiVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ie9 ie9Var;
        switch (this.g) {
            case 2:
                pti.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ie9Var = ((pti) this.h).n) != null) {
                        ie9Var.r();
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
                pti.v.b("onPause", new Object[0]);
                ie9 ie9Var = ((pti) this.h).n;
                if (ie9Var != null) {
                    ie9Var.r();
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
                bre breVar = (bre) obj;
                z77 z77Var = MediaController.x().y0;
                if (z77Var == null) {
                    if (breVar.d != 0) {
                        q(zo6.r(new StringBuilder(), breVar.d, "_0"), null);
                        return;
                    }
                    return;
                }
                MediaController.x().Q(z77Var);
                return;
            default:
                pti.v.b("onPlay", new Object[0]);
                ie9 ie9Var = ((pti) obj).n;
                if (ie9Var != null) {
                    ie9Var.r();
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
                bre breVar = (bre) this.h;
                f17 f17Var = breVar.b;
                if (!TextUtils.isEmpty(str)) {
                    String[] split = str.split("_");
                    if (split.length == 2) {
                        try {
                            long parseLong = Long.parseLong(split[0]);
                            int parseInt = Integer.parseInt(split[1]);
                            ArrayList arrayList = (ArrayList) breVar.j.f(parseLong);
                            if (arrayList == null) {
                                breVar.e(new w7b(this, str, bundle, (byte) 11), parseLong);
                                return;
                            }
                            ArrayList arrayList2 = (ArrayList) breVar.k.f(parseLong);
                            if (parseInt >= 0 && parseInt < arrayList.size()) {
                                breVar.d = parseLong;
                                gg7.w1(breVar.c).c4.edit().putLong("auto_lastSelectedDialog", parseLong).apply();
                                MediaController.x().m0(arrayList, (z77) arrayList.get(parseInt), 0L, false, null, 0L);
                                f17Var.s0(arrayList2);
                                if (nth.D(parseLong)) {
                                    s8d s8dVar = (s8d) breVar.h.f(parseLong);
                                    if (s8dVar != null) {
                                        str3 = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                                    } else {
                                        str3 = "DELETED USER";
                                    }
                                    ((s07) f17Var.b).a.setQueueTitle(str3);
                                    return;
                                }
                                iqb iqbVar = (iqb) breVar.i.f(-parseLong);
                                if (iqbVar != null) {
                                    str2 = iqbVar.title;
                                } else {
                                    str2 = "DELETED CHAT";
                                }
                                ((s07) f17Var.b).a.setQueueTitle(str2);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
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
                bre breVar = (bre) this.h;
                ArrayList arrayList = breVar.g;
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    for (int i = 0; i < arrayList.size(); i++) {
                        long longValue = ((Long) arrayList.get(i)).longValue();
                        if (nth.D(longValue)) {
                            s8d s8dVar = (s8d) breVar.h.f(longValue);
                            if (s8dVar == null) {
                                continue;
                            } else {
                                String str5 = s8dVar.first_name;
                                if (str5 != null) {
                                    str3 = str5.toLowerCase();
                                } else {
                                    str3 = null;
                                }
                                String str6 = s8dVar.last_name;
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
                            iqb iqbVar = (iqb) breVar.i.f(-longValue);
                            if (iqbVar != null && (str2 = iqbVar.title) != null && str2.toLowerCase().contains(lowerCase)) {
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
