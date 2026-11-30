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
public final class smb {
    public static volatile smb p;
    public final Context a;
    public final vy6 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final ej6 h = new ej6();
    public final ej6 i = new ej6();
    public final ej6 j = new ej6();
    public final ej6 k = new ej6();
    public final ej6 l = new ej6();
    public final ArrayList o = new ArrayList();

    public smb(Context context) {
        this.a = context;
        int i = pdc.t0;
        this.c = i;
        this.d = gl.b1(ce7.s1(i).X3, "auto_lastSelectedDialog", 0L);
        vy6 vy6Var = new vy6(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = vy6Var;
        iy6 iy6Var = (iy6) vy6Var.b;
        iy6Var.a.setFlags(3);
        vy6Var.p0(new rmb(this), null);
        iy6Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        iy6Var.a.setExtras(bundle);
        vy6Var.n0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (y57Var.I3()) {
                r3 |= 48;
            }
        }
        vy6Var.s0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        vy6Var.v0(kha.J0 ? 1 : 0);
        ep7.e().a(new wv2(this, (byte) 4), ep7.f4);
    }

    public static smb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (smb.class) {
                if (p == null) {
                    p = new smb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (kha.r.length() > 0) {
            if (!kha.w) {
                if ((kha.x != 0 && (i = kha.A) != 0 && i + kha.x <= elapsedRealtime) || elapsedRealtime + 5 < kha.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, gn6 gn6Var) {
        long j;
        if (!this.e) {
            this.o.add(new qmb(str, gn6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            rg7 a0 = rg7.a0(i);
            a0.a.c(new i59(this, a0, i, (byte) 23));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                yc4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new dva(this, gn6Var, str, (byte) 24), j);
                return;
            }
            ((MediaBrowserService.Result) gn6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) gn6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        ej6 ej6Var = this.l;
        ArrayList arrayList = (ArrayList) ej6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        ej6Var.k(j, arrayList2);
        int i = this.c;
        rg7 a0 = rg7.a0(i);
        a0.a.c(new y87(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = kha.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.u0(i2);
    }
}
