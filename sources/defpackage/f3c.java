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
public final class f3c {
    public static volatile f3c p;
    public final Context a;
    public final ma7 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final jv6 h = new jv6();
    public final jv6 i = new jv6();
    public final jv6 j = new jv6();
    public final jv6 k = new jv6();
    public final jv6 l = new jv6();
    public final ArrayList o = new ArrayList();

    public f3c(Context context) {
        this.a = context;
        int i = yuc.w0;
        this.c = i;
        this.d = cn.e1(cq7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        ma7 ma7Var = new ma7(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = ma7Var;
        z97 z97Var = (z97) ma7Var.b;
        z97Var.a.setFlags(3);
        ma7Var.s0(new e3c(this), null);
        z97Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        z97Var.a.setExtras(bundle);
        ma7Var.q0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (qh7Var.U3()) {
                r3 |= 48;
            }
        }
        ma7Var.v0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        ma7Var.B0(xwa.J0 ? 1 : 0);
        v28.e().a(new j03(this, (byte) 4), v28.l4);
    }

    public static f3c a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (f3c.class) {
                if (p == null) {
                    p = new f3c(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (xwa.q.length() > 0) {
            if (!xwa.v) {
                if ((xwa.w != 0 && (i = xwa.z) != 0 && i + xwa.w <= elapsedRealtime) || elapsedRealtime + 5 < xwa.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, gs6 gs6Var) {
        long j;
        if (!this.e) {
            this.o.add(new d3c(str, gs6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            qs7 a0 = qs7.a0(i);
            a0.a.b(new v79(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new gob(this, gs6Var, str, (byte) 8), j);
                return;
            }
            ((MediaBrowserService.Result) gs6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) gs6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f3c.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        jv6 jv6Var = this.l;
        ArrayList arrayList = (ArrayList) jv6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        jv6Var.k(j, arrayList2);
        int i = this.c;
        qs7 a0 = qs7.a0(i);
        a0.a.b(new vk7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = xwa.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.z0(i2);
    }
}
