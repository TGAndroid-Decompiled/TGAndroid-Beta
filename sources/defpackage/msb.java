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
public final class msb {
    public static volatile msb p;
    public final Context a;
    public final x27 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final vn6 h = new vn6();
    public final vn6 i = new vn6();
    public final vn6 j = new vn6();
    public final vn6 k = new vn6();
    public final vn6 l = new vn6();
    public final ArrayList o = new ArrayList();

    public msb(Context context) {
        this.a = context;
        int i = djc.t0;
        this.c = i;
        this.d = am.d1(li7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        x27 x27Var = new x27(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = x27Var;
        k27 k27Var = (k27) x27Var.b;
        k27Var.a.setFlags(3);
        x27Var.n0(new lsb(this), null);
        k27Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        k27Var.a.setExtras(bundle);
        x27Var.l0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ca7 ca7Var = MediaController.y().v0;
        if (ca7Var != null) {
            r3 = MediaController.y().H() ? 2477828L : 2477830L;
            if (ca7Var.J3()) {
                r3 |= 48;
            }
        }
        x27Var.r0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        x27Var.u0(uma.I0 ? 1 : 0);
        ru7.e().a(new rx2(this, (byte) 4), ru7.h4);
    }

    public static msb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (msb.class) {
                if (p == null) {
                    p = new msb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (uma.r.length() > 0) {
            if (!uma.w) {
                if ((uma.x != 0 && (i = uma.A) != 0 && i + uma.x <= elapsedRealtime) || elapsedRealtime + 5 < uma.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, cp6 cp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new ksb(str, cp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            zk7 a0 = zk7.a0(i);
            a0.a.b(new hz8(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new j0b(this, cp6Var, str, (byte) 27), j);
                return;
            }
            ((MediaBrowserService.Result) cp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) cp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.msb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        vn6 vn6Var = this.l;
        ArrayList arrayList = (ArrayList) vn6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        vn6Var.k(j, arrayList2);
        int i = this.c;
        zk7 a0 = zk7.a0(i);
        a0.a.b(new gd7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = uma.N0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.t0(i2);
    }
}
