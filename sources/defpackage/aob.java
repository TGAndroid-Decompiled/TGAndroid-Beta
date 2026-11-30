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
public final class aob {
    public static volatile aob p;
    public final Context a;
    public final wz6 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final ik6 h = new ik6();
    public final ik6 i = new ik6();
    public final ik6 j = new ik6();
    public final ik6 k = new ik6();
    public final ik6 l = new ik6();
    public final ArrayList o = new ArrayList();

    public aob(Context context) {
        this.a = context;
        int i = wec.t0;
        this.c = i;
        this.d = hl.b1(ef7.s1(i).X3, "auto_lastSelectedDialog", 0L);
        wz6 wz6Var = new wz6(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = wz6Var;
        jz6 jz6Var = (jz6) wz6Var.b;
        jz6Var.a.setFlags(3);
        wz6Var.l0(new znb(this), null);
        jz6Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        jz6Var.a.setExtras(bundle);
        wz6Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a77 a77Var = MediaController.z().v0;
        if (a77Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (a77Var.I3()) {
                r3 |= 48;
            }
        }
        wz6Var.p0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        wz6Var.s0(qia.J0 ? 1 : 0);
        lq7.e().a(new yv2(this, (byte) 4), lq7.f4);
    }

    public static aob a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (aob.class) {
                if (p == null) {
                    p = new aob(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (qia.r.length() > 0) {
            if (!qia.w) {
                if ((qia.x != 0 && (i = qia.A) != 0 && i + qia.x <= elapsedRealtime) || elapsedRealtime + 5 < qia.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, fp6 fp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new ynb(str, fp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            uh7 a0 = uh7.a0(i);
            a0.a.c(new o69(this, a0, i, (byte) 23));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ed4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new lwa(this, fp6Var, str, (byte) 24), j);
                return;
            }
            ((MediaBrowserService.Result) fp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) fp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aob.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        ik6 ik6Var = this.l;
        ArrayList arrayList = (ArrayList) ik6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        ik6Var.k(j, arrayList2);
        int i = this.c;
        uh7 a0 = uh7.a0(i);
        a0.a.c(new aa7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = qia.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.r0(i2);
    }
}
