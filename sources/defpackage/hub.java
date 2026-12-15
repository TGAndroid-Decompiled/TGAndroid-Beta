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
public final class hub {
    public static volatile hub p;
    public final Context a;
    public final v37 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final to6 h = new to6();
    public final to6 i = new to6();
    public final to6 j = new to6();
    public final to6 k = new to6();
    public final to6 l = new to6();
    public final ArrayList o = new ArrayList();

    public hub(Context context) {
        this.a = context;
        int i = dlc.t0;
        this.c = i;
        this.d = bm.d1(lj7.s1(i).Z3, "auto_lastSelectedDialog", 0L);
        v37 v37Var = new v37(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = v37Var;
        i37 i37Var = (i37) v37Var.b;
        i37Var.a.setFlags(3);
        v37Var.l0(new gub(this), null);
        i37Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        i37Var.a.setExtras(bundle);
        v37Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ab7 ab7Var = MediaController.y().v0;
        if (ab7Var != null) {
            r3 = MediaController.y().G() ? 2477828L : 2477830L;
            if (ab7Var.K3()) {
                r3 |= 48;
            }
        }
        v37Var.o0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        v37Var.r0(goa.J0 ? 1 : 0);
        rv7.e().a(new dy2(this, (byte) 4), rv7.h4);
    }

    public static hub a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (hub.class) {
                if (p == null) {
                    p = new hub(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (goa.r.length() > 0) {
            if (!goa.w) {
                if ((goa.x != 0 && (i = goa.A) != 0 && i + goa.x <= elapsedRealtime) || elapsedRealtime + 5 < goa.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, ts6 ts6Var) {
        long j;
        if (!this.e) {
            this.o.add(new eub(str, ts6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            zl7 a0 = zl7.a0(i);
            a0.a.b(new iy8(this, a0, i, (byte) 27));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                bg4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new jza(this, ts6Var, str, (byte) 29), j);
                return;
            }
            ((MediaBrowserService.Result) ts6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) ts6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hub.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        to6 to6Var = this.l;
        ArrayList arrayList = (ArrayList) to6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        to6Var.k(j, arrayList2);
        int i = this.c;
        zl7 a0 = zl7.a0(i);
        a0.a.b(new ge7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = goa.O0;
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
