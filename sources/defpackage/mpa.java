package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class mpa implements Runnable {
    public final byte a;
    public Object b;

    public mpa(iad iadVar) {
        this.a = (byte) 22;
        Objects.requireNonNull(iadVar);
        this.b = iadVar;
    }

    private final void a() {
        whd whdVar = (whd) this.b;
        synchronized (whd.i) {
            if (!whdVar.d()) {
                return;
            }
            whdVar.f(15);
        }
    }

    @Override
    public final void run() {
        b9 b9Var;
        xz7 xz7Var;
        gf8 gf8Var;
        float f;
        long j;
        float f2;
        yud yudVar;
        lrd lrdVar;
        long j2 = 0;
        float f3 = 0.0f;
        lab labVar = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                System.currentTimeMillis();
                throw null;
            case 1:
                zxa zxaVar = (zxa) this.b;
                try {
                    yxa yxaVar = zxaVar.a;
                    if (yxaVar != null) {
                        yxaVar.g();
                        zxaVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 2:
                ((q4b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                u4b u4bVar = (u4b) this.b;
                int[][] iArr = u4bVar.f;
                int[][] iArr2 = u4bVar.e;
                long[][] jArr = u4bVar.d;
                long[][] jArr2 = u4bVar.c;
                RandomAccessFile randomAccessFile = u4bVar.r;
                bq5 bq5Var = u4bVar.s;
                if (Math.abs(currentTimeMillis - u4bVar.b) >= 2000) {
                    u4bVar.b = currentTimeMillis;
                    try {
                        bq5Var.b();
                        int i = 0;
                        while (true) {
                            int i2 = 7;
                            if (i < 3) {
                                int i3 = 0;
                                while (i3 < i2) {
                                    int[][] iArr3 = iArr2;
                                    bq5Var.write(u4bVar.k(jArr2[i][i3]), 0, 8);
                                    bq5Var.write(u4bVar.k(jArr[i][i3]), 0, 8);
                                    bq5Var.write(u4bVar.j(iArr3[i][i3]), 0, 4);
                                    bq5Var.write(u4bVar.j(iArr[i][i3]), 0, 4);
                                    i3++;
                                    i2 = i2;
                                    iArr2 = iArr3;
                                }
                                bq5Var.write(u4bVar.j(u4bVar.n[i]), 0, 4);
                                bq5Var.write(u4bVar.k(u4bVar.h[i]), 0, 8);
                                i++;
                                iArr2 = iArr2;
                            } else {
                                int[][] iArr4 = iArr2;
                                for (int i4 = 0; i4 < 3; i4++) {
                                    bq5Var.write(u4bVar.k(jArr2[i4][7]), 0, 8);
                                    bq5Var.write(u4bVar.k(jArr[i4][7]), 0, 8);
                                    bq5Var.write(u4bVar.j(iArr4[i4][7]), 0, 4);
                                    bq5Var.write(u4bVar.j(iArr[i4][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(bq5Var.a, 0, bq5Var.b);
                                randomAccessFile.getFD().sync();
                                return;
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    }
                } else {
                    return;
                }
            case 4:
                v5b v5bVar = (v5b) this.b;
                View view = v5bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                v5bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((bfb) this.b).M0 = false;
                return;
            case 6:
                v9b v9bVar = (v9b) this.b;
                v9bVar.b = false;
                v9bVar.invalidate();
                return;
            case 7:
                ((ThemeEditorView) this.b).a = false;
                try {
                    brb.k();
                    brb.n();
                    brb.p();
                    brb.j(false, false);
                    asb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 8:
                b0c b0cVar = (b0c) this.b;
                b0cVar.G.setVisibility(0);
                b0cVar.G.setAlpha(0.0f);
                b0cVar.G.animate().alpha(1.0f).start();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 10:
                uec uecVar = (uec) this.b;
                String str = uecVar.i2;
                if (str != null) {
                    if (uecVar.q2 >= 0) {
                        ConnectionsManager.getInstance(uecVar.a).cancelRequest(uecVar.q2, true);
                        uecVar.q2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    uecVar.q2 = ConnectionsManager.getInstance(uecVar.a).sendRequest(tL_contacts_search, new qs9(uecVar, (byte) 22));
                    return;
                }
                return;
            case 11:
                nic nicVar = (nic) this.b;
                if (nicVar.d && (xz7Var = nicVar.f) != null && xz7Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = nicVar.a.a;
                    mic micVar = photoViewer.G2;
                    if (micVar != null) {
                        j2 = micVar.S();
                    }
                    oab oabVar = nicVar.b;
                    if (oabVar != null && oabVar.o && !oabVar.h && !oabVar.e(oab.a(j2))) {
                        oabVar.f();
                    }
                    if (nicVar.g != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < nicVar.g.size()) {
                                lab labVar2 = (lab) nicVar.g.get(i5);
                                if (j2 >= labVar2.a && j2 < labVar2.b) {
                                    labVar = labVar2;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    z = (labVar == null || TextUtils.isEmpty(labVar.c)) ? false : false;
                    if (z) {
                        if (labVar != nicVar.h || !TextUtils.equals(labVar.c, nicVar.f.getText())) {
                            nicVar.h = labVar;
                            nicVar.f.setText(labVar.c);
                        }
                        nicVar.f.setSpokenWords(labVar.d);
                        nicVar.f.A(j2);
                    }
                    if (z != nicVar.i) {
                        nicVar.i = z;
                        nicVar.f.animate().cancel();
                        ViewPropertyAnimator animate = nicVar.f.animate();
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ViewPropertyAnimator alpha = animate.alpha(f);
                        if (z) {
                            j = 120;
                        } else {
                            j = 180;
                        }
                        alpha.setDuration(j).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - hm.L(8.0f);
                    uf8 uf8Var = photoViewer.i3;
                    if (uf8Var != null && uf8Var.getVisibility() == 0) {
                        height = hm.R1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    se8 se8Var = photoViewer.U1;
                    if (se8Var != null && photoViewer.a2 != null && se8Var.getVisibility() == 0 && (gf8Var = photoViewer.R1) != null && gf8Var.getVisibility() == 0) {
                        height = hm.R1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float L = (height - hm.L(8.0f)) - nicVar.f.getHeight();
                    if (nicVar.f.getTranslationY() != L) {
                        nicVar.f.setTranslationY(L);
                    }
                    nicVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 12:
                hlc hlcVar = (hlc) this.b;
                hlcVar.setScrollState(0);
                hlcVar.s();
                return;
            case 13:
                wlc wlcVar = (wlc) this.b;
                if (wlcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + wlcVar.g0;
                    wlcVar.g0 = f4;
                    wlcVar.setAnimationIdicatorProgress(wlcVar.b0.getInterpolation(f4));
                    float f5 = wlcVar.g0;
                    if (f5 > 1.0f) {
                        wlcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        hm.c3(wlcVar.j0);
                        return;
                    }
                    wlcVar.K = false;
                    wlcVar.setEnabled(true);
                    vlc vlcVar = wlcVar.E;
                    if (vlcVar != null) {
                        vlcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ioc iocVar = (ioc) this.b;
                sa1 sa1Var = iocVar.b;
                if (sa1Var != null) {
                    sa1Var.b();
                }
                long c = ma1.c();
                boolean a = sa1.a(VoIPService.getSharedInstance());
                if (c != iocVar.c || a != iocVar.d) {
                    iocVar.c = c;
                    iocVar.d = a;
                    xg8 xg8Var = iocVar.a;
                    if (xg8Var != null) {
                        xg8Var.e();
                    }
                }
                hm.d3(this, 500L);
                return;
            case 15:
                ytc ytcVar = (ytc) this.b;
                if (ytcVar.a != null && ytcVar.e != null) {
                    ytcVar.a1();
                    if (ytcVar.s) {
                        ytcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                euc eucVar = (euc) this.b;
                nuc nucVar = eucVar.H;
                if (eucVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (nucVar.a) {
                        long j3 = nucVar.j;
                        if (j3 == 0) {
                            nucVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            nucVar.j = nanoTime;
                            if (nucVar.i - nucVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = nucVar.d;
                                nucVar.d = te4.A(nucVar.b, f6, exp, f6);
                                float f7 = nucVar.e;
                                nucVar.e = te4.A(nucVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (nucVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, nucVar.b - nucVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    eucVar.L = f2;
                    if (nucVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, nucVar.c - nucVar.e));
                    }
                    float c2 = euc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = eucVar.M;
                    float A = te4.A(eucVar.L, f8, 1.0f, f8);
                    eucVar.M = A;
                    float f9 = eucVar.N;
                    float A2 = te4.A(c2, f9, 1.0f, f9);
                    eucVar.N = A2;
                    float f10 = eucVar.f0;
                    eucVar.b((A * f10) + eucVar.O + eucVar.e0, (A2 * f10) + eucVar.P);
                    eucVar.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                q2d q2dVar = (q2d) this.b;
                s67 s67Var = q2dVar.n;
                if (s67Var != null && q2dVar.getParentActivity() != null && q2dVar.s != null) {
                    ye7.t1(q2d.Z(q2dVar)).Q4(6, 0, s67.B0(s67Var.k), 0L, null);
                    hm.d3(q2dVar.s, 25000L);
                    return;
                }
                return;
            case 18:
                if (r3d.h.remove(this)) {
                    hm.r(this);
                    ((hn1) this.b).run();
                    return;
                }
                return;
            case 19:
                j9d j9dVar = (j9d) this.b;
                b25 b25Var = j9dVar.d;
                Context context = j9dVar.c;
                b25Var.getClass();
                if (!u25.a.getAndSet(true)) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(10436);
                            return;
                        }
                        return;
                    } catch (SecurityException e3) {
                        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e3);
                        return;
                    }
                }
                return;
            case 20:
                ((u9d) this.b).a();
                return;
            case 21:
                w15 w15Var = ((u9d) ((dr8) this.b).b).b;
                w15Var.d(w15Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 22:
                ((iad) this.b).k.b(new cu2(4, null, null));
                return;
            case 23:
                return;
            case 24:
                kbd kbdVar = (kbd) this.b;
                ReentrantLock reentrantLock = kbdVar.o;
                reentrantLock.lock();
                try {
                    kbdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 25:
                trc trcVar = (trc) this.b;
                synchronized (trcVar.a) {
                    if (trcVar.b()) {
                        Log.e("WakeLock", String.valueOf(trcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        trcVar.d();
                        if (trcVar.b()) {
                            trcVar.c = 1;
                            trcVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 26:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                wkd wkdVar = (wkd) this.b;
                vi0 vi0Var = wkdVar.d;
                vi0Var.k(0);
                gj0 gj0Var = qrd.i;
                vi0Var.j(24, gj0Var);
                wkdVar.c(gj0Var);
                return;
            default:
                twd twdVar = (twd) this.b;
                if (twdVar != null && (yudVar = twdVar.n) != null) {
                    this.b = null;
                    if (yudVar.isDone()) {
                        Object obj = twdVar.a;
                        if (obj == null) {
                            if (yudVar.isDone()) {
                                if (asd.h.f(twdVar, null, twd.h(yudVar))) {
                                    twd.j(twdVar);
                                    return;
                                }
                                return;
                            }
                            jrd jrdVar = new jrd(twdVar, yudVar);
                            if (asd.h.f(twdVar, null, jrdVar)) {
                                try {
                                    yudVar.c(jrdVar, atd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        lrdVar = new lrd(th);
                                    } catch (Error | Exception unused2) {
                                        lrdVar = lrd.b;
                                    }
                                    asd.h.f(twdVar, jrdVar, lrdVar);
                                    return;
                                }
                            }
                            obj = twdVar.a;
                        }
                        if (obj instanceof ird) {
                            yudVar.cancel(((ird) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = twdVar.r;
                        twdVar.r = null;
                        String str2 = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str2 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (asd.h.f(twdVar, null, new lrd(new TimeoutException(str2 + ": " + yudVar.toString())))) {
                            twd.j(twdVar);
                        }
                        return;
                    } finally {
                        yudVar.cancel(true);
                    }
                }
                return;
        }
    }

    public mpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mpa(fbd fbdVar, ee eeVar) {
        this.a = (byte) 23;
        this.b = eeVar;
    }
}
