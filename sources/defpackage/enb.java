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
public final class enb {
    public static volatile enb p;
    public final Context a;
    public final oz6 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final zj6 h = new zj6();
    public final zj6 i = new zj6();
    public final zj6 j = new zj6();
    public final zj6 k = new zj6();
    public final zj6 l = new zj6();
    public final ArrayList o = new ArrayList();

    public enb(Context context) {
        this.a = context;
        int i = aec.t0;
        this.c = i;
        this.d = hm.a1(ye7.t1(i).X3, "auto_lastSelectedDialog", 0L);
        oz6 oz6Var = new oz6(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = oz6Var;
        bz6 bz6Var = (bz6) oz6Var.b;
        bz6Var.a.setFlags(3);
        oz6Var.l0(new dnb(this), null);
        bz6Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        bz6Var.a.setExtras(bundle);
        oz6Var.j0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            r3 = MediaController.z().G() ? 2477828L : 2477830L;
            if (s67Var.I3()) {
                r3 |= 48;
            }
        }
        oz6Var.p0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        oz6Var.s0(rha.J0 ? 1 : 0);
        op7.e().a(new tw2(this, (byte) 4), op7.f4);
    }

    public static enb a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (enb.class) {
                if (p == null) {
                    p = new enb(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (rha.r.length() > 0) {
            if (!rha.w) {
                if ((rha.x != 0 && (i = rha.A) != 0 && i + rha.x <= elapsedRealtime) || elapsedRealtime + 5 < rha.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, lh6 lh6Var) {
        long j;
        if (!this.e) {
            this.o.add(new cnb(str, lh6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            nh7 a0 = nh7.a0(i);
            a0.a.c(new p59(this, a0, i, (byte) 23));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                fd4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new kza(this, lh6Var, str, (byte) 18), j);
                return;
            }
            ((MediaBrowserService.Result) lh6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) lh6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.enb.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        zj6 zj6Var = this.l;
        ArrayList arrayList = (ArrayList) zj6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        zj6Var.k(j, arrayList2);
        int i = this.c;
        nh7 a0 = nh7.a0(i);
        a0.a.c(new u97(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = rha.O0;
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
