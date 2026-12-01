package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicBrowserService;
import org.telegram.ui.LaunchActivity;
public final class ipb {
    public static volatile ipb p;
    public final Context a;
    public final u07 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final fl6 h = new fl6();
    public final fl6 i = new fl6();
    public final fl6 j = new fl6();
    public final fl6 k = new fl6();
    public final fl6 l = new fl6();
    public final ArrayList o = new ArrayList();

    public ipb(Context context) {
        this.a = context;
        int i = dgc.t0;
        this.c = i;
        this.d = gl.b1(fg7.s1(i).X3, "auto_lastSelectedDialog", 0L);
        u07 u07Var = new u07(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = u07Var;
        h07 h07Var = (h07) u07Var.b;
        h07Var.a.setFlags(3);
        u07Var.p0(new hpb(this), null);
        h07Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        h07Var.a.setExtras(bundle);
        u07Var.m0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (z77Var.I3()) {
                r3 |= 48;
            }
        }
        u07Var.t0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        u07Var.w0(wja.J0 ? 1 : 0);
        or7.e().a(new rw2(this, (byte) 4), or7.f4);
    }

    public static ipb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (ipb.class) {
                if (p == null) {
                    p = new ipb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (wja.r.length() > 0) {
            if (!wja.w) {
                if ((wja.x != 0 && (i = wja.A) != 0 && i + wja.x <= elapsedRealtime) || elapsedRealtime + 5 < wja.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, gp6 gp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new gpb(str, gp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            vi7 a0 = vi7.a0(i);
            a0.a.c(new z39(this, a0, i, (byte) 24));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                zd4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new qxa(this, gp6Var, str, (byte) 24), j);
                return;
            }
            ((MediaBrowserService.Result) gp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) gp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ipb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        fl6 fl6Var = this.l;
        ArrayList arrayList = (ArrayList) fl6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        fl6Var.k(j, arrayList2);
        int i = this.c;
        vi7 a0 = vi7.a0(i);
        a0.a.c(new bb7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = wja.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.v0(i2);
    }
}
