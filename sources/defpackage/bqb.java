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
public final class bqb {
    public static volatile bqb p;
    public final Context a;
    public final p17 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final bm6 h = new bm6();
    public final bm6 i = new bm6();
    public final bm6 j = new bm6();
    public final bm6 k = new bm6();
    public final bm6 l = new bm6();
    public final ArrayList o = new ArrayList();

    public bqb(Context context) {
        this.a = context;
        int i = ygc.t0;
        this.c = i;
        this.d = pl.c1(ah7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        p17 p17Var = new p17(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = p17Var;
        c17 c17Var = (c17) p17Var.b;
        c17Var.a.setFlags(3);
        p17Var.q0(new aqb(this), null);
        c17Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        c17Var.a.setExtras(bundle);
        p17Var.n0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (u87Var.J3()) {
                r3 |= 48;
            }
        }
        p17Var.u0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        p17Var.x0(mka.I0 ? 1 : 0);
        es7.e().a(new lx2(this, (byte) 4), es7.f4);
    }

    public static bqb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (bqb.class) {
                if (p == null) {
                    p = new bqb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (mka.q.length() > 0) {
            if (!mka.v) {
                if ((mka.w != 0 && (i = mka.z) != 0 && i + mka.w <= elapsedRealtime) || elapsedRealtime + 5 < mka.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, bq6 bq6Var) {
        long j;
        if (!this.e) {
            this.o.add(new zpb(str, bq6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            pj7 a0 = pj7.a0(i);
            a0.a.b(new q49(this, a0, i, (byte) 24));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ve4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new jya(this, bq6Var, str, (byte) 24), j);
                return;
            }
            ((MediaBrowserService.Result) bq6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) bq6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        bm6 bm6Var = this.l;
        ArrayList arrayList = (ArrayList) bm6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        bm6Var.k(j, arrayList2);
        int i = this.c;
        pj7 a0 = pj7.a0(i);
        a0.a.b(new ub7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = mka.N0;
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
