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
public final class bua implements Runnable {
    public final byte a;
    public final Object b;

    public bua(aid aidVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(aidVar);
        this.b = aidVar;
    }

    private final void a() {
        qpd qpdVar = (qpd) this.b;
        synchronized (qpd.i) {
            if (!qpdVar.d()) {
                return;
            }
            qpdVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        rhb rhbVar;
        wn1 wn1Var;
        e9 e9Var;
        d68 d68Var;
        ql8 ql8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        shb shbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                cua cuaVar = shutterButton.e;
                if (cuaVar != null) {
                    final w62 w62Var = (w62) cuaVar;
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
                                l4c.x(null, 2131749276, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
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
                                chatAttachAlertPhotoLayout.w0.a(dua.b);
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
                a5b a5bVar = (a5b) this.b;
                try {
                    z4b z4bVar = a5bVar.a;
                    if (z4bVar != null) {
                        z4bVar.g();
                        a5bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 2:
                ((tbb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                xbb xbbVar = (xbb) this.b;
                int[][] iArr = xbbVar.f;
                int[][] iArr2 = xbbVar.e;
                long[][] jArr = xbbVar.d;
                long[][] jArr2 = xbbVar.c;
                RandomAccessFile randomAccessFile = xbbVar.r;
                qu5 qu5Var = xbbVar.s;
                if (Math.abs(currentTimeMillis - xbbVar.b) >= 2000) {
                    xbbVar.b = currentTimeMillis;
                    try {
                        qu5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    qu5Var.write(xbbVar.k(jArr2[i2][i4]), 0, 8);
                                    qu5Var.write(xbbVar.k(jArr[i2][i4]), 0, 8);
                                    qu5Var.write(xbbVar.j(iArr2[i2][i4]), 0, 4);
                                    qu5Var.write(xbbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                qu5Var.write(xbbVar.j(xbbVar.n[i2]), 0, 4);
                                qu5Var.write(xbbVar.k(xbbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    qu5Var.write(xbbVar.k(jArr2[i5][7]), 0, 8);
                                    qu5Var.write(xbbVar.k(jArr[i5][7]), 0, 8);
                                    qu5Var.write(xbbVar.j(iArr2[i5][7]), 0, 4);
                                    qu5Var.write(xbbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(qu5Var.a, 0, qu5Var.b);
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
                xcb xcbVar = (xcb) this.b;
                View view = xcbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                xcbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((gmb) this.b).M0 = false;
                return;
            case 6:
                xgb xgbVar = (xgb) this.b;
                xgbVar.b = false;
                xgbVar.invalidate();
                return;
            case 7:
                vhb vhbVar = (vhb) this.b;
                TreeMap treeMap = vhbVar.s;
                if (!vhbVar.h && (rhbVar = vhbVar.x) != null && vhbVar.l >= 0) {
                    int b2 = vhb.b(rhbVar.get());
                    boolean z4 = vhbVar.m;
                    int i6 = vhbVar.l;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, vhbVar.d) + b2) : i6 == b2) {
                        bm.g3(this, 100L);
                        return;
                    }
                    cg4.b("Dictation: captions: chunk " + vhbVar.l + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = vhbVar.n;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        vhbVar.n = null;
                        return;
                    } else if (!vhbVar.m && (wn1Var = vhbVar.H) != null) {
                        wn1Var.run();
                        vhbVar.H = null;
                        mhb mhbVar = (mhb) treeMap.get(Integer.valueOf(vhbVar.l));
                        if (mhbVar != null && !mhbVar.c) {
                            treeMap.remove(Integer.valueOf(vhbVar.l));
                        }
                        vhbVar.l = -1;
                        vhbVar.z = false;
                        vhbVar.o();
                        vhbVar.m();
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
                    eyb.k();
                    eyb.n();
                    eyb.p();
                    eyb.j(false, false);
                    gzb.b0(null, true);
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
                l7c l7cVar = (l7c) this.b;
                l7cVar.G.setVisibility(0);
                l7cVar.G.setAlpha(0.0f);
                l7cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.K) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 11:
                amc amcVar = (amc) this.b;
                String str = amcVar.e2;
                if (str != null) {
                    if (amcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(amcVar.a).cancelRequest(amcVar.m2, true);
                        amcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    amcVar.m2 = ConnectionsManager.getInstance(amcVar.a).sendRequest(tL_contacts_search, new vv9(amcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                xpc xpcVar = (xpc) this.b;
                if (xpcVar.d && (d68Var = xpcVar.f) != null && d68Var.isAttachedToWindow()) {
                    xpcVar.f();
                    PhotoViewer photoViewer = xpcVar.a.a;
                    vpc vpcVar = photoViewer.G2;
                    if (vpcVar != null) {
                        j2 = vpcVar.S();
                    }
                    vhb vhbVar2 = xpcVar.b;
                    if (vhbVar2 != null && vhbVar2.y && !vhbVar2.h && !vhbVar2.k(vhb.b(j2))) {
                        vhbVar2.m();
                    }
                    if (xpcVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < xpcVar.g.size()) {
                                shb shbVar2 = (shb) xpcVar.g.get(i7);
                                if (j2 >= shbVar2.a && j2 < shbVar2.b) {
                                    shbVar = shbVar2;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    z3 = (shbVar == null || TextUtils.isEmpty(shbVar.c)) ? false : false;
                    if (z3) {
                        if (shbVar != xpcVar.h || !TextUtils.equals(shbVar.c, xpcVar.f.getText())) {
                            xpcVar.h = shbVar;
                            xpcVar.f.setText(shbVar.c);
                        }
                        xpcVar.f.setSpokenWords(shbVar.d);
                        xpcVar.f.B(j2);
                    }
                    if (z3 != xpcVar.i) {
                        xpcVar.i = z3;
                        xpcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = xpcVar.f.animate();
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
                    em8 em8Var = photoViewer.i3;
                    if (em8Var != null && em8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    al8 al8Var = photoViewer.U1;
                    if (al8Var != null && photoViewer.a2 != null && al8Var.getVisibility() == 0 && (ql8Var = photoViewer.R1) != null && ql8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - photoViewer.f0.getHeight();
                    if (xpcVar.f.getTranslationY() != M) {
                        xpcVar.f.setTranslationY(M);
                    }
                    xpcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                psc pscVar = (psc) this.b;
                pscVar.setScrollState(0);
                pscVar.s();
                return;
            case 14:
                etc etcVar = (etc) this.b;
                if (etcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + etcVar.g0;
                    etcVar.g0 = f4;
                    etcVar.setAnimationIdicatorProgress(etcVar.b0.getInterpolation(f4));
                    float f5 = etcVar.g0;
                    if (f5 > 1.0f) {
                        etcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        bm.f3(etcVar.j0);
                        return;
                    }
                    etcVar.K = false;
                    etcVar.setEnabled(true);
                    dtc dtcVar = etcVar.E;
                    if (dtcVar != null) {
                        dtcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                qvc qvcVar = (qvc) this.b;
                eb1 eb1Var = qvcVar.b;
                if (eb1Var != null) {
                    eb1Var.b();
                }
                long c = ya1.c();
                boolean a = eb1.a(VoIPService.getSharedInstance());
                if (c != qvcVar.c || a != qvcVar.d) {
                    qvcVar.c = c;
                    qvcVar.d = a;
                    hn8 hn8Var = qvcVar.a;
                    if (hn8Var != null) {
                        hn8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 16:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.a != null && k1dVar.e != null) {
                    k1dVar.f1();
                    if (k1dVar.s) {
                        k1dVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                q1d q1dVar = (q1d) this.b;
                z1d z1dVar = q1dVar.H;
                if (q1dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (z1dVar.a) {
                        long j3 = z1dVar.j;
                        if (j3 == 0) {
                            z1dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            z1dVar.j = nanoTime;
                            if (z1dVar.i - z1dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = z1dVar.d;
                                z1dVar.d = jo4.z(z1dVar.b, f6, exp, f6);
                                float f7 = z1dVar.e;
                                z1dVar.e = jo4.z(z1dVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (z1dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, z1dVar.b - z1dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    q1dVar.L = f2;
                    if (z1dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, z1dVar.c - z1dVar.e));
                    }
                    float c2 = q1d.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = q1dVar.M;
                    float z5 = jo4.z(q1dVar.L, f8, 1.0f, f8);
                    q1dVar.M = z5;
                    float f9 = q1dVar.N;
                    float z6 = jo4.z(c2, f9, 1.0f, f9);
                    q1dVar.N = z6;
                    float f10 = q1dVar.f0;
                    q1dVar.b((z5 * f10) + q1dVar.O + q1dVar.e0, (z6 * f10) + q1dVar.P);
                    q1dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                nad nadVar = (nad) this.b;
                bb7 bb7Var = nadVar.n;
                if (bb7Var != null && nadVar.getParentActivity() != null && nadVar.s != null) {
                    mj7.s1(nad.a0(nadVar)).Q4(6, 0, bb7.B0(bb7Var.k), 0L, null);
                    bm.g3(nadVar.s, 25000L);
                    return;
                }
                return;
            case 19:
                if (pbd.h.remove(this)) {
                    bm.r(this);
                    ((on1) this.b).run();
                    return;
                }
                return;
            case 20:
                bhd bhdVar = (bhd) this.b;
                f65 f65Var = bhdVar.d;
                Context context = bhdVar.c;
                f65Var.getClass();
                if (!y65.a.getAndSet(true)) {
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
                ((mhd) this.b).a();
                return;
            case 22:
                z55 z55Var = ((mhd) ((a09) this.b).b).b;
                z55Var.d(z55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((aid) this.b).k.b(new mv2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                ejd ejdVar = (ejd) this.b;
                ReentrantLock reentrantLock = ejdVar.o;
                reentrantLock.lock();
                try {
                    ejdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                ezc ezcVar = (ezc) this.b;
                synchronized (ezcVar.a) {
                    if (ezcVar.b()) {
                        Log.e("WakeLock", String.valueOf(ezcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        ezcVar.d();
                        if (ezcVar.b()) {
                            ezcVar.c = 1;
                            ezcVar.e();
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
                qsd qsdVar = (qsd) this.b;
                ej0 ej0Var = qsdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = kzd.i;
                ej0Var.j(24, qsdVar.d, qj0Var);
                qsdVar.c(qj0Var);
                return;
        }
    }

    public bua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bua(yid yidVar, qd qdVar) {
        this.a = (byte) 24;
        this.b = qdVar;
    }
}
