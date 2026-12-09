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
public final class rsb {
    public static volatile rsb p;
    public final Context a;
    public final j37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final wn6 h = new wn6();
    public final wn6 i = new wn6();
    public final wn6 j = new wn6();
    public final wn6 k = new wn6();
    public final wn6 l = new wn6();
    public final ArrayList o = new ArrayList();

    public rsb(Context context) {
        this.a = context;
        int i = njc.t0;
        this.c = i;
        this.d = bm.d1(xi7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        j37 j37Var = new j37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = j37Var;
        w27 w27Var = (w27) j37Var.b;
        w27Var.a.setFlags(3);
        j37Var.q0(new qsb(this), null);
        w27Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        w27Var.a.setExtras(bundle);
        j37Var.o0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (pa7Var.J3()) {
                r3 |= 48;
            }
        }
        j37Var.t0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        j37Var.w0(bna.I0 ? 1 : 0);
        dv7.e().a(new ux2(this, (byte) 4), dv7.h4);
    }

    public static rsb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (rsb.class) {
                if (p == null) {
                    p = new rsb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (bna.r.length() > 0) {
            if (!bna.w) {
                if ((bna.x != 0 && (i = bna.A) != 0 && i + bna.x <= elapsedRealtime) || elapsedRealtime + 5 < bna.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, dp6 dp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new osb(str, dp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            ml7 a0 = ml7.a0(i);
            a0.a.b(new qz8(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                mf4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new n0b(this, dp6Var, str, (byte) 26), j);
                return;
            }
            ((MediaBrowserService.Result) dp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) dp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        wn6 wn6Var = this.l;
        ArrayList arrayList = (ArrayList) wn6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        wn6Var.k(j, arrayList2);
        int i = this.c;
        ml7 a0 = ml7.a0(i);
        a0.a.b(new sd7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = bna.N0;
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
