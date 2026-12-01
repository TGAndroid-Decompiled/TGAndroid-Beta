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
public final class gpb {
    public static volatile gpb p;
    public final Context a;
    public final v07 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final gl6 h = new gl6();
    public final gl6 i = new gl6();
    public final gl6 j = new gl6();
    public final gl6 k = new gl6();
    public final gl6 l = new gl6();
    public final ArrayList o = new ArrayList();

    public gpb(Context context) {
        this.a = context;
        int i = bgc.t0;
        this.c = i;
        this.d = gl.b1(fg7.s1(i).X3, "auto_lastSelectedDialog", 0L);
        v07 v07Var = new v07(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = v07Var;
        i07 i07Var = (i07) v07Var.b;
        i07Var.a.setFlags(3);
        v07Var.p0(new fpb(this), null);
        i07Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        i07Var.a.setExtras(bundle);
        v07Var.m0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (a87Var.I3()) {
                r3 |= 48;
            }
        }
        v07Var.t0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        v07Var.w0(vja.J0 ? 1 : 0);
        nr7.e().a(new rw2(this, (byte) 4), nr7.f4);
    }

    public static gpb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (gpb.class) {
                if (p == null) {
                    p = new gpb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (vja.r.length() > 0) {
            if (!vja.w) {
                if ((vja.x != 0 && (i = vja.A) != 0 && i + vja.x <= elapsedRealtime) || elapsedRealtime + 5 < vja.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, hp6 hp6Var) {
        long j;
        if (!this.e) {
            this.o.add(new epb(str, hp6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            vi7 a0 = vi7.a0(i);
            a0.a.c(new q79(this, a0, i, (byte) 23));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                ae4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new pxa(this, hp6Var, str, (byte) 23), j);
                return;
            }
            ((MediaBrowserService.Result) hp6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) hp6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        gl6 gl6Var = this.l;
        ArrayList arrayList = (ArrayList) gl6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        gl6Var.k(j, arrayList2);
        int i = this.c;
        vi7 a0 = vi7.a0(i);
        a0.a.c(new bb7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = vja.O0;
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
