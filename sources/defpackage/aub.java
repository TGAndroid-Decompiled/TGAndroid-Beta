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
public final class aub {
    public static volatile aub p;
    public final Context a;
    public final s37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final ro6 h = new ro6();
    public final ro6 i = new ro6();
    public final ro6 j = new ro6();
    public final ro6 k = new ro6();
    public final ro6 l = new ro6();
    public final ArrayList o = new ArrayList();

    public aub(Context context) {
        this.a = context;
        int i = wkc.t0;
        this.c = i;
        this.d = bm.d1(ij7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        s37 s37Var = new s37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = s37Var;
        f37 f37Var = (f37) s37Var.b;
        f37Var.a.setFlags(3);
        s37Var.l0(new ztb(this), null);
        f37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        f37Var.a.setExtras(bundle);
        s37Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            r3 = MediaController.y().G() ? 2477828L : 2477830L;
            if (xa7Var.K3()) {
                r3 |= 48;
            }
        }
        s37Var.o0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        s37Var.r0(doa.J0 ? 1 : 0);
        ov7.e().a(new dy2(this, (byte) 4), ov7.h4);
    }

    public static aub a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (aub.class) {
                if (p == null) {
                    p = new aub(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (doa.r.length() > 0) {
            if (!doa.w) {
                if ((doa.x != 0 && (i = doa.A) != 0 && i + doa.x <= elapsedRealtime) || elapsedRealtime + 5 < doa.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, rs6 rs6Var) {
        long j;
        if (!this.e) {
            this.o.add(new xtb(str, rs6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            wl7 a0 = wl7.a0(i);
            a0.a.b(new i09(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new gza(this, rs6Var, str, (byte) 29), j);
                return;
            }
            ((MediaBrowserService.Result) rs6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) rs6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aub.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        ro6 ro6Var = this.l;
        ArrayList arrayList = (ArrayList) ro6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        ro6Var.k(j, arrayList2);
        int i = this.c;
        wl7 a0 = wl7.a0(i);
        a0.a.b(new de7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = doa.O0;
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
