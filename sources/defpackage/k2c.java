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
public final class k2c {
    public static volatile k2c p;
    public final Context a;
    public final p97 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final cu6 h = new cu6();
    public final cu6 i = new cu6();
    public final cu6 j = new cu6();
    public final cu6 k = new cu6();
    public final cu6 l = new cu6();
    public final ArrayList o = new ArrayList();

    public k2c(Context context) {
        this.a = context;
        int i = ztc.w0;
        this.c = i;
        this.d = cm.d1(ep7.s1(i).c4, "auto_lastSelectedDialog", 0L);
        p97 p97Var = new p97(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = p97Var;
        c97 c97Var = (c97) p97Var.b;
        c97Var.a.setFlags(3);
        p97Var.q0(new j2c(this), null);
        c97Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        c97Var.a.setExtras(bundle);
        p97Var.o0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (ug7Var.N3()) {
                r3 |= 48;
            }
        }
        p97Var.u0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        p97Var.z0(hwa.J0 ? 1 : 0);
        v18.e().a(new iz2(this, (byte) 4), v18.h4);
    }

    public static k2c a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (k2c.class) {
                if (p == null) {
                    p = new k2c(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (hwa.r.length() > 0) {
            if (!hwa.w) {
                if ((hwa.x != 0 && (i = hwa.A) != 0 && i + hwa.x <= elapsedRealtime) || elapsedRealtime + 5 < hwa.A) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, vw6 vw6Var) {
        long j;
        if (!this.e) {
            this.o.add(new i2c(str, vw6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            sr7 a0 = sr7.a0(i);
            a0.a.b(new e59(this, a0, i, (byte) 27));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                pj4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new hsb(this, vw6Var, str, (byte) 2), j);
                return;
            }
            ((MediaBrowserService.Result) vw6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) vw6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2c.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        cu6 cu6Var = this.l;
        ArrayList arrayList = (ArrayList) cu6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        cu6Var.k(j, arrayList2);
        int i = this.c;
        sr7 a0 = sr7.a0(i);
        a0.a.b(new zj7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = hwa.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.y0(i2);
    }
}
