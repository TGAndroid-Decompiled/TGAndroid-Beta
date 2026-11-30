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
import java.util.List;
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
public final class pxa implements Runnable {
    public final byte a;
    public Object b;

    public pxa(w9d w9dVar) {
        this.a = (byte) 21;
        Objects.requireNonNull(w9dVar);
        this.b = w9dVar;
    }

    private final void a() {
        khd khdVar = (khd) this.b;
        synchronized (khd.i) {
            if (!khdVar.d()) {
                return;
            }
            khdVar.f(15);
        }
    }

    @Override
    public final void run() {
        b9 b9Var;
        lz7 lz7Var;
        we8 we8Var;
        float f;
        long j;
        float f2;
        mud mudVar;
        zqd zqdVar;
        long j2 = 0;
        float f3 = 0.0f;
        dab dabVar = null;
        boolean z = true;
        switch (this.a) {
            case 0:
                sxa sxaVar = (sxa) this.b;
                try {
                    rxa rxaVar = sxaVar.a;
                    if (rxaVar != null) {
                        rxaVar.g();
                        sxaVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 1:
                ((k4b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                long currentTimeMillis = System.currentTimeMillis();
                o4b o4bVar = (o4b) this.b;
                int[][] iArr = o4bVar.f;
                int[][] iArr2 = o4bVar.e;
                long[][] jArr = o4bVar.d;
                long[][] jArr2 = o4bVar.c;
                RandomAccessFile randomAccessFile = o4bVar.r;
                fp5 fp5Var = o4bVar.s;
                if (Math.abs(currentTimeMillis - o4bVar.b) >= 2000) {
                    o4bVar.b = currentTimeMillis;
                    try {
                        fp5Var.b();
                        int i = 0;
                        while (true) {
                            int i2 = 7;
                            if (i < 3) {
                                int i3 = 0;
                                while (i3 < i2) {
                                    int[][] iArr3 = iArr2;
                                    fp5Var.write(o4bVar.k(jArr2[i][i3]), 0, 8);
                                    fp5Var.write(o4bVar.k(jArr[i][i3]), 0, 8);
                                    fp5Var.write(o4bVar.j(iArr3[i][i3]), 0, 4);
                                    fp5Var.write(o4bVar.j(iArr[i][i3]), 0, 4);
                                    i3++;
                                    i2 = i2;
                                    iArr2 = iArr3;
                                }
                                fp5Var.write(o4bVar.j(o4bVar.n[i]), 0, 4);
                                fp5Var.write(o4bVar.k(o4bVar.h[i]), 0, 8);
                                i++;
                                iArr2 = iArr2;
                            } else {
                                int[][] iArr4 = iArr2;
                                for (int i4 = 0; i4 < 3; i4++) {
                                    fp5Var.write(o4bVar.k(jArr2[i4][7]), 0, 8);
                                    fp5Var.write(o4bVar.k(jArr[i4][7]), 0, 8);
                                    fp5Var.write(o4bVar.j(iArr4[i4][7]), 0, 4);
                                    fp5Var.write(o4bVar.j(iArr[i4][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(fp5Var.a, 0, fp5Var.b);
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
            case 3:
                o5b o5bVar = (o5b) this.b;
                View view = o5bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                o5bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 4:
                ((seb) this.b).M0 = false;
                return;
            case 5:
                n9b n9bVar = (n9b) this.b;
                n9bVar.b = false;
                n9bVar.invalidate();
                return;
            case 6:
                ((ThemeEditorView) this.b).a = false;
                try {
                    pqb.k();
                    pqb.n();
                    pqb.p();
                    pqb.j(false, false);
                    nrb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 7:
                rzb rzbVar = (rzb) this.b;
                rzbVar.G.setVisibility(0);
                rzbVar.G.setAlpha(0.0f);
                rzbVar.G.animate().alpha(1.0f).start();
                return;
            case 8:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 9:
                jec jecVar = (jec) this.b;
                String str = jecVar.i2;
                if (str != null) {
                    if (jecVar.q2 >= 0) {
                        ConnectionsManager.getInstance(jecVar.a).cancelRequest(jecVar.q2, true);
                        jecVar.q2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    jecVar.q2 = ConnectionsManager.getInstance(jecVar.a).sendRequest(tL_contacts_search, new is9(jecVar, (byte) 22));
                    return;
                }
                return;
            case 10:
                cic cicVar = (cic) this.b;
                if (cicVar.d && (lz7Var = cicVar.f) != null && lz7Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = cicVar.a.a;
                    bic bicVar = photoViewer.G2;
                    if (bicVar != null) {
                        j2 = bicVar.S();
                    }
                    gab gabVar = cicVar.b;
                    if (gabVar != null && gabVar.o && !gabVar.h && !gabVar.e(gab.a(j2))) {
                        gabVar.f();
                    }
                    if (cicVar.g != null) {
                        int i5 = 0;
                        while (true) {
                            if (i5 < cicVar.g.size()) {
                                dab dabVar2 = (dab) cicVar.g.get(i5);
                                if (j2 >= dabVar2.a && j2 < dabVar2.b) {
                                    dabVar = dabVar2;
                                } else {
                                    i5++;
                                }
                            }
                        }
                    }
                    z = (dabVar == null || TextUtils.isEmpty(dabVar.c)) ? false : false;
                    if (z) {
                        if (dabVar != cicVar.h || !TextUtils.equals(dabVar.c, cicVar.f.getText())) {
                            cicVar.h = dabVar;
                            cicVar.f.setText(dabVar.c);
                        }
                        cicVar.f.setSpokenWords(dabVar.d);
                        cicVar.f.A(j2);
                    }
                    if (z != cicVar.i) {
                        cicVar.i = z;
                        cicVar.f.animate().cancel();
                        ViewPropertyAnimator animate = cicVar.f.animate();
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - gl.M(8.0f);
                    kf8 kf8Var = photoViewer.i3;
                    if (kf8Var != null && kf8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    ie8 ie8Var = photoViewer.U1;
                    if (ie8Var != null && photoViewer.a2 != null && ie8Var.getVisibility() == 0 && (we8Var = photoViewer.R1) != null && we8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - gl.M(8.0f)) - cicVar.f.getHeight();
                    if (cicVar.f.getTranslationY() != M) {
                        cicVar.f.setTranslationY(M);
                    }
                    cicVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 11:
                wkc wkcVar = (wkc) this.b;
                wkcVar.setScrollState(0);
                wkcVar.s();
                return;
            case 12:
                llc llcVar = (llc) this.b;
                if (llcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + llcVar.g0;
                    llcVar.g0 = f4;
                    llcVar.setAnimationIdicatorProgress(llcVar.b0.getInterpolation(f4));
                    float f5 = llcVar.g0;
                    if (f5 > 1.0f) {
                        llcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        gl.d3(llcVar.j0);
                        return;
                    }
                    llcVar.K = false;
                    llcVar.setEnabled(true);
                    klc klcVar = llcVar.E;
                    if (klcVar != null) {
                        klcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                xnc xncVar = (xnc) this.b;
                s91 s91Var = xncVar.b;
                if (s91Var != null) {
                    s91Var.b();
                }
                long c = m91.c();
                boolean a = s91.a(VoIPService.getSharedInstance());
                if (c != xncVar.c || a != xncVar.d) {
                    xncVar.c = c;
                    xncVar.d = a;
                    og8 og8Var = xncVar.a;
                    if (og8Var != null) {
                        og8Var.e();
                    }
                }
                gl.e3(this, 500L);
                return;
            case 14:
                otc otcVar = (otc) this.b;
                if (otcVar.a != null && otcVar.e != null) {
                    otcVar.Z0();
                    if (otcVar.s) {
                        otcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                utc utcVar = (utc) this.b;
                duc ducVar = utcVar.H;
                if (utcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (ducVar.a) {
                        long j3 = ducVar.j;
                        if (j3 == 0) {
                            ducVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            ducVar.j = nanoTime;
                            if (ducVar.i - ducVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = ducVar.d;
                                ducVar.d = me4.A(ducVar.b, f6, exp, f6);
                                float f7 = ducVar.e;
                                ducVar.e = me4.A(ducVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (ducVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, ducVar.b - ducVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    utcVar.L = f2;
                    if (ducVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, ducVar.c - ducVar.e));
                    }
                    float c2 = utc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = utcVar.M;
                    float A = me4.A(utcVar.L, f8, 1.0f, f8);
                    utcVar.M = A;
                    float f9 = utcVar.N;
                    float A2 = me4.A(c2, f9, 1.0f, f9);
                    utcVar.N = A2;
                    float f10 = utcVar.f0;
                    utcVar.b((A * f10) + utcVar.O + utcVar.e0, (A2 * f10) + utcVar.P);
                    utcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                g2d g2dVar = (g2d) this.b;
                y57 y57Var = g2dVar.n;
                if (y57Var != null && g2dVar.getParentActivity() != null && g2dVar.s != null) {
                    ce7.s1(g2d.X(g2dVar)).P4(6, 0, y57.B0(y57Var.k), 0L, null);
                    gl.e3(g2dVar.s, 25000L);
                    return;
                }
                return;
            case 17:
                if (h3d.h.remove(this)) {
                    gl.r(this);
                    ((jm1) this.b).run();
                    return;
                }
                return;
            case 18:
                x8d x8dVar = (x8d) this.b;
                g15 g15Var = x8dVar.d;
                Context context = x8dVar.c;
                g15Var.getClass();
                if (!z15.a.getAndSet(true)) {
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
            case 19:
                ((i9d) this.b).a();
                return;
            case 20:
                a15 a15Var = ((i9d) ((gh9) this.b).b).b;
                a15Var.d(a15Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 21:
                ((w9d) this.b).k.b(new ft2(4, null, null));
                return;
            case 22:
                return;
            case 23:
                yad yadVar = (yad) this.b;
                ReentrantLock reentrantLock = yadVar.o;
                reentrantLock.lock();
                try {
                    yadVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 24:
                jrc jrcVar = (jrc) this.b;
                synchronized (jrcVar.a) {
                    if (jrcVar.b()) {
                        Log.e("WakeLock", String.valueOf(jrcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        jrcVar.d();
                        if (jrcVar.b()) {
                            jrcVar.c = 1;
                            jrcVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 25:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                kkd kkdVar = (kkd) this.b;
                vh0 vh0Var = kkdVar.d;
                vh0Var.k(0);
                gi0 gi0Var = erd.i;
                vh0Var.j(24, gi0Var);
                kkdVar.c(gi0Var);
                return;
            case 28:
                gwd gwdVar = (gwd) this.b;
                if (gwdVar != null && (mudVar = gwdVar.n) != null) {
                    this.b = null;
                    if (mudVar.isDone()) {
                        Object obj = gwdVar.a;
                        if (obj == null) {
                            if (mudVar.isDone()) {
                                if (ord.h.f(gwdVar, null, gwd.h(mudVar))) {
                                    gwd.j(gwdVar);
                                    return;
                                }
                                return;
                            }
                            xqd xqdVar = new xqd(gwdVar, mudVar);
                            if (ord.h.f(gwdVar, null, xqdVar)) {
                                try {
                                    mudVar.c(xqdVar, osd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        zqdVar = new zqd(th);
                                    } catch (Error | Exception unused2) {
                                        zqdVar = zqd.b;
                                    }
                                    ord.h.f(gwdVar, xqdVar, zqdVar);
                                    return;
                                }
                            }
                            obj = gwdVar.a;
                        }
                        if (obj instanceof wqd) {
                            mudVar.cancel(((wqd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = gwdVar.r;
                        gwdVar.r = null;
                        String str2 = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str2 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (ord.h.f(gwdVar, null, new zqd(new TimeoutException(str2 + ": " + mudVar.toString())))) {
                            gwd.j(gwdVar);
                        }
                        return;
                    } finally {
                        mudVar.cancel(true);
                    }
                }
                return;
            default:
                List list = ((bwd) this.b).e;
                if (list != null) {
                    list.isEmpty();
                }
                throw null;
        }
    }

    public pxa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pxa(tad tadVar, dd ddVar) {
        this.a = (byte) 22;
        this.b = ddVar;
    }
}
