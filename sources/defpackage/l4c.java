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
public final class l4c {
    public static volatile l4c p;
    public final Context a;
    public final bb7 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final mv6 h = new mv6();
    public final mv6 i = new mv6();
    public final mv6 j = new mv6();
    public final mv6 k = new mv6();
    public final mv6 l = new mv6();
    public final ArrayList o = new ArrayList();

    public l4c(Context context) {
        this.a = context;
        int i = hwc.w0;
        this.c = i;
        this.d = cn.e1(pq7.v1(i).c4, "auto_lastSelectedDialog", 0L);
        bb7 bb7Var = new bb7(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = bb7Var;
        oa7 oa7Var = (oa7) bb7Var.b;
        oa7Var.a.setFlags(3);
        bb7Var.s0(new k4c(this), null);
        oa7Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        oa7Var.a.setExtras(bundle);
        bb7Var.q0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (fi7Var.U3()) {
                r3 |= 48;
            }
        }
        bb7Var.v0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        bb7Var.A0(yxa.J0 ? 1 : 0);
        j38.e().a(new l03(this, (byte) 4), j38.l4);
    }

    public static l4c a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (l4c.class) {
                if (p == null) {
                    p = new l4c(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (yxa.q.length() > 0) {
            if (!yxa.v) {
                if ((yxa.w != 0 && (i = yxa.z) != 0 && i + yxa.w <= elapsedRealtime) || elapsedRealtime + 5 < yxa.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, xs6 xs6Var) {
        long j;
        if (!this.e) {
            this.o.add(new j4c(str, xs6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            et7 a0 = et7.a0(i);
            a0.a.b(new s89(this, a0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new fpb(this, xs6Var, str, (byte) 9), j);
                return;
            }
            ((MediaBrowserService.Result) xs6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) xs6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4c.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        mv6 mv6Var = this.l;
        ArrayList arrayList = (ArrayList) mv6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        mv6Var.k(j, arrayList2);
        int i = this.c;
        et7 a0 = et7.a0(i);
        a0.a.b(new ll7(this, a0, j, i, (byte) 19));
    }

    public final void f() {
        int i = yxa.O0;
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
        }
        this.b.x0(i2);
    }
}
