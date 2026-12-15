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
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
public final class dua implements Runnable {
    public final byte a;
    public final Object b;

    public dua(cid cidVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(cidVar);
        this.b = cidVar;
    }

    private final void a() {
        spd spdVar = (spd) this.b;
        synchronized (spd.i) {
            if (!spdVar.d()) {
                return;
            }
            spdVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        thb thbVar;
        wn1 wn1Var;
        e9 e9Var;
        f68 f68Var;
        sl8 sl8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        uhb uhbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                eua euaVar = shutterButton.e;
                if (euaVar != null) {
                    final w62 w62Var = (w62) euaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
                    b32 b32Var = chatAttachAlertPhotoLayout.d;
                    g72 g72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = b32Var.Z1;
                    e eVar = b32Var.k1;
                    if ((b == 2 || (eVar instanceof gw1)) && !chatAttachAlertPhotoLayout.E0 && !b32Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !b32Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                n4c.x(null, 2131749276, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.o1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(bm.M(30.0f)).setDuration(150L).setInterpolator(f73.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-bm.M(30.0f)).setDuration(150L);
                                f73 f73Var = f73.f;
                                duration.setInterpolator(f73Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                                e eVar2 = b32Var.k1;
                                if ((eVar2 instanceof gw1) && ((gw1) eVar2).z()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                w62Var.a = bm.t0(z);
                                bm.U3(g72Var, true);
                                g72Var.setText(bm.h0(0, true, false));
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
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                bm.g2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = w62Var.a;
                                if (b32Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ff1(w62Var, (byte) 16), new Runnable() {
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
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.g3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.g3(w62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(fua.b);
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
                c5b c5bVar = (c5b) this.b;
                try {
                    b5b b5bVar = c5bVar.a;
                    if (b5bVar != null) {
                        b5bVar.g();
                        c5bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 2:
                ((vbb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                zbb zbbVar = (zbb) this.b;
                int[][] iArr = zbbVar.f;
                int[][] iArr2 = zbbVar.e;
                long[][] jArr = zbbVar.d;
                long[][] jArr2 = zbbVar.c;
                RandomAccessFile randomAccessFile = zbbVar.r;
                su5 su5Var = zbbVar.s;
                if (Math.abs(currentTimeMillis - zbbVar.b) >= 2000) {
                    zbbVar.b = currentTimeMillis;
                    try {
                        su5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    su5Var.write(zbbVar.k(jArr2[i2][i4]), 0, 8);
                                    su5Var.write(zbbVar.k(jArr[i2][i4]), 0, 8);
                                    su5Var.write(zbbVar.j(iArr2[i2][i4]), 0, 4);
                                    su5Var.write(zbbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                su5Var.write(zbbVar.j(zbbVar.n[i2]), 0, 4);
                                su5Var.write(zbbVar.k(zbbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    su5Var.write(zbbVar.k(jArr2[i5][7]), 0, 8);
                                    su5Var.write(zbbVar.k(jArr[i5][7]), 0, 8);
                                    su5Var.write(zbbVar.j(iArr2[i5][7]), 0, 4);
                                    su5Var.write(zbbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(su5Var.a, 0, su5Var.b);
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
                zcb zcbVar = (zcb) this.b;
                View view = zcbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                zcbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((imb) this.b).M0 = false;
                return;
            case 6:
                zgb zgbVar = (zgb) this.b;
                zgbVar.b = false;
                zgbVar.invalidate();
                return;
            case 7:
                xhb xhbVar = (xhb) this.b;
                TreeMap treeMap = xhbVar.s;
                if (!xhbVar.h && (thbVar = xhbVar.x) != null && xhbVar.l >= 0) {
                    int b2 = xhb.b(thbVar.get());
                    boolean z4 = xhbVar.m;
                    int i6 = xhbVar.l;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, xhbVar.d) + b2) : i6 == b2) {
                        bm.g3(this, 100L);
                        return;
                    }
                    cg4.b("Dictation: captions: chunk " + xhbVar.l + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = xhbVar.n;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        xhbVar.n = null;
                        return;
                    } else if (!xhbVar.m && (wn1Var = xhbVar.H) != null) {
                        wn1Var.run();
                        xhbVar.H = null;
                        ohb ohbVar = (ohb) treeMap.get(Integer.valueOf(xhbVar.l));
                        if (ohbVar != null && !ohbVar.c) {
                            treeMap.remove(Integer.valueOf(xhbVar.l));
                        }
                        xhbVar.l = -1;
                        xhbVar.z = false;
                        xhbVar.o();
                        xhbVar.m();
                        return;
                    } else {
                        bm.g3(this, 100L);
                        return;
                    }
                }
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    gyb.k();
                    gyb.n();
                    gyb.p();
                    gyb.j(false, false);
                    izb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 9:
                n7c n7cVar = (n7c) this.b;
                n7cVar.G.setVisibility(0);
                n7cVar.G.setAlpha(0.0f);
                n7cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.K) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 11:
                dmc dmcVar = (dmc) this.b;
                String str = dmcVar.e2;
                if (str != null) {
                    if (dmcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(dmcVar.a).cancelRequest(dmcVar.m2, true);
                        dmcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    dmcVar.m2 = ConnectionsManager.getInstance(dmcVar.a).sendRequest(tL_contacts_search, new xv9(dmcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                zpc zpcVar = (zpc) this.b;
                if (zpcVar.d && (f68Var = zpcVar.f) != null && f68Var.isAttachedToWindow()) {
                    zpcVar.f();
                    PhotoViewer photoViewer = zpcVar.a.a;
                    xpc xpcVar = photoViewer.G2;
                    if (xpcVar != null) {
                        j2 = xpcVar.S();
                    }
                    xhb xhbVar2 = zpcVar.b;
                    if (xhbVar2 != null && xhbVar2.y && !xhbVar2.h && !xhbVar2.k(xhb.b(j2))) {
                        xhbVar2.m();
                    }
                    if (zpcVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < zpcVar.g.size()) {
                                uhb uhbVar2 = (uhb) zpcVar.g.get(i7);
                                if (j2 >= uhbVar2.a && j2 < uhbVar2.b) {
                                    uhbVar = uhbVar2;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    z3 = (uhbVar == null || TextUtils.isEmpty(uhbVar.c)) ? false : false;
                    if (z3) {
                        if (uhbVar != zpcVar.h || !TextUtils.equals(uhbVar.c, zpcVar.f.getText())) {
                            zpcVar.h = uhbVar;
                            zpcVar.f.setText(uhbVar.c);
                        }
                        zpcVar.f.setSpokenWords(uhbVar.d);
                        zpcVar.f.B(j2);
                    }
                    if (z3 != zpcVar.i) {
                        zpcVar.i = z3;
                        zpcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = zpcVar.f.animate();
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
                    gm8 gm8Var = photoViewer.i3;
                    if (gm8Var != null && gm8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    cl8 cl8Var = photoViewer.U1;
                    if (cl8Var != null && photoViewer.a2 != null && cl8Var.getVisibility() == 0 && (sl8Var = photoViewer.R1) != null && sl8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - photoViewer.f0.getHeight();
                    if (zpcVar.f.getTranslationY() != M) {
                        zpcVar.f.setTranslationY(M);
                    }
                    zpcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                rsc rscVar = (rsc) this.b;
                rscVar.setScrollState(0);
                rscVar.s();
                return;
            case 14:
                gtc gtcVar = (gtc) this.b;
                if (gtcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + gtcVar.g0;
                    gtcVar.g0 = f4;
                    gtcVar.setAnimationIdicatorProgress(gtcVar.b0.getInterpolation(f4));
                    float f5 = gtcVar.g0;
                    if (f5 > 1.0f) {
                        gtcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        bm.f3(gtcVar.j0);
                        return;
                    }
                    gtcVar.K = false;
                    gtcVar.setEnabled(true);
                    ftc ftcVar = gtcVar.E;
                    if (ftcVar != null) {
                        ftcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                svc svcVar = (svc) this.b;
                eb1 eb1Var = svcVar.b;
                if (eb1Var != null) {
                    eb1Var.b();
                }
                long c = ya1.c();
                boolean a = eb1.a(VoIPService.getSharedInstance());
                if (c != svcVar.c || a != svcVar.d) {
                    svcVar.c = c;
                    svcVar.d = a;
                    jn8 jn8Var = svcVar.a;
                    if (jn8Var != null) {
                        jn8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 16:
                m1d m1dVar = (m1d) this.b;
                if (m1dVar.a != null && m1dVar.e != null) {
                    m1dVar.f1();
                    if (m1dVar.s) {
                        m1dVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                s1d s1dVar = (s1d) this.b;
                b2d b2dVar = s1dVar.H;
                if (s1dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (b2dVar.a) {
                        long j3 = b2dVar.j;
                        if (j3 == 0) {
                            b2dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            b2dVar.j = nanoTime;
                            if (b2dVar.i - b2dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = b2dVar.d;
                                b2dVar.d = jo4.z(b2dVar.b, f6, exp, f6);
                                float f7 = b2dVar.e;
                                b2dVar.e = jo4.z(b2dVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (b2dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, b2dVar.b - b2dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    s1dVar.L = f2;
                    if (b2dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, b2dVar.c - b2dVar.e));
                    }
                    float c2 = s1d.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = s1dVar.M;
                    float z5 = jo4.z(s1dVar.L, f8, 1.0f, f8);
                    s1dVar.M = z5;
                    float f9 = s1dVar.N;
                    float z6 = jo4.z(c2, f9, 1.0f, f9);
                    s1dVar.N = z6;
                    float f10 = s1dVar.f0;
                    s1dVar.b((z5 * f10) + s1dVar.O + s1dVar.e0, (z6 * f10) + s1dVar.P);
                    s1dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                pad padVar = (pad) this.b;
                db7 db7Var = padVar.n;
                if (db7Var != null && padVar.getParentActivity() != null && padVar.s != null) {
                    oj7.s1(pad.a0(padVar)).Q4(6, 0, db7.B0(db7Var.k), 0L, null);
                    bm.g3(padVar.s, 25000L);
                    return;
                }
                return;
            case 19:
                if (rbd.h.remove(this)) {
                    bm.r(this);
                    ((on1) this.b).run();
                    return;
                }
                return;
            case 20:
                dhd dhdVar = (dhd) this.b;
                h65 h65Var = dhdVar.d;
                Context context = dhdVar.c;
                h65Var.getClass();
                if (!a75.a.getAndSet(true)) {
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
                ((ohd) this.b).a();
                return;
            case 22:
                b65 b65Var = ((ohd) ((c09) this.b).b).b;
                b65Var.d(b65Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((cid) this.b).k.b(new mv2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                gjd gjdVar = (gjd) this.b;
                ReentrantLock reentrantLock = gjdVar.o;
                reentrantLock.lock();
                try {
                    gjdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                gzc gzcVar = (gzc) this.b;
                synchronized (gzcVar.a) {
                    if (gzcVar.b()) {
                        Log.e("WakeLock", String.valueOf(gzcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        gzcVar.d();
                        if (gzcVar.b()) {
                            gzcVar.c = 1;
                            gzcVar.e();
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
                ssd ssdVar = (ssd) this.b;
                ej0 ej0Var = ssdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = mzd.i;
                ej0Var.j(24, ssdVar.d, qj0Var);
                ssdVar.c(qj0Var);
                return;
        }
    }

    public dua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public dua(ajd ajdVar, qd qdVar) {
        this.a = (byte) 24;
        this.b = qdVar;
    }
}
