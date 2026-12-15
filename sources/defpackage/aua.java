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
public final class aua implements Runnable {
    public final byte a;
    public final Object b;

    public aua(yhd yhdVar) {
        this.a = (byte) 23;
        Objects.requireNonNull(yhdVar);
        this.b = yhdVar;
    }

    private final void a() {
        opd opdVar = (opd) this.b;
        synchronized (opd.i) {
            if (!opdVar.d()) {
                return;
            }
            opdVar.f(15);
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        ohb ohbVar;
        wn1 wn1Var;
        e9 e9Var;
        c68 c68Var;
        pl8 pl8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        phb phbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                bua buaVar = shutterButton.e;
                if (buaVar != null) {
                    final w62 w62Var = (w62) buaVar;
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
                                j4c.x(null, 2131749276, new m41(chatAttachAlertPhotoLayout.e0, w62Var.c), null);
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
                                chatAttachAlertPhotoLayout.w0.a(cua.b);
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
                z4b z4bVar = (z4b) this.b;
                try {
                    y4b y4bVar = z4bVar.a;
                    if (y4bVar != null) {
                        y4bVar.g();
                        z4bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 2:
                ((sbb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                wbb wbbVar = (wbb) this.b;
                int[][] iArr = wbbVar.f;
                int[][] iArr2 = wbbVar.e;
                long[][] jArr = wbbVar.d;
                long[][] jArr2 = wbbVar.c;
                RandomAccessFile randomAccessFile = wbbVar.r;
                pu5 pu5Var = wbbVar.s;
                if (Math.abs(currentTimeMillis - wbbVar.b) >= 2000) {
                    wbbVar.b = currentTimeMillis;
                    try {
                        pu5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    pu5Var.write(wbbVar.k(jArr2[i2][i4]), 0, 8);
                                    pu5Var.write(wbbVar.k(jArr[i2][i4]), 0, 8);
                                    pu5Var.write(wbbVar.j(iArr2[i2][i4]), 0, 4);
                                    pu5Var.write(wbbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                pu5Var.write(wbbVar.j(wbbVar.n[i2]), 0, 4);
                                pu5Var.write(wbbVar.k(wbbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    pu5Var.write(wbbVar.k(jArr2[i5][7]), 0, 8);
                                    pu5Var.write(wbbVar.k(jArr[i5][7]), 0, 8);
                                    pu5Var.write(wbbVar.j(iArr2[i5][7]), 0, 4);
                                    pu5Var.write(wbbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(pu5Var.a, 0, pu5Var.b);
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
                wcb wcbVar = (wcb) this.b;
                View view = wcbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                wcbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((dmb) this.b).M0 = false;
                return;
            case 6:
                wgb wgbVar = (wgb) this.b;
                wgbVar.b = false;
                wgbVar.invalidate();
                return;
            case 7:
                shb shbVar = (shb) this.b;
                TreeMap treeMap = shbVar.r;
                if (!shbVar.h && (ohbVar = shbVar.w) != null && shbVar.l >= 0) {
                    int b2 = shb.b(ohbVar.get());
                    boolean z4 = shbVar.m;
                    int i6 = shbVar.l;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, shbVar.d) + b2) : i6 == b2) {
                        bm.g3(this, 100L);
                        return;
                    }
                    bg4.b("Dictation: captions: chunk " + shbVar.l + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = shbVar.n;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        shbVar.n = null;
                        return;
                    } else if (!shbVar.m && (wn1Var = shbVar.G) != null) {
                        wn1Var.run();
                        shbVar.G = null;
                        jhb jhbVar = (jhb) treeMap.get(Integer.valueOf(shbVar.l));
                        if (jhbVar != null && !jhbVar.c) {
                            treeMap.remove(Integer.valueOf(shbVar.l));
                        }
                        shbVar.l = -1;
                        shbVar.y = false;
                        shbVar.l();
                        shbVar.j();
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
                    cyb.k();
                    cyb.n();
                    cyb.p();
                    cyb.j(false, false);
                    ezb.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.I1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 9:
                j7c j7cVar = (j7c) this.b;
                j7cVar.G.setVisibility(0);
                j7cVar.G.setAlpha(0.0f);
                j7cVar.G.animate().alpha(1.0f).start();
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.K) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 11:
                ylc ylcVar = (ylc) this.b;
                String str = ylcVar.e2;
                if (str != null) {
                    if (ylcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(ylcVar.a).cancelRequest(ylcVar.m2, true);
                        ylcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    ylcVar.m2 = ConnectionsManager.getInstance(ylcVar.a).sendRequest(tL_contacts_search, new uv9(ylcVar, (byte) 23));
                    return;
                }
                return;
            case 12:
                vpc vpcVar = (vpc) this.b;
                if (vpcVar.d && (c68Var = vpcVar.f) != null && c68Var.isAttachedToWindow()) {
                    vpcVar.f();
                    PhotoViewer photoViewer = vpcVar.a.a;
                    tpc tpcVar = photoViewer.G2;
                    if (tpcVar != null) {
                        j2 = tpcVar.S();
                    }
                    shb shbVar2 = vpcVar.b;
                    if (shbVar2 != null && shbVar2.x && !shbVar2.h && !shbVar2.i(shb.b(j2))) {
                        shbVar2.j();
                    }
                    if (vpcVar.g != null) {
                        int i7 = 0;
                        while (true) {
                            if (i7 < vpcVar.g.size()) {
                                phb phbVar2 = (phb) vpcVar.g.get(i7);
                                if (j2 >= phbVar2.a && j2 < phbVar2.b) {
                                    phbVar = phbVar2;
                                } else {
                                    i7++;
                                }
                            }
                        }
                    }
                    z3 = (phbVar == null || TextUtils.isEmpty(phbVar.c)) ? false : false;
                    if (z3) {
                        if (phbVar != vpcVar.h || !TextUtils.equals(phbVar.c, vpcVar.f.getText())) {
                            vpcVar.h = phbVar;
                            vpcVar.f.setText(phbVar.c);
                        }
                        vpcVar.f.setSpokenWords(phbVar.d);
                        vpcVar.f.B(j2);
                    }
                    if (z3 != vpcVar.i) {
                        vpcVar.i = z3;
                        vpcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = vpcVar.f.animate();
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
                    dm8 dm8Var = photoViewer.i3;
                    if (dm8Var != null && dm8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    zk8 zk8Var = photoViewer.U1;
                    if (zk8Var != null && photoViewer.a2 != null && zk8Var.getVisibility() == 0 && (pl8Var = photoViewer.R1) != null && pl8Var.getVisibility() == 0) {
                        height = bm.U1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - photoViewer.f0.getHeight();
                    if (vpcVar.f.getTranslationY() != M) {
                        vpcVar.f.setTranslationY(M);
                    }
                    vpcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                nsc nscVar = (nsc) this.b;
                nscVar.setScrollState(0);
                nscVar.s();
                return;
            case 14:
                ctc ctcVar = (ctc) this.b;
                if (ctcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + ctcVar.g0;
                    ctcVar.g0 = f4;
                    ctcVar.setAnimationIdicatorProgress(ctcVar.b0.getInterpolation(f4));
                    float f5 = ctcVar.g0;
                    if (f5 > 1.0f) {
                        ctcVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        bm.f3(ctcVar.j0);
                        return;
                    }
                    ctcVar.K = false;
                    ctcVar.setEnabled(true);
                    btc btcVar = ctcVar.E;
                    if (btcVar != null) {
                        btcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ovc ovcVar = (ovc) this.b;
                eb1 eb1Var = ovcVar.b;
                if (eb1Var != null) {
                    eb1Var.b();
                }
                long c = ya1.c();
                boolean a = eb1.a(VoIPService.getSharedInstance());
                if (c != ovcVar.c || a != ovcVar.d) {
                    ovcVar.c = c;
                    ovcVar.d = a;
                    gn8 gn8Var = ovcVar.a;
                    if (gn8Var != null) {
                        gn8Var.e();
                    }
                }
                bm.g3(this, 500L);
                return;
            case 16:
                i1d i1dVar = (i1d) this.b;
                if (i1dVar.a != null && i1dVar.e != null) {
                    i1dVar.f1();
                    if (i1dVar.s) {
                        i1dVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                o1d o1dVar = (o1d) this.b;
                x1d x1dVar = o1dVar.H;
                if (o1dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (x1dVar.a) {
                        long j3 = x1dVar.j;
                        if (j3 == 0) {
                            x1dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            x1dVar.j = nanoTime;
                            if (x1dVar.i - x1dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = x1dVar.d;
                                x1dVar.d = io4.z(x1dVar.b, f6, exp, f6);
                                float f7 = x1dVar.e;
                                x1dVar.e = io4.z(x1dVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (x1dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, x1dVar.b - x1dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    o1dVar.L = f2;
                    if (x1dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, x1dVar.c - x1dVar.e));
                    }
                    float c2 = o1d.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = o1dVar.M;
                    float z5 = io4.z(o1dVar.L, f8, 1.0f, f8);
                    o1dVar.M = z5;
                    float f9 = o1dVar.N;
                    float z6 = io4.z(c2, f9, 1.0f, f9);
                    o1dVar.N = z6;
                    float f10 = o1dVar.f0;
                    o1dVar.b((z5 * f10) + o1dVar.O + o1dVar.e0, (z6 * f10) + o1dVar.P);
                    o1dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                lad ladVar = (lad) this.b;
                ab7 ab7Var = ladVar.n;
                if (ab7Var != null && ladVar.getParentActivity() != null && ladVar.s != null) {
                    lj7.s1(lad.a0(ladVar)).Q4(6, 0, ab7.B0(ab7Var.k), 0L, null);
                    bm.g3(ladVar.s, 25000L);
                    return;
                }
                return;
            case 19:
                if (nbd.h.remove(this)) {
                    bm.r(this);
                    ((on1) this.b).run();
                    return;
                }
                return;
            case 20:
                zgd zgdVar = (zgd) this.b;
                e65 e65Var = zgdVar.d;
                Context context = zgdVar.c;
                e65Var.getClass();
                if (!x65.a.getAndSet(true)) {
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
                ((khd) this.b).a();
                return;
            case 22:
                y55 y55Var = ((khd) ((zz8) this.b).b).b;
                y55Var.d(y55Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 23:
                ((yhd) this.b).k.b(new mv2(4, null, null));
                return;
            case 24:
                return;
            case 25:
                cjd cjdVar = (cjd) this.b;
                ReentrantLock reentrantLock = cjdVar.o;
                reentrantLock.lock();
                try {
                    cjdVar.j();
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 26:
                czc czcVar = (czc) this.b;
                synchronized (czcVar.a) {
                    if (czcVar.b()) {
                        Log.e("WakeLock", String.valueOf(czcVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                        czcVar.d();
                        if (czcVar.b()) {
                            czcVar.c = 1;
                            czcVar.e();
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
                osd osdVar = (osd) this.b;
                ej0 ej0Var = osdVar.e;
                ej0Var.k(0);
                qj0 qj0Var = izd.i;
                ej0Var.j(24, osdVar.d, qj0Var);
                osdVar.c(qj0Var);
                return;
        }
    }

    public aua(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public aua(wid widVar, qd qdVar) {
        this.a = (byte) 24;
        this.b = qdVar;
    }
}
