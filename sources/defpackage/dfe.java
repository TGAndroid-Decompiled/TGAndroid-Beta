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
public final class dfe {
    public static volatile dfe p;
    public final Context a;
    public final w37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final xo6 h = new xo6();
    public final xo6 i = new xo6();
    public final xo6 j = new xo6();
    public final xo6 k = new xo6();
    public final xo6 l = new xo6();
    public final ArrayList o = new ArrayList();

    public dfe(Context context) {
        this.a = context;
        int i = b6f.w0;
        this.c = i;
        this.d = nm.e1(gj7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        w37 w37Var = new w37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = w37Var;
        j37 j37Var = (j37) w37Var.b;
        j37Var.a.setFlags(3);
        w37Var.h0(new eq7(this, (byte) 1), null);
        j37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        j37Var.a.setExtras(bundle);
        w37Var.f0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (xa7Var.V3()) {
                r3 |= 48;
            }
        }
        w37Var.k0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        w37Var.o0(fna.J0 ? 1 : 0);
        yv7.e().a(new jx2(this, (byte) 5), yv7.l4);
    }

    public static dfe a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (dfe.class) {
                if (p == null) {
                    p = new dfe(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (fna.q.length() > 0) {
            if (!fna.v) {
                if ((fna.w != 0 && (i = fna.z) != 0 && i + fna.w <= elapsedRealtime) || elapsedRealtime + 5 < fna.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, vl6 vl6Var) {
        long j;
        if (!this.e) {
            this.o.add(new cfe(str, vl6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            xl7 b0 = xl7.b0(i);
            b0.a.b(new wz8(this, b0, i, (byte) 28));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new pdb(this, vl6Var, str, (byte) 8), j);
                return;
            }
            ((MediaBrowserService.Result) vl6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) vl6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dfe.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        xo6 xo6Var = this.l;
        ArrayList arrayList = (ArrayList) xo6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        xo6Var.k(j, arrayList2);
        int i = this.c;
        xl7 b0 = xl7.b0(i);
        b0.a.b(new xd7(this, b0, j, i, (byte) 19));
    }

    public final void f() {
        int i = fna.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.m0(i2);
    }
}
