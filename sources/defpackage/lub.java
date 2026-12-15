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
public final class lub {
    public static volatile lub p;
    public final Context a;
    public final y37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final wo6 h = new wo6();
    public final wo6 i = new wo6();
    public final wo6 j = new wo6();
    public final wo6 k = new wo6();
    public final wo6 l = new wo6();
    public final ArrayList o = new ArrayList();

    public lub(Context context) {
        this.a = context;
        int i = ilc.t0;
        this.c = i;
        this.d = bm.d1(oj7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        y37 y37Var = new y37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = y37Var;
        l37 l37Var = (l37) y37Var.b;
        l37Var.a.setFlags(3);
        y37Var.l0(new kub(this), null);
        l37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        l37Var.a.setExtras(bundle);
        y37Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        db7 db7Var = MediaController.y().v0;
        if (db7Var != null) {
            r3 = MediaController.y().G() ? 2477828L : 2477830L;
            if (db7Var.K3()) {
                r3 |= 48;
            }
        }
        y37Var.o0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        y37Var.r0(joa.J0 ? 1 : 0);
        uv7.e().a(new dy2(this, (byte) 4), uv7.h4);
    }

    public static lub a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (lub.class) {
                if (p == null) {
                    p = new lub(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (joa.r.length() > 0) {
            if (!joa.w) {
                if ((joa.x != 0 && (i = joa.A) != 0 && i + joa.x <= elapsedRealtime) || elapsedRealtime + 5 < joa.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, ws6 ws6Var) {
        long j;
        if (!this.e) {
            this.o.add(new iub(str, ws6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            cm7 a0 = cm7.a0(i);
            a0.a.b(new ly8(this, a0, i, (byte) 27));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                cg4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new mza(this, ws6Var, str, (byte) 29), j);
                return;
            }
            ((MediaBrowserService.Result) ws6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) ws6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lub.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        wo6 wo6Var = this.l;
        ArrayList arrayList = (ArrayList) wo6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        wo6Var.k(j, arrayList2);
        int i = this.c;
        cm7 a0 = cm7.a0(i);
        a0.a.b(new je7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = joa.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.q0(i2);
    }
}
