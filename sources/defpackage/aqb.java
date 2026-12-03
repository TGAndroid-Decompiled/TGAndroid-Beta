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
public final class aqb {
    public static volatile aqb p;
    public final Context a;
    public final n17 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final zl6 h = new zl6();
    public final zl6 i = new zl6();
    public final zl6 j = new zl6();
    public final zl6 k = new zl6();
    public final zl6 l = new zl6();
    public final ArrayList o = new ArrayList();

    public aqb(Context context) {
        this.a = context;
        int i = xgc.t0;
        this.c = i;
        this.d = ol.b1(yg7.s1(i).X3, "auto_lastSelectedDialog", 0L);
        n17 n17Var = new n17(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = n17Var;
        a17 a17Var = (a17) n17Var.b;
        a17Var.a.setFlags(3);
        n17Var.q0(new zpb(this), null);
        a17Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        a17Var.a.setExtras(bundle);
        n17Var.n0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        s87 s87Var = MediaController.y().v0;
        if (s87Var != null) {
            r3 = MediaController.y().F() ? 2477828L : 2477830L;
            if (s87Var.I3()) {
                r3 |= 48;
            }
        }
        n17Var.u0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        n17Var.x0(lka.I0 ? 1 : 0);
        ds7.e().a(new kx2(this, (byte) 4), ds7.f4);
    }

    public static aqb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (aqb.class) {
                if (p == null) {
                    p = new aqb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (lka.q.length() > 0) {
            if (!lka.v) {
                if ((lka.w != 0 && (i = lka.z) != 0 && i + lka.w <= elapsedRealtime) || elapsedRealtime + 5 < lka.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, zp6 zp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new ypb(str, zp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            oj7 a0 = oj7.a0(i);
            a0.a.c(new p49(this, a0, i, (byte) 24));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ue4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new iya(this, zp6Var, str, (byte) 24), j);
                return;
            }
            ((MediaBrowserService.Result) zp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) zp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aqb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        zl6 zl6Var = this.l;
        ArrayList arrayList = (ArrayList) zl6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        zl6Var.k(j, arrayList2);
        int i = this.c;
        oj7 a0 = oj7.a0(i);
        a0.a.c(new tb7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = lka.N0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.w0(i2);
    }
}
