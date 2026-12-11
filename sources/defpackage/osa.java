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
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class osa implements Runnable {
    public final byte a;
    public Object b;

    public osa(xfd xfdVar) {
        this.a = (byte) 22;
        Objects.requireNonNull(xfdVar);
        this.b = xfdVar;
    }

    private final void a() {
        mnd mndVar = (mnd) this.b;
        synchronized (mnd.i) {
            if (!mndVar.d()) {
                return;
            }
            mndVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        d9 d9Var;
        y48 y48Var;
        lk8 lk8Var;
        float f;
        long j;
        float f2;
        n0e n0eVar;
        bxd bxdVar;
        long j2 = 0;
        float f3 = 0.0f;
        wfb wfbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                psa psaVar = shutterButton.e;
                if (psaVar != null) {
                    final w62 w62Var = (w62) psaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
                    b32 b32Var = chatAttachAlertPhotoLayout.d;
                    g72 g72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = b32Var.Z1;
                    e eVar = b32Var.k1;
                    if ((b == 2 || (eVar instanceof hw1)) && !chatAttachAlertPhotoLayout.E0 && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !b32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                gwb.x(null, 2131749285, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(am.M(30.0f)).setDuration(150L).setInterpolator(r63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-am.M(30.0f)).setDuration(150L);
                                r63 r63Var = r63.f;
                                duration.setInterpolator(r63Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                                e eVar2 = b32Var.k1;
                                if ((eVar2 instanceof hw1) && ((hw1) eVar2).z()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                w62Var.a = am.t0(z);
                                am.U3(g72Var, true);
                                g72Var.setText(am.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        w62 w62Var2 = w62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(am.h0(i2, true, false));
                                                    am.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                am.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                am.g2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = w62Var.a;
                                if (b32Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new bf1(w62Var, (byte) 17), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        w62 w62Var2 = w62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = w62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(am.h0(i2, true, false));
                                                    am.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                am.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(qsa.b);
                                chatAttachAlertPhotoLayout.e0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                k3b k3bVar = (k3b) this.b;
                try {
                    j3b j3bVar = k3bVar.a;
                    if (j3bVar != null) {
                        j3bVar.g();
                        k3bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 2:
                ((cab) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                gab gabVar = (gab) this.b;
                int[][] iArr = gabVar.f;
                int[][] iArr2 = gabVar.e;
                long[][] jArr = gabVar.d;
                long[][] jArr2 = gabVar.c;
                RandomAccessFile randomAccessFile = gabVar.r;
                st5 st5Var = gabVar.s;
                if (Math.abs(currentTimeMillis - gabVar.b) >= 2000) {
                    gabVar.b = currentTimeMillis;
                    try {
                        st5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    st5Var.write(gabVar.k(jArr2[i2][i4]), 0, 8);
                                    st5Var.write(gabVar.k(jArr[i2][i4]), 0, 8);
                                    st5Var.write(gabVar.j(iArr2[i2][i4]), 0, 4);
                                    st5Var.write(gabVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                st5Var.write(gabVar.j(gabVar.n[i2]), 0, 4);
                                st5Var.write(gabVar.k(gabVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    st5Var.write(gabVar.k(jArr2[i5][7]), 0, 8);
                                    st5Var.write(gabVar.k(jArr[i5][7]), 0, 8);
                                    st5Var.write(gabVar.j(iArr2[i5][7]), 0, 4);
                                    st5Var.write(gabVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(st5Var.a, 0, st5Var.b);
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
                gbb gbbVar = (gbb) this.b;
                View view = gbbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                gbbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((kkb) this.b).M0 = false;
                return;
            case 6:
                hfb hfbVar = (hfb) this.b;
                hfbVar.b = false;
                hfbVar.invalidate();
                return;
            case 7:
                ((ThemeEditorView) this.b).a = false;
                try {
                    jwb.k();
                    jwb.n();
                    jwb.p();
                    jwb.j(false, false);
                    hxb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 8:
                j5c j5cVar = (j5c) this.b;
                j5cVar.G.setVisibility(0);
                j5cVar.G.setAlpha(0.0f);
                j5cVar.G.animate().alpha(1.0f).start();
                return;
            case 9:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (d9Var = actionMenuView.K) != null) {
                    d9Var.l();
                    return;
                }
                return;
            case 10:
                yjc yjcVar = (yjc) this.b;
                String str = yjcVar.e2;
                if (str != null) {
                    if (yjcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(yjcVar.a).cancelRequest(yjcVar.m2, true);
                        yjcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    yjcVar.m2 = ConnectionsManager.getInstance(yjcVar.a).sendRequest(tL_contacts_search, new lu9(yjcVar, (byte) 23));
                    return;
                }
                return;
            case 11:
                unc uncVar = (unc) this.b;
                if (uncVar.d && (y48Var = uncVar.f) != null && y48Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = uncVar.a.a;
                    tnc tncVar = photoViewer.G2;
                    if (tncVar != null) {
                        j2 = tncVar.S();
                    }
                    zfb zfbVar = uncVar.b;
                    if (zfbVar != null && zfbVar.o && !zfbVar.h && !zfbVar.e(zfb.a(j2))) {
                        zfbVar.f();
                    }
                    if (uncVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < uncVar.g.size()) {
                                wfb wfbVar2 = (wfb) uncVar.g.get(i6);
                                if (j2 >= wfbVar2.a && j2 < wfbVar2.b) {
                                    wfbVar = wfbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (wfbVar == null || TextUtils.isEmpty(wfbVar.c)) ? false : false;
                    if (z3) {
                        if (wfbVar != uncVar.h || !TextUtils.equals(wfbVar.c, uncVar.f.getText())) {
                            uncVar.h = wfbVar;
                            uncVar.f.setText(wfbVar.c);
                        }
                        uncVar.f.setSpokenWords(wfbVar.d);
                        uncVar.f.B(j2);
                    }
                    if (z3 != uncVar.i) {
                        uncVar.i = z3;
                        uncVar.f.animate().cancel();
                        ViewPropertyAnimator animate = uncVar.f.animate();
                        if (z3) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        ViewPropertyAnimator alpha = animate.alpha(f);
                        if (z3) {
                            j = 120;
                        } else {
                            j = 180;
                        }
                        alpha.setDuration(j).start();
                    }
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - am.M(8.0f);
                    al8 al8Var = photoViewer.i3;
                    if (al8Var != null && al8Var.getVisibility() == 0) {
                        height = am.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    wj8 wj8Var = photoViewer.U1;
                    if (wj8Var != null && photoViewer.a2 != null && wj8Var.getVisibility() == 0 && (lk8Var = photoViewer.R1) != null && lk8Var.getVisibility() == 0) {
                        height = am.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - am.M(8.0f)) - uncVar.f.getHeight();
                    if (uncVar.f.getTranslationY() != M) {
                        uncVar.f.setTranslationY(M);
                    }
                    uncVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 12:
                mqc mqcVar = (mqc) this.b;
                mqcVar.setScrollState(0);
                mqcVar.s();
                return;
            case 13:
                brc brcVar = (brc) this.b;
                if (brcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + brcVar.g0;
                    brcVar.g0 = f4;
                    brcVar.setAnimationIdicatorProgress(brcVar.b0.getInterpolation(f4));
                    float f5 = brcVar.g0;
                    if (f5 > 1.0f) {
                        brcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        am.f3(brcVar.j0);
                        return;
                    }
                    brcVar.K = false;
                    brcVar.setEnabled(true);
                    arc arcVar = brcVar.E;
                    if (arcVar != null) {
                        arcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ntc ntcVar = (ntc) this.b;
                bb1 bb1Var = ntcVar.b;
                if (bb1Var != null) {
                    bb1Var.b();
                }
                long c = va1.c();
                boolean a = bb1.a(VoIPService.getSharedInstance());
                if (c != ntcVar.c || a != ntcVar.d) {
                    ntcVar.c = c;
                    ntcVar.d = a;
                    dm8 dm8Var = ntcVar.a;
                    if (dm8Var != null) {
                        dm8Var.e();
                    }
                }
                am.g3(this, 500L);
                return;
            case 15:
                hzc hzcVar = (hzc) this.b;
                if (hzcVar.a != null && hzcVar.e != null) {
                    hzcVar.f1();
                    if (hzcVar.s) {
                        hzcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                nzc nzcVar = (nzc) this.b;
                wzc wzcVar = nzcVar.H;
                if (nzcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (wzcVar.a) {
                        long j3 = wzcVar.j;
                        if (j3 == 0) {
                            wzcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            wzcVar.j = nanoTime;
                            if (wzcVar.i - wzcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = wzcVar.d;
                                wzcVar.d = ah4.A(wzcVar.b, f6, exp, f6);
                                float f7 = wzcVar.e;
                                wzcVar.e = ah4.A(wzcVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (wzcVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, wzcVar.b - wzcVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    nzcVar.L = f2;
                    if (wzcVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, wzcVar.c - wzcVar.e));
                    }
                    float c2 = nzc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = nzcVar.M;
                    float A = ah4.A(nzcVar.L, f8, 1.0f, f8);
                    nzcVar.M = A;
                    float f9 = nzcVar.N;
                    float A2 = ah4.A(c2, f9, 1.0f, f9);
                    nzcVar.N = A2;
                    float f10 = nzcVar.f0;
                    nzcVar.b((A * f10) + nzcVar.O + nzcVar.e0, (A2 * f10) + nzcVar.P);
                    nzcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                h8d h8dVar = (h8d) this.b;
                ca7 ca7Var = h8dVar.n;
                if (ca7Var != null && h8dVar.getParentActivity() != null && h8dVar.s != null) {
                    li7.s1(h8d.a0(h8dVar)).Q4(6, 0, ca7.B0(ca7Var.k), 0L, null);
                    am.g3(h8dVar.s, 25000L);
                    return;
                }
                return;
            case 18:
                if (j9d.h.remove(this)) {
                    am.r(this);
                    ((pn1) this.b).run();
                    return;
                }
                return;
            case 19:
                yed yedVar = (yed) this.b;
                m55 m55Var = yedVar.d;
                Context context = yedVar.c;
                m55Var.getClass();
                if (!f65.a.getAndSet(true)) {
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
                ((jfd) this.b).a();
                return;
            case 21:
                h55 h55Var = ((jfd) ((q79) this.b).b).b;
                h55Var.d(h55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 22:
                ((xfd) this.b).k.b(new av2(4, null, null));
                return;
            case 23:
                return;
            case 24:
                zgd zgdVar = (zgd) this.b;
                ReentrantLock reentrantLock = zgdVar.o;
                reentrantLock.lock();
                try {
                    zgdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 25:
                axc axcVar = (axc) this.b;
                synchronized (axcVar.a) {
                    if (axcVar.b()) {
                        Log.e("WakeLock", String.valueOf(axcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        axcVar.d();
                        if (axcVar.b()) {
                            axcVar.c = 1;
                            axcVar.e();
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
                mqd mqdVar = (mqd) this.b;
                ej0 ej0Var = mqdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = gxd.i;
                ej0Var.j(24, mqdVar.d, qj0Var);
                mqdVar.c(qj0Var);
                return;
            default:
                i2e i2eVar = (i2e) this.b;
                if (i2eVar != null && (n0eVar = i2eVar.n) != null) {
                    this.b = null;
                    if (n0eVar.isDone()) {
                        Object obj = i2eVar.a;
                        if (obj == null) {
                            if (n0eVar.isDone()) {
                                if (qxd.h.f(i2eVar, null, i2e.h(n0eVar))) {
                                    i2e.j(i2eVar);
                                    return;
                                }
                                return;
                            }
                            zwd zwdVar = new zwd(i2eVar, n0eVar);
                            if (qxd.h.f(i2eVar, null, zwdVar)) {
                                try {
                                    n0eVar.c(zwdVar, qyd.a);
                                    return;
                                } catch (Throwable th) {
                                    try {
                                        bxdVar = new bxd(th);
                                    } catch (Error | Exception unused2) {
                                        bxdVar = bxd.b;
                                    }
                                    qxd.h.f(i2eVar, zwdVar, bxdVar);
                                    return;
                                }
                            }
                            obj = i2eVar.a;
                        }
                        if (obj instanceof ywd) {
                            n0eVar.cancel(((ywd) obj).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = i2eVar.r;
                        i2eVar.r = null;
                        String str2 = "Timed out";
                        if (scheduledFuture != null) {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                str2 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                            }
                        }
                        if (qxd.h.f(i2eVar, null, new bxd(new TimeoutException(str2 + ": " + n0eVar.toString())))) {
                            i2e.j(i2eVar);
                        }
                        return;
                    } finally {
                        n0eVar.cancel(true);
                    }
                }
                return;
        }
    }

    public osa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public osa() {
        this.a = (byte) 29;
    }

    public osa(ugd ugdVar, pd pdVar) {
        this.a = (byte) 23;
        this.b = pdVar;
    }
}
