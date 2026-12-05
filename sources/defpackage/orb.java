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
public final class orb {
    public static volatile orb p;
    public final Context a;
    public final z17 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final lm6 h = new lm6();
    public final lm6 i = new lm6();
    public final lm6 j = new lm6();
    public final lm6 k = new lm6();
    public final lm6 l = new lm6();
    public final ArrayList o = new ArrayList();

    public orb(Context context) {
        this.a = context;
        int i = nic.t0;
        this.c = i;
        this.d = pl.c1(kh7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        z17 z17Var = new z17(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = z17Var;
        m17 m17Var = (m17) z17Var.b;
        m17Var.a.setFlags(3);
        z17Var.q0(new nrb(this), null);
        m17Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        m17Var.a.setExtras(bundle);
        z17Var.n0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        e97 e97Var = MediaController.z().v0;
        if (e97Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (e97Var.J3()) {
                r3 |= 48;
            }
        }
        z17Var.t0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        z17Var.x0(tla.I0 ? 1 : 0);
        rt7.e().a(new kx2(this, (byte) 4), rt7.h4);
    }

    public static orb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (orb.class) {
                if (p == null) {
                    p = new orb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (tla.q.length() > 0) {
            if (!tla.v) {
                if ((tla.w != 0 && (i = tla.z) != 0 && i + tla.w <= elapsedRealtime) || elapsedRealtime + 5 < tla.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, mq6 mq6Var) {
        long j;
        if (!this.e) {
            this.o.add(new mrb(str, mq6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            ak7 a0 = ak7.a0(i);
            a0.a.b(new a69(this, a0, i, (byte) 24));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ef4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new mza(this, mq6Var, str, (byte) 26), j);
                return;
            }
            ((MediaBrowserService.Result) mq6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) mq6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.orb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        lm6 lm6Var = this.l;
        ArrayList arrayList = (ArrayList) lm6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        lm6Var.k(j, arrayList2);
        int i = this.c;
        ak7 a0 = ak7.a0(i);
        a0.a.b(new fc7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = tla.N0;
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
