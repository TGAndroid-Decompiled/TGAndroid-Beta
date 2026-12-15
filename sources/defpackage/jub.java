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
public final class jub {
    public static volatile jub p;
    public final Context a;
    public final w37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final uo6 h = new uo6();
    public final uo6 i = new uo6();
    public final uo6 j = new uo6();
    public final uo6 k = new uo6();
    public final uo6 l = new uo6();
    public final ArrayList o = new ArrayList();

    public jub(Context context) {
        this.a = context;
        int i = glc.t0;
        this.c = i;
        this.d = bm.d1(mj7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        w37 w37Var = new w37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = w37Var;
        j37 j37Var = (j37) w37Var.b;
        j37Var.a.setFlags(3);
        w37Var.l0(new iub(this), null);
        j37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        j37Var.a.setExtras(bundle);
        w37Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            r3 = MediaController.y().G() ? 2477828L : 2477830L;
            if (bb7Var.K3()) {
                r3 |= 48;
            }
        }
        w37Var.o0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        w37Var.r0(hoa.J0 ? 1 : 0);
        sv7.e().a(new dy2(this, (byte) 4), sv7.h4);
    }

    public static jub a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (jub.class) {
                if (p == null) {
                    p = new jub(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (hoa.r.length() > 0) {
            if (!hoa.w) {
                if ((hoa.x != 0 && (i = hoa.A) != 0 && i + hoa.x <= elapsedRealtime) || elapsedRealtime + 5 < hoa.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, us6 us6Var) {
        long j;
        if (!this.e) {
            this.o.add(new gub(str, us6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            am7 a0 = am7.a0(i);
            a0.a.b(new jy8(this, a0, i, (byte) 27));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                cg4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new kza(this, us6Var, str, (byte) 29), j);
                return;
            }
            ((MediaBrowserService.Result) us6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) us6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jub.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        uo6 uo6Var = this.l;
        ArrayList arrayList = (ArrayList) uo6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        uo6Var.k(j, arrayList2);
        int i = this.c;
        am7 a0 = am7.a0(i);
        a0.a.b(new he7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = hoa.O0;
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
