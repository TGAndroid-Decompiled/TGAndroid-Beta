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
public final class rwb {
    public static volatile rwb p;
    public final Context a;
    public final b57 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final kp6 h = new kp6();
    public final kp6 i = new kp6();
    public final kp6 j = new kp6();
    public final kp6 k = new kp6();
    public final kp6 l = new kp6();
    public final ArrayList o = new ArrayList();

    public rwb(Context context) {
        this.a = context;
        int i = znc.t0;
        this.c = i;
        this.d = bm.e1(pk7.u1(i).Z3, "auto_lastSelectedDialog", 0L);
        b57 b57Var = new b57(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = b57Var;
        o47 o47Var = (o47) b57Var.b;
        o47Var.a.setFlags(3);
        b57Var.p0(new qwb(this), null);
        o47Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        o47Var.a.setExtras(bundle);
        b57Var.n0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            r3 = MediaController.y().G() ? 2477828L : 2477830L;
            if (fc7Var.S3()) {
                r3 |= 48;
            }
        }
        b57Var.s0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        b57Var.w0(hqa.K0 ? 1 : 0);
        xw7.e().a(new ay2(this, (byte) 4), xw7.k4);
    }

    public static rwb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (rwb.class) {
                if (p == null) {
                    p = new rwb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (hqa.q.length() > 0) {
            if (!hqa.v) {
                if ((hqa.w != 0 && (i = hqa.z) != 0 && i + hqa.w <= elapsedRealtime) || elapsedRealtime + 5 < hqa.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, rq6 rq6Var) {
        long j;
        if (!this.e) {
            this.o.add(new pwb(str, rq6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            en7 a0 = en7.a0(i);
            a0.a.b(new b29(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new djb(this, rq6Var, str, (byte) 7), j);
                return;
            }
            ((MediaBrowserService.Result) rq6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) rq6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rwb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        kp6 kp6Var = this.l;
        ArrayList arrayList = (ArrayList) kp6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        kp6Var.k(j, arrayList2);
        int i = this.c;
        en7 a0 = en7.a0(i);
        a0.a.b(new kf7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = hqa.P0;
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
