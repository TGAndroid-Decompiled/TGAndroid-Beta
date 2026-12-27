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
public final class qnd {
    public static volatile qnd p;
    public final Context a;
    public final ta7 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final fv6 h = new fv6();
    public final fv6 i = new fv6();
    public final fv6 j = new fv6();
    public final fv6 k = new fv6();
    public final fv6 l = new fv6();
    public final ArrayList o = new ArrayList();

    public qnd(Context context) {
        this.a = context;
        int i = mfe.w0;
        this.c = i;
        this.d = an.e1(kq7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        ta7 ta7Var = new ta7(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = ta7Var;
        ga7 ga7Var = (ga7) ta7Var.b;
        ga7Var.a.setFlags(3);
        ta7Var.q0(new pnd(this), null);
        ga7Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        ga7Var.a.setExtras(bundle);
        ta7Var.o0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        vh7 vh7Var = MediaController.x().y0;
        if (vh7Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (vh7Var.U3()) {
                r3 |= 48;
            }
        }
        ta7Var.u0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        ta7Var.y0(pxa.J0 ? 1 : 0);
        e38.e().a(new d03(this, (byte) 5), e38.l4);
    }

    public static qnd a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (qnd.class) {
                if (p == null) {
                    p = new qnd(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (pxa.q.length() > 0) {
            if (!pxa.v) {
                if ((pxa.w != 0 && (i = pxa.z) != 0 && i + pxa.w <= elapsedRealtime) || elapsedRealtime + 5 < pxa.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, cs6 cs6Var) {
        long j;
        if (!this.e) {
            this.o.add(new ond(str, cs6Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            at7 b0 = at7.b0(i);
            b0.a.b(new p89(this, b0, i, (byte) 28));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new yob(this, cs6Var, str, (byte) 9), j);
                return;
            }
            ((MediaBrowserService.Result) cs6Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) cs6Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qnd.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        fv6 fv6Var = this.l;
        ArrayList arrayList = (ArrayList) fv6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        fv6Var.k(j, arrayList2);
        int i = this.c;
        at7 b0 = at7.b0(i);
        b0.a.b(new zk7(this, b0, j, i, (byte) 19));
    }

    public final void f() {
        int i = pxa.O0;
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
