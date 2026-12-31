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
public final class bre {
    public static volatile bre p;
    public final Context a;
    public final f17 b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public Paint m;
    public RectF n;
    public final ArrayList g = new ArrayList();
    public final bm6 h = new bm6();
    public final bm6 i = new bm6();
    public final bm6 j = new bm6();
    public final bm6 k = new bm6();
    public final bm6 l = new bm6();
    public final ArrayList o = new ArrayList();

    public bre(Context context) {
        this.a = context;
        int i = zhf.w0;
        this.c = i;
        this.d = pm.e1(gg7.w1(i).c4, "auto_lastSelectedDialog", 0L);
        f17 f17Var = new f17(context, "TelegramMediaSession", (ComponentName) null, (PendingIntent) null);
        this.b = f17Var;
        s07 s07Var = (s07) f17Var.b;
        s07Var.a.setFlags(3);
        f17Var.m0(new en7(this, (byte) 1), null);
        s07Var.a.setSessionActivity(PendingIntent.getActivity(context, 99, new Intent(context, LaunchActivity.class), 167772160));
        Bundle bundle = new Bundle();
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_QUEUE", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
        bundle.putBoolean("com.google.android.gms.car.media.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        s07Var.a.setExtras(bundle);
        f17Var.k0(true);
        ArrayList arrayList = new ArrayList();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            r3 = MediaController.x().G() ? 2477828L : 2477830L;
            if (z77Var.W3()) {
                r3 |= 48;
            }
        }
        f17Var.r0(new PlaybackStateCompat(0, 0L, 0L, 1.0f, r3, 0, null, elapsedRealtime, arrayList, -1L, null));
        f();
        f17Var.v0(oia.J0 ? 1 : 0);
        ws7.e().a(new wv2(this, (byte) 5), ws7.l4);
    }

    public static bre a(MusicBrowserService musicBrowserService) {
        if (p == null) {
            synchronized (bre.class) {
                if (p == null) {
                    p = new bre(musicBrowserService.getApplicationContext());
                }
            }
        }
        return p;
    }

    public static boolean b() {
        int i;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() / 1000);
        if (oia.q.length() > 0) {
            if (!oia.v) {
                if ((oia.w != 0 && (i = oia.z) != 0 && i + oia.w <= elapsedRealtime) || elapsedRealtime + 5 < oia.z) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void c(String str, q56 q56Var) {
        long j;
        if (!this.e) {
            this.o.add(new are(str, q56Var));
            if (this.f) {
                return;
            }
            this.f = true;
            int i = this.c;
            wi7 c0 = wi7.c0(i);
            c0.a.b(new lw8(this, c0, i, (byte) 26));
            return;
        }
        if (str != null && str.startsWith("__CHAT_")) {
            try {
                j = Long.parseLong(str.substring(7));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (j == 0 && this.j.f(j) == null) {
                e(new w7b(this, q56Var, str, (byte) 10), j);
                return;
            }
            ((MediaBrowserService.Result) q56Var.b).sendResult(d(str));
        }
        j = 0;
        if (j == 0) {
        }
        ((MediaBrowserService.Result) q56Var.b).sendResult(d(str));
    }

    public final java.util.ArrayList d(java.lang.String r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bre.d(java.lang.String):java.util.ArrayList");
    }

    public final void e(Runnable runnable, long j) {
        bm6 bm6Var = this.l;
        ArrayList arrayList = (ArrayList) bm6Var.f(j);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        bm6Var.k(j, arrayList2);
        int i = this.c;
        wi7 c0 = wi7.c0(i);
        c0.a.b(new bb7(this, c0, j, i, (byte) 19));
    }

    public final void f() {
        int i = oia.O0;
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
