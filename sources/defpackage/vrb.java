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
public final class vrb {
    public static volatile vrb p;
    public final Context a;
    public final f27 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final qm6 h = new qm6();
    public final qm6 i = new qm6();
    public final qm6 j = new qm6();
    public final qm6 k = new qm6();
    public final qm6 l = new qm6();
    public final ArrayList o = new ArrayList();

    public vrb(Context context) {
        this.a = context;
        int i = uic.t0;
        this.c = i;
        this.d = ul.c1(qh7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        f27 f27Var = new f27(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = f27Var;
        s17 s17Var = (s17) f27Var.b;
        s17Var.a.setFlags(3);
        f27Var.p0(new urb(this), null);
        s17Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        s17Var.a.setExtras(bundle);
        f27Var.m0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        k97 k97Var = MediaController.z().v0;
        if (k97Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (k97Var.J3()) {
                r3 |= 48;
            }
        }
        f27Var.s0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        f27Var.v0(fma.I0 ? 1 : 0);
        yt7.e().a(new px2(this, (byte) 4), yt7.h4);
    }

    public static vrb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (vrb.class) {
                if (p == null) {
                    p = new vrb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (fma.r.length() > 0) {
            if (!fma.w) {
                if ((fma.x != 0 && (i = fma.A) != 0 && i + fma.x <= elapsedRealtime) || elapsedRealtime + 5 < fma.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, sq6 sq6Var) {
        long j;
        if (!this.e) {
            this.o.add(new trb(str, sq6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            gk7 a0 = gk7.a0(i);
            a0.a.b(new j69(this, a0, i, (byte) 24));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new vza(this, sq6Var, str, (byte) 26), j);
                return;
            }
            ((MediaBrowserService.Result) sq6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) sq6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vrb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        qm6 qm6Var = this.l;
        ArrayList arrayList = (ArrayList) qm6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        qm6Var.k(j, arrayList2);
        int i = this.c;
        gk7 a0 = gk7.a0(i);
        a0.a.b(new nc7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = fma.N0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.u0(i2);
    }
}
