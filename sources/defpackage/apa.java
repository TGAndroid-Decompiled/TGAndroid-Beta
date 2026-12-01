package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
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
public final class apa implements Runnable {
    public final byte a;
    public final Object b;

    public apa(scd scdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(scdVar);
        this.b = scdVar;
    }

    private final void a() {
        ytc ytcVar = (ytc) this.b;
        synchronized (ytcVar.a) {
            if (!ytcVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(ytcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            ytcVar.d();
            if (!ytcVar.b()) {
                return;
            }
            ytcVar.c = 1;
            ytcVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        b9 b9Var;
        x18 x18Var;
        jh8 jh8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        pcb pcbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                bpa bpaVar = (bpa) this.b;
                RectF rectF = bpaVar.s;
                bpaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(bpaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                rpa rpaVar = shutterButton.e;
                if (rpaVar != null) {
                    final d62 d62Var = (d62) rpaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d62Var.e;
                    j22 j22Var = chatAttachAlertPhotoLayout.d;
                    n62 n62Var = chatAttachAlertPhotoLayout.g0;
                    byte b = j22Var.Z1;
                    e eVar = j22Var.k1;
                    if ((b == 2 || (eVar instanceof ov1)) && !chatAttachAlertPhotoLayout.E0 && !j22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !j22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                psb.y(null, 2131749301, new p31(chatAttachAlertPhotoLayout.e0, d62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(gl.M(30.0f)).setDuration(150L).setInterpolator(q53.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-gl.M(30.0f)).setDuration(150L);
                                q53 q53Var = q53.f;
                                duration.setInterpolator(q53Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                                e eVar2 = j22Var.k1;
                                if ((eVar2 instanceof ov1) && ((ov1) eVar2).y()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                d62Var.a = gl.t0(z);
                                gl.S3(n62Var, true);
                                n62Var.setText(gl.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        d62 d62Var2 = d62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(gl.h0(i2, true, false));
                                                    gl.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                gl.e3(d62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                gl.e2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = d62Var.a;
                                if (j22Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new fe1(d62Var, (byte) 17), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        d62 d62Var2 = d62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = d62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(gl.h0(i2, true, false));
                                                    gl.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                gl.e3(d62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(spa.b);
                                chatAttachAlertPhotoLayout.e0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 2:
                System.currentTimeMillis();
                throw null;
            case 3:
                e0b e0bVar = (e0b) this.b;
                try {
                    d0b d0bVar = e0bVar.a;
                    if (d0bVar != null) {
                        d0bVar.g();
                        e0bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 4:
                ((w6b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                a7b a7bVar = (a7b) this.b;
                int[][] iArr = a7bVar.f;
                int[][] iArr2 = a7bVar.e;
                long[][] jArr = a7bVar.d;
                long[][] jArr2 = a7bVar.c;
                RandomAccessFile randomAccessFile = a7bVar.r;
                fr5 fr5Var = a7bVar.s;
                if (Math.abs(currentTimeMillis - a7bVar.b) >= 2000) {
                    a7bVar.b = currentTimeMillis;
                    try {
                        fr5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    fr5Var.write(a7bVar.k(jArr2[i2][i4]), 0, 8);
                                    fr5Var.write(a7bVar.k(jArr[i2][i4]), 0, 8);
                                    fr5Var.write(a7bVar.j(iArr2[i2][i4]), 0, 4);
                                    fr5Var.write(a7bVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                fr5Var.write(a7bVar.j(a7bVar.n[i2]), 0, 4);
                                fr5Var.write(a7bVar.k(a7bVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    fr5Var.write(a7bVar.k(jArr2[i5][7]), 0, 8);
                                    fr5Var.write(a7bVar.k(jArr[i5][7]), 0, 8);
                                    fr5Var.write(a7bVar.j(iArr2[i5][7]), 0, 4);
                                    fr5Var.write(a7bVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(fr5Var.a, 0, fr5Var.b);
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
            case 6:
                a8b a8bVar = (a8b) this.b;
                View view = a8bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                a8bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((ehb) this.b).M0 = false;
                return;
            case 8:
                acb acbVar = (acb) this.b;
                acbVar.b = false;
                acbVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    etb.k();
                    etb.n();
                    etb.p();
                    etb.j(false, false);
                    cub.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 10:
                h2c h2cVar = (h2c) this.b;
                h2cVar.G.setVisibility(0);
                h2cVar.G.setAlpha(0.0f);
                h2cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 12:
                ygc ygcVar = (ygc) this.b;
                String str = ygcVar.e2;
                if (str != null) {
                    if (ygcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(ygcVar.a).cancelRequest(ygcVar.m2, true);
                        ygcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    ygcVar.m2 = ConnectionsManager.getInstance(ygcVar.a).sendRequest(tL_contacts_search, new su9(ygcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                skc skcVar = (skc) this.b;
                if (skcVar.d && (x18Var = skcVar.f) != null && x18Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = skcVar.a.a;
                    rkc rkcVar = photoViewer.G2;
                    if (rkcVar != null) {
                        j2 = rkcVar.S();
                    }
                    scb scbVar = skcVar.b;
                    if (scbVar != null && scbVar.o && !scbVar.h && !scbVar.e(scb.a(j2))) {
                        scbVar.f();
                    }
                    if (skcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < skcVar.g.size()) {
                                pcb pcbVar2 = (pcb) skcVar.g.get(i6);
                                if (j2 >= pcbVar2.a && j2 < pcbVar2.b) {
                                    pcbVar = pcbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (pcbVar == null || TextUtils.isEmpty(pcbVar.c)) ? false : false;
                    if (z3) {
                        if (pcbVar != skcVar.h || !TextUtils.equals(pcbVar.c, skcVar.f.getText())) {
                            skcVar.h = pcbVar;
                            skcVar.f.setText(pcbVar.c);
                        }
                        skcVar.f.setSpokenWords(pcbVar.d);
                        skcVar.f.A(j2);
                    }
                    if (z3 != skcVar.i) {
                        skcVar.i = z3;
                        skcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = skcVar.f.animate();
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - gl.M(8.0f);
                    xh8 xh8Var = photoViewer.i3;
                    if (xh8Var != null && xh8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    vg8 vg8Var = photoViewer.U1;
                    if (vg8Var != null && photoViewer.a2 != null && vg8Var.getVisibility() == 0 && (jh8Var = photoViewer.R1) != null && jh8Var.getVisibility() == 0) {
                        height = gl.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - gl.M(8.0f)) - skcVar.f.getHeight();
                    if (skcVar.f.getTranslationY() != M) {
                        skcVar.f.setTranslationY(M);
                    }
                    skcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                lnc lncVar = (lnc) this.b;
                lncVar.setScrollState(0);
                lncVar.s();
                return;
            case 15:
                aoc aocVar = (aoc) this.b;
                if (aocVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + aocVar.g0;
                    aocVar.g0 = f4;
                    aocVar.setAnimationIdicatorProgress(aocVar.b0.getInterpolation(f4));
                    float f5 = aocVar.g0;
                    if (f5 > 1.0f) {
                        aocVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        gl.d3(aocVar.j0);
                        return;
                    }
                    aocVar.K = false;
                    aocVar.setEnabled(true);
                    znc zncVar = aocVar.E;
                    if (zncVar != null) {
                        zncVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                nqc nqcVar = (nqc) this.b;
                ea1 ea1Var = nqcVar.b;
                if (ea1Var != null) {
                    ea1Var.b();
                }
                long c = y91.c();
                boolean a = ea1.a(VoIPService.getSharedInstance());
                if (c != nqcVar.c || a != nqcVar.d) {
                    nqcVar.c = c;
                    nqcVar.d = a;
                    cj8 cj8Var = nqcVar.a;
                    if (cj8Var != null) {
                        cj8Var.e();
                    }
                }
                gl.e3(this, 500L);
                return;
            case 17:
                dwc dwcVar = (dwc) this.b;
                if (dwcVar.a != null && dwcVar.e != null) {
                    dwcVar.e1();
                    if (dwcVar.s) {
                        dwcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                jwc jwcVar = (jwc) this.b;
                swc swcVar = jwcVar.H;
                if (jwcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (swcVar.a) {
                        long j3 = swcVar.j;
                        if (j3 == 0) {
                            swcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            swcVar.j = nanoTime;
                            if (swcVar.i - swcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = swcVar.d;
                                swcVar.d = nf4.A(swcVar.b, f6, exp, f6);
                                float f7 = swcVar.e;
                                swcVar.e = nf4.A(swcVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (swcVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, swcVar.b - swcVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    jwcVar.L = f2;
                    if (swcVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, swcVar.c - swcVar.e));
                    }
                    float c2 = jwc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = jwcVar.M;
                    float A = nf4.A(jwcVar.L, f8, 1.0f, f8);
                    jwcVar.M = A;
                    float f9 = jwcVar.N;
                    float A2 = nf4.A(c2, f9, 1.0f, f9);
                    jwcVar.N = A2;
                    float f10 = jwcVar.f0;
                    jwcVar.b((A * f10) + jwcVar.O + jwcVar.e0, (A2 * f10) + jwcVar.P);
                    jwcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                c5d c5dVar = (c5d) this.b;
                z77 z77Var = c5dVar.n;
                if (z77Var != null && c5dVar.getParentActivity() != null && c5dVar.s != null) {
                    fg7.s1(c5d.Z(c5dVar)).P4(6, 0, z77.B0(z77Var.k), 0L, null);
                    gl.e3(c5dVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (e6d.h.remove(this)) {
                    gl.r(this);
                    ((vm1) this.b).run();
                    return;
                }
                return;
            case 21:
                tbd tbdVar = (tbd) this.b;
                y25 y25Var = tbdVar.d;
                Context context = tbdVar.c;
                y25Var.getClass();
                if (!r35.a.getAndSet(true)) {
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
            case 22:
                ((ecd) this.b).a();
                return;
            case 23:
                s25 s25Var = ((ecd) ((jc9) this.b).b).b;
                s25Var.d(s25Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((scd) this.b).k.b(new zt2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                udd uddVar = (udd) this.b;
                ReentrantLock reentrantLock = uddVar.o;
                reentrantLock.lock();
                try {
                    uddVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 27:
                a();
                return;
            case 28:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            default:
                gkd gkdVar = (gkd) this.b;
                synchronized (gkd.i) {
                    if (gkdVar.d()) {
                        gkdVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public apa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public apa(pdd pddVar, dd ddVar) {
        this.a = (byte) 25;
        this.b = ddVar;
    }
}
