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
public final class fsa implements Runnable {
    public final byte a;
    public final Object b;

    public fsa(egd egdVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(egdVar);
        this.b = egdVar;
    }

    private final void a() {
        tnd tndVar = (tnd) this.b;
        synchronized (tnd.i) {
            if (!tndVar.d()) {
                return;
            }
            tndVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        d9 d9Var;
        j58 j58Var;
        vk8 vk8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        bgb bgbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                gsa gsaVar = (gsa) this.b;
                RectF rectF = gsaVar.s;
                gsaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(gsaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                wsa wsaVar = shutterButton.e;
                if (wsaVar != null) {
                    final z62 z62Var = (z62) wsaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = z62Var.e;
                    f32 f32Var = chatAttachAlertPhotoLayout.d;
                    j72 j72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = f32Var.Z1;
                    e eVar = f32Var.k1;
                    if ((b == 2 || (eVar instanceof kw1)) && !chatAttachAlertPhotoLayout.E0 && !f32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !f32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                kwb.x(null, 2131749293, new m41(chatAttachAlertPhotoLayout.e0, z62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(bm.M(30.0f)).setDuration(150L).setInterpolator(t63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-bm.M(30.0f)).setDuration(150L);
                                t63 t63Var = t63.f;
                                duration.setInterpolator(t63Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                                e eVar2 = f32Var.k1;
                                if ((eVar2 instanceof kw1) && ((kw1) eVar2).z()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                z62Var.a = bm.t0(z);
                                bm.U3(j72Var, true);
                                j72Var.setText(bm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        z62 z62Var2 = z62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = z62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(z62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                bm.g2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = z62Var.a;
                                if (f32Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new cf1(z62Var, (byte) 17), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        z62 z62Var2 = z62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = z62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(z62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(xsa.b);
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
                o3b o3bVar = (o3b) this.b;
                try {
                    n3b n3bVar = o3bVar.a;
                    if (n3bVar != null) {
                        n3bVar.g();
                        o3bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 3:
                ((hab) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 4:
                long currentTimeMillis = System.currentTimeMillis();
                lab labVar = (lab) this.b;
                int[][] iArr = labVar.f;
                int[][] iArr2 = labVar.e;
                long[][] jArr = labVar.d;
                long[][] jArr2 = labVar.c;
                RandomAccessFile randomAccessFile = labVar.r;
                tt5 tt5Var = labVar.s;
                if (Math.abs(currentTimeMillis - labVar.b) >= 2000) {
                    labVar.b = currentTimeMillis;
                    try {
                        tt5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    tt5Var.write(labVar.k(jArr2[i2][i4]), 0, 8);
                                    tt5Var.write(labVar.k(jArr[i2][i4]), 0, 8);
                                    tt5Var.write(labVar.j(iArr2[i2][i4]), 0, 4);
                                    tt5Var.write(labVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                tt5Var.write(labVar.j(labVar.n[i2]), 0, 4);
                                tt5Var.write(labVar.k(labVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    tt5Var.write(labVar.k(jArr2[i5][7]), 0, 8);
                                    tt5Var.write(labVar.k(jArr[i5][7]), 0, 8);
                                    tt5Var.write(labVar.j(iArr2[i5][7]), 0, 4);
                                    tt5Var.write(labVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(tt5Var.a, 0, tt5Var.b);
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
            case 5:
                kbb kbbVar = (kbb) this.b;
                View view = kbbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                kbbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 6:
                ((pkb) this.b).M0 = false;
                return;
            case 7:
                mfb mfbVar = (mfb) this.b;
                mfbVar.b = false;
                mfbVar.invalidate();
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    nwb.k();
                    nwb.n();
                    nwb.p();
                    nwb.j(false, false);
                    lxb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 9:
                p5c p5cVar = (p5c) this.b;
                p5cVar.G.setVisibility(0);
                p5cVar.G.setAlpha(0.0f);
                p5cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (d9Var = actionMenuView.K) != null) {
                    d9Var.l();
                    return;
                }
                return;
            case 11:
                ikc ikcVar = (ikc) this.b;
                String str = ikcVar.e2;
                if (str != null) {
                    if (ikcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(ikcVar.a).cancelRequest(ikcVar.m2, true);
                        ikcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    ikcVar.m2 = ConnectionsManager.getInstance(ikcVar.a).sendRequest(tL_contacts_search, new uu9(ikcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                eoc eocVar = (eoc) this.b;
                if (eocVar.d && (j58Var = eocVar.f) != null && j58Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = eocVar.a.a;
                    doc docVar = photoViewer.G2;
                    if (docVar != null) {
                        j2 = docVar.S();
                    }
                    egb egbVar = eocVar.b;
                    if (egbVar != null && egbVar.o && !egbVar.h && !egbVar.e(egb.a(j2))) {
                        egbVar.f();
                    }
                    if (eocVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < eocVar.g.size()) {
                                bgb bgbVar2 = (bgb) eocVar.g.get(i6);
                                if (j2 >= bgbVar2.a && j2 < bgbVar2.b) {
                                    bgbVar = bgbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (bgbVar == null || TextUtils.isEmpty(bgbVar.c)) ? false : false;
                    if (z3) {
                        if (bgbVar != eocVar.h || !TextUtils.equals(bgbVar.c, eocVar.f.getText())) {
                            eocVar.h = bgbVar;
                            eocVar.f.setText(bgbVar.c);
                        }
                        eocVar.f.setSpokenWords(bgbVar.d);
                        eocVar.f.B(j2);
                    }
                    if (z3 != eocVar.i) {
                        eocVar.i = z3;
                        eocVar.f.animate().cancel();
                        ViewPropertyAnimator animate = eocVar.f.animate();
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - bm.M(8.0f);
                    jl8 jl8Var = photoViewer.i3;
                    if (jl8Var != null && jl8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    fk8 fk8Var = photoViewer.U1;
                    if (fk8Var != null && photoViewer.a2 != null && fk8Var.getVisibility() == 0 && (vk8Var = photoViewer.R1) != null && vk8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - eocVar.f.getHeight();
                    if (eocVar.f.getTranslationY() != M) {
                        eocVar.f.setTranslationY(M);
                    }
                    eocVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                wqc wqcVar = (wqc) this.b;
                wqcVar.setScrollState(0);
                wqcVar.s();
                return;
            case 14:
                lrc lrcVar = (lrc) this.b;
                if (lrcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + lrcVar.g0;
                    lrcVar.g0 = f4;
                    lrcVar.setAnimationIdicatorProgress(lrcVar.b0.getInterpolation(f4));
                    float f5 = lrcVar.g0;
                    if (f5 > 1.0f) {
                        lrcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        bm.f3(lrcVar.j0);
                        return;
                    }
                    lrcVar.K = false;
                    lrcVar.setEnabled(true);
                    krc krcVar = lrcVar.E;
                    if (krcVar != null) {
                        krcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                wtc wtcVar = (wtc) this.b;
                bb1 bb1Var = wtcVar.b;
                if (bb1Var != null) {
                    bb1Var.b();
                }
                long c = va1.c();
                boolean a = bb1.a(VoIPService.getSharedInstance());
                if (c != wtcVar.c || a != wtcVar.d) {
                    wtcVar.c = c;
                    wtcVar.d = a;
                    nm8 nm8Var = wtcVar.a;
                    if (nm8Var != null) {
                        nm8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 16:
                ozc ozcVar = (ozc) this.b;
                if (ozcVar.a != null && ozcVar.e != null) {
                    ozcVar.e1();
                    if (ozcVar.s) {
                        ozcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                vzc vzcVar = (vzc) this.b;
                e0d e0dVar = vzcVar.H;
                if (vzcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (e0dVar.a) {
                        long j3 = e0dVar.j;
                        if (j3 == 0) {
                            e0dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            e0dVar.j = nanoTime;
                            if (e0dVar.i - e0dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = e0dVar.d;
                                e0dVar.d = bh4.A(e0dVar.b, f6, exp, f6);
                                float f7 = e0dVar.e;
                                e0dVar.e = bh4.A(e0dVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (e0dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, e0dVar.b - e0dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    vzcVar.L = f2;
                    if (e0dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, e0dVar.c - e0dVar.e));
                    }
                    float c2 = vzc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = vzcVar.M;
                    float A = bh4.A(vzcVar.L, f8, 1.0f, f8);
                    vzcVar.M = A;
                    float f9 = vzcVar.N;
                    float A2 = bh4.A(c2, f9, 1.0f, f9);
                    vzcVar.N = A2;
                    float f10 = vzcVar.f0;
                    vzcVar.b((A * f10) + vzcVar.O + vzcVar.e0, (A2 * f10) + vzcVar.P);
                    vzcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                q8d q8dVar = (q8d) this.b;
                pa7 pa7Var = q8dVar.n;
                if (pa7Var != null && q8dVar.getParentActivity() != null && q8dVar.s != null) {
                    xi7.s1(q8d.Z(q8dVar)).Q4(6, 0, pa7.B0(pa7Var.k), 0L, null);
                    bm.g3(q8dVar.s, 25000L);
                    return;
                }
                return;
            case 19:
                if (s9d.h.remove(this)) {
                    bm.r(this);
                    ((sn1) this.b).run();
                    return;
                }
                return;
            case 20:
                ffd ffdVar = (ffd) this.b;
                m55 m55Var = ffdVar.d;
                Context context = ffdVar.c;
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
            case 21:
                ((qfd) this.b).a();
                return;
            case 22:
                h55 h55Var = ((qfd) ((sm9) this.b).b).b;
                h55Var.d(h55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((egd) this.b).k.b(new bv2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                hhd hhdVar = (hhd) this.b;
                ReentrantLock reentrantLock = hhdVar.o;
                reentrantLock.lock();
                try {
                    hhdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                jxc jxcVar = (jxc) this.b;
                synchronized (jxcVar.a) {
                    if (jxcVar.b()) {
                        Log.e("WakeLock", String.valueOf(jxcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        jxcVar.d();
                        if (jxcVar.b()) {
                            jxcVar.c = 1;
                            jxcVar.e();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 27:
                if (((TaskCompletionSource) this.b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                tqd tqdVar = (tqd) this.b;
                dj0 dj0Var = tqdVar.e;
                dj0Var.k(0);
                pj0 pj0Var = nxd.i;
                dj0Var.j(24, tqdVar.d, pj0Var);
                tqdVar.c(pj0Var);
                return;
        }
    }

    public fsa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fsa(bhd bhdVar, qd qdVar) {
        this.a = (byte) 24;
        this.b = qdVar;
    }
}
