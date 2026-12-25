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
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class l2b implements Runnable {
    public final byte a;
    public final Object b;

    public l2b(ttd ttdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(ttdVar);
        this.b = ttdVar;
    }

    private final void a() {
        rad radVar = (rad) this.b;
        synchronized (radVar.a) {
            if (!radVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(radVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            radVar.d();
            if (!radVar.b()) {
                return;
            }
            radVar.c = 1;
            radVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        nqb nqbVar;
        epb epbVar;
        e9 e9Var;
        id8 id8Var;
        us8 us8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        oqb oqbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                m2b m2bVar = shutterButton.e;
                if (m2bVar != null) {
                    final t82 t82Var = (t82) m2bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t82Var.e;
                    y42 y42Var = chatAttachAlertPhotoLayout.d;
                    e92 e92Var = chatAttachAlertPhotoLayout.j0;
                    byte b = y42Var.c2;
                    e eVar = y42Var.n1;
                    if ((b == 2 || (eVar instanceof wx1)) && !chatAttachAlertPhotoLayout.H0 && !y42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !y42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                bxb.v(null, 2131749197, new b61(chatAttachAlertPhotoLayout.h0, t82Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.k0[i].animate().alpha(0.0f).translationX(cn.M(30.0f)).setDuration(150L).setInterpolator(k93.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-cn.M(30.0f)).setDuration(150L);
                                k93 k93Var = k93.f;
                                duration.setInterpolator(k93Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k93Var).start();
                                e eVar2 = y42Var.n1;
                                if ((eVar2 instanceof wx1) && ((wx1) eVar2).B()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                t82Var.a = cn.t0(z);
                                cn.V3(e92Var, true);
                                e92Var.setText(cn.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        t82 t82Var2 = t82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i2, true, false));
                                                    cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cn.h3(t82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                cn.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = t82Var.a;
                                if (y42Var.c2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ye1(t82Var, (byte) 18), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        t82 t82Var2 = t82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = t82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i2, true, false));
                                                    cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cn.h3(t82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(n2b.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 1:
                udb udbVar = (udb) this.b;
                try {
                    tdb tdbVar = udbVar.a;
                    if (tdbVar != null) {
                        tdbVar.g();
                        udbVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 2:
                ((mkb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                qkb qkbVar = (qkb) this.b;
                int[][] iArr = qkbVar.f;
                int[][] iArr2 = qkbVar.e;
                long[][] jArr = qkbVar.d;
                long[][] jArr2 = qkbVar.c;
                RandomAccessFile randomAccessFile = qkbVar.r;
                p06 p06Var = qkbVar.s;
                if (Math.abs(currentTimeMillis - qkbVar.b) >= 2000) {
                    qkbVar.b = currentTimeMillis;
                    try {
                        p06Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    p06Var.write(qkbVar.k(jArr2[i2][i4]), 0, 8);
                                    p06Var.write(qkbVar.k(jArr[i2][i4]), 0, 8);
                                    p06Var.write(qkbVar.j(iArr2[i2][i4]), 0, 4);
                                    p06Var.write(qkbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                p06Var.write(qkbVar.j(qkbVar.n[i2]), 0, 4);
                                p06Var.write(qkbVar.k(qkbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    p06Var.write(qkbVar.k(jArr2[i5][7]), 0, 8);
                                    p06Var.write(qkbVar.k(jArr[i5][7]), 0, 8);
                                    p06Var.write(qkbVar.j(iArr2[i5][7]), 0, 4);
                                    p06Var.write(qkbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(p06Var.a, 0, p06Var.b);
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
                plb plbVar = (plb) this.b;
                View view = plbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                plbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((dvb) this.b).P0 = false;
                return;
            case 6:
                qpb qpbVar = (qpb) this.b;
                qpbVar.b = false;
                qpbVar.invalidate();
                return;
            case 7:
                rqb rqbVar = (rqb) this.b;
                TreeMap treeMap = rqbVar.t;
                if (!rqbVar.i && (nqbVar = rqbVar.y) != null && rqbVar.m >= 0) {
                    int b2 = rqb.b(nqbVar.mo26get());
                    boolean z4 = rqbVar.n;
                    int i6 = rqbVar.m;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, rqbVar.d) + b2) : i6 == b2) {
                        cn.h3(this, 100L);
                        return;
                    }
                    rk4.b("Dictation: captions: chunk " + rqbVar.m + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = rqbVar.o;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        rqbVar.o = null;
                        return;
                    } else if (!rqbVar.n && (epbVar = rqbVar.I) != null) {
                        epbVar.run();
                        rqbVar.I = null;
                        iqb iqbVar = (iqb) treeMap.get(Integer.valueOf(rqbVar.m));
                        if (iqbVar != null && !iqbVar.c) {
                            treeMap.remove(Integer.valueOf(rqbVar.m));
                        }
                        rqbVar.m = -1;
                        rqbVar.A = false;
                        rqbVar.q();
                        rqbVar.o();
                        return;
                    } else {
                        cn.h3(this, 100L);
                        return;
                    }
                }
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    d7c.k();
                    d7c.n();
                    d7c.p();
                    d7c.j(false, false);
                    f8c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 9:
                obc obcVar = (obc) this.b;
                View view2 = obcVar.a;
                if (obcVar.j) {
                    float e3 = obcVar.e();
                    if (obcVar.d && e3 != 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        obcVar.k = uptimeMillis;
                        float f4 = obcVar.f;
                        float i7 = Utilities.i(bs1.f(e3, 1.0f, ((float) Math.min(uptimeMillis - obcVar.k, 32L)) / 1000.0f, f4), 0.0f, 1.0f - obcVar.e);
                        obcVar.f = i7;
                        float f5 = i7 - f4;
                        if (f5 != 0.0f) {
                            obcVar.q = f4;
                            p0c p0cVar = obcVar.b;
                            float f6 = (-f5) * obcVar.c.c * obcVar.i;
                            switch (p0cVar.a) {
                                case 5:
                                    acc accVar = (acc) p0cVar.b;
                                    float f7 = accVar.k1;
                                    obc obcVar2 = accVar.z1;
                                    accVar.b(f7, f6 / obcVar2.a(), true);
                                    accVar.j();
                                    if (obcVar2.d && accVar.q(accVar.l1)) {
                                        obcVar2.d(accVar.D1, true);
                                    }
                                    accVar.y();
                                    break;
                                default:
                                    g2d g2dVar = (g2d) p0cVar.b;
                                    g2dVar.b(g2dVar.y);
                                    g2dVar.f();
                                    g2dVar.O.d(g2dVar.e(), true);
                                    g2dVar.m();
                                    break;
                            }
                            obcVar.q = Float.NaN;
                        }
                        if (obcVar.f == f4) {
                            obcVar.j = false;
                            return;
                        }
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                    obcVar.j = false;
                    return;
                }
                return;
            case 10:
                qgc qgcVar = (qgc) this.b;
                qgcVar.J.setVisibility(0);
                qgcVar.J.setAlpha(0.0f);
                qgcVar.J.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 12:
                svc svcVar = (svc) this.b;
                String str = svcVar.h2;
                if (str != null) {
                    if (svcVar.p2 >= 0) {
                        ConnectionsManager.getInstance(svcVar.a).cancelRequest(svcVar.p2, true);
                        svcVar.p2 = -1;
                    }
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    svcVar.p2 = ConnectionsManager.getInstance(svcVar.a).sendRequest(tLMethod_contacts_search, new aja(svcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                c1d c1dVar = (c1d) this.b;
                if (c1dVar.d && (id8Var = c1dVar.f) != null && id8Var.isAttachedToWindow()) {
                    c1dVar.k();
                    PhotoViewer photoViewer = c1dVar.a.a;
                    a1d a1dVar = photoViewer.J2;
                    if (a1dVar != null) {
                        j2 = a1dVar.S();
                    }
                    rqb rqbVar2 = c1dVar.b;
                    if (rqbVar2 != null) {
                        rqbVar2.m(j2);
                    }
                    if (c1dVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < c1dVar.g.size()) {
                                oqb oqbVar2 = (oqb) c1dVar.g.get(i8);
                                if (j2 >= oqbVar2.a && j2 < oqbVar2.b) {
                                    oqbVar = oqbVar2;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    z3 = (oqbVar == null || TextUtils.isEmpty(oqbVar.c)) ? false : false;
                    if (z3) {
                        if (oqbVar != c1dVar.h || !TextUtils.equals(oqbVar.c, c1dVar.f.getText())) {
                            c1dVar.h = oqbVar;
                            c1dVar.f.setText(oqbVar.c);
                        }
                        c1dVar.f.setSpokenWords(oqbVar.d);
                        c1dVar.f.B(j2);
                    }
                    if (z3 != c1dVar.i) {
                        c1dVar.i = z3;
                        c1dVar.f.animate().cancel();
                        ViewPropertyAnimator animate = c1dVar.f.animate();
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
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - cn.M(8.0f);
                    it8 it8Var = photoViewer.l3;
                    if (it8Var != null && it8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    gs8 gs8Var = photoViewer.X1;
                    if (gs8Var != null && photoViewer.d2 != null && gs8Var.getVisibility() == 0 && (us8Var = photoViewer.U1) != null && us8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - cn.M(8.0f)) - photoViewer.i0.getHeight();
                    if (c1dVar.f.getTranslationY() != M) {
                        c1dVar.f.setTranslationY(M);
                    }
                    c1dVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                y3d y3dVar = (y3d) this.b;
                y3dVar.setScrollState(0);
                y3dVar.s();
                return;
            case 15:
                n4d n4dVar = (n4d) this.b;
                if (n4dVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f8 = (((float) elapsedRealtime) / 200.0f) + n4dVar.j0;
                    n4dVar.j0 = f8;
                    n4dVar.setAnimationIdicatorProgress(n4dVar.e0.getInterpolation(f8));
                    float f9 = n4dVar.j0;
                    if (f9 > 1.0f) {
                        n4dVar.j0 = 1.0f;
                        f9 = 1.0f;
                    }
                    if (f9 < 1.0f) {
                        cn.g3(n4dVar.m0);
                        return;
                    }
                    n4dVar.N = false;
                    n4dVar.setEnabled(true);
                    m4d m4dVar = n4dVar.H;
                    if (m4dVar != null) {
                        m4dVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                a7d a7dVar = (a7d) this.b;
                sc1 sc1Var = a7dVar.b;
                if (sc1Var != null) {
                    sc1Var.b();
                }
                long c = mc1.c();
                boolean a = sc1.a(VoIPService.getSharedInstance());
                if (c != a7dVar.c || a != a7dVar.d) {
                    a7dVar.c = c;
                    a7dVar.d = a;
                    lu8 lu8Var = a7dVar.a;
                    if (lu8Var != null) {
                        lu8Var.e();
                    }
                }
                cn.h3(this, 500L);
                return;
            case 17:
                ycd ycdVar = (ycd) this.b;
                if (ycdVar.a != null && ycdVar.e != null) {
                    ycdVar.p1();
                    if (ycdVar.s) {
                        ycdVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                edd eddVar = (edd) this.b;
                ndd nddVar = eddVar.K;
                if (eddVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (nddVar.a) {
                        long j3 = nddVar.j;
                        if (j3 == 0) {
                            nddVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            nddVar.j = nanoTime;
                            if (nddVar.i - nddVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f10 = nddVar.d;
                                nddVar.d = pl4.z(nddVar.b, f10, exp, f10);
                                float f11 = nddVar.e;
                                nddVar.e = pl4.z(nddVar.c, f11, exp, f11);
                            }
                        }
                    }
                    if (nddVar.a) {
                        f2 = bxb.z(nddVar.b, nddVar.d, 15.0f, -15.0f);
                    } else {
                        f2 = 0.0f;
                    }
                    eddVar.O = f2;
                    if (nddVar.a) {
                        f3 = bxb.z(nddVar.c, nddVar.e, 15.0f, -15.0f);
                    }
                    float c2 = edd.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f12 = eddVar.P;
                    float z5 = pl4.z(eddVar.O, f12, 1.0f, f12);
                    eddVar.P = z5;
                    float f13 = eddVar.Q;
                    float z6 = pl4.z(c2, f13, 1.0f, f13);
                    eddVar.Q = z6;
                    float f14 = eddVar.i0;
                    eddVar.b((z5 * f14) + eddVar.R + eddVar.h0, (z6 * f14) + eddVar.S);
                    eddVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                dmd dmdVar = (dmd) this.b;
                qh7 qh7Var = dmdVar.n;
                if (qh7Var != null && dmdVar.getParentActivity() != null && dmdVar.s != null) {
                    cq7.w1(dmd.g0(dmdVar)).V4(6, 0, qh7.E0(qh7Var.k), 0L, null);
                    cn.h3(dmdVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (gnd.h.remove(this)) {
                    cn.r(this);
                    ((vo1) this.b).run();
                    return;
                }
                return;
            case 21:
                usd usdVar = (usd) this.b;
                ac5 ac5Var = usdVar.d;
                Context context = usdVar.c;
                ac5Var.getClass();
                if (!uc5.a.getAndSet(true)) {
                    try {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(10436);
                            return;
                        }
                        return;
                    } catch (SecurityException e4) {
                        Log.d("GooglePlayServicesUtil", "Suppressing Security Exception %s in cancelAvailabilityErrorNotifications.", e4);
                        return;
                    }
                }
                return;
            case 22:
                ((ftd) this.b).a();
                return;
            case 23:
                vb5 vb5Var = ((ftd) ((kkd) this.b).b).b;
                vb5Var.d(vb5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((ttd) this.b).k.b(new tx2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                xud xudVar = (xud) this.b;
                ReentrantLock reentrantLock = xudVar.o;
                reentrantLock.lock();
                try {
                    xudVar.j();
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
                f1e f1eVar = (f1e) this.b;
                synchronized (f1e.i) {
                    if (f1eVar.d()) {
                        f1eVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public l2b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public l2b(qud qudVar, re reVar) {
        this.a = (byte) 25;
        this.b = reVar;
    }
}
