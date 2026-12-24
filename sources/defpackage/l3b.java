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
public final class l3b implements Runnable {
    public final byte a;
    public final Object b;

    public l3b(cvd cvdVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(cvdVar);
        this.b = cvdVar;
    }

    private final void a() {
        bcd bcdVar = (bcd) this.b;
        synchronized (bcdVar.a) {
            if (!bcdVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(bcdVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            bcdVar.d();
            if (!bcdVar.b()) {
                return;
            }
            bcdVar.c = 1;
            bcdVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        mrb mrbVar;
        rpb rpbVar;
        e9 e9Var;
        ie8 ie8Var;
        ut8 ut8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        nrb nrbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                m3b m3bVar = shutterButton.e;
                if (m3bVar != null) {
                    final v82 v82Var = (v82) m3bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v82Var.e;
                    a52 a52Var = chatAttachAlertPhotoLayout.d;
                    g92 g92Var = chatAttachAlertPhotoLayout.j0;
                    byte b = a52Var.c2;
                    e eVar = a52Var.n1;
                    if ((b == 2 || (eVar instanceof yx1)) && !chatAttachAlertPhotoLayout.H0 && !a52Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !a52Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                xyb.v(null, 2131749194, new d61(chatAttachAlertPhotoLayout.h0, v82Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.k0[i].animate().alpha(0.0f).translationX(cn.M(30.0f)).setDuration(150L).setInterpolator(m93.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-cn.M(30.0f)).setDuration(150L);
                                m93 m93Var = m93.f;
                                duration.setInterpolator(m93Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(m93Var).start();
                                e eVar2 = a52Var.n1;
                                if ((eVar2 instanceof yx1) && ((yx1) eVar2).B()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                v82Var.a = cn.t0(z);
                                cn.V3(g92Var, true);
                                g92Var.setText(cn.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        v82 v82Var2 = v82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i2, true, false));
                                                    cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cn.h3(v82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                cn.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = v82Var.a;
                                if (a52Var.c2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new af1(v82Var, (byte) 18), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        v82 v82Var2 = v82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = v82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(cn.h0(i2, true, false));
                                                    cn.h3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                cn.h3(v82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(n3b.b);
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
                teb tebVar = (teb) this.b;
                try {
                    seb sebVar = tebVar.a;
                    if (sebVar != null) {
                        sebVar.g();
                        tebVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
                ((llb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                plb plbVar = (plb) this.b;
                int[][] iArr = plbVar.f;
                int[][] iArr2 = plbVar.e;
                long[][] jArr = plbVar.d;
                long[][] jArr2 = plbVar.c;
                RandomAccessFile randomAccessFile = plbVar.r;
                t06 t06Var = plbVar.s;
                if (Math.abs(currentTimeMillis - plbVar.b) >= 2000) {
                    plbVar.b = currentTimeMillis;
                    try {
                        t06Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    t06Var.write(plbVar.k(jArr2[i2][i4]), 0, 8);
                                    t06Var.write(plbVar.k(jArr[i2][i4]), 0, 8);
                                    t06Var.write(plbVar.j(iArr2[i2][i4]), 0, 4);
                                    t06Var.write(plbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                t06Var.write(plbVar.j(plbVar.n[i2]), 0, 4);
                                t06Var.write(plbVar.k(plbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    t06Var.write(plbVar.k(jArr2[i5][7]), 0, 8);
                                    t06Var.write(plbVar.k(jArr[i5][7]), 0, 8);
                                    t06Var.write(plbVar.j(iArr2[i5][7]), 0, 4);
                                    t06Var.write(plbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(t06Var.a, 0, t06Var.b);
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
                omb ombVar = (omb) this.b;
                View view = ombVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                ombVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((bwb) this.b).P0 = false;
                return;
            case 6:
                pqb pqbVar = (pqb) this.b;
                pqbVar.b = false;
                pqbVar.invalidate();
                return;
            case 7:
                qrb qrbVar = (qrb) this.b;
                TreeMap treeMap = qrbVar.t;
                if (!qrbVar.i && (mrbVar = qrbVar.y) != null && qrbVar.m >= 0) {
                    int b2 = qrb.b(mrbVar.get());
                    boolean z4 = qrbVar.n;
                    int i6 = qrbVar.m;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, qrbVar.d) + b2) : i6 == b2) {
                        cn.h3(this, 100L);
                        return;
                    }
                    tk4.b("Dictation: captions: chunk " + qrbVar.m + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = qrbVar.o;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        qrbVar.o = null;
                        return;
                    } else if (!qrbVar.n && (rpbVar = qrbVar.I) != null) {
                        rpbVar.run();
                        qrbVar.I = null;
                        hrb hrbVar = (hrb) treeMap.get(Integer.valueOf(qrbVar.m));
                        if (hrbVar != null && !hrbVar.c) {
                            treeMap.remove(Integer.valueOf(qrbVar.m));
                        }
                        qrbVar.m = -1;
                        qrbVar.A = false;
                        qrbVar.q();
                        qrbVar.o();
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
                    l8c.k();
                    l8c.n();
                    l8c.p();
                    l8c.j(false, false);
                    n9c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.O1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 9:
                zcc zccVar = (zcc) this.b;
                View view2 = zccVar.a;
                if (zccVar.j) {
                    float e3 = zccVar.e();
                    if (zccVar.d && e3 != 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        zccVar.k = uptimeMillis;
                        float f4 = zccVar.f;
                        float i7 = Utilities.i(ds1.f(e3, 1.0f, ((float) Math.min(uptimeMillis - zccVar.k, 32L)) / 1000.0f, f4), 0.0f, 1.0f - zccVar.e);
                        zccVar.f = i7;
                        float f5 = i7 - f4;
                        if (f5 != 0.0f) {
                            zccVar.q = f4;
                            jzb jzbVar = zccVar.b;
                            float f6 = (-f5) * zccVar.c.c * zccVar.i;
                            switch (jzbVar.a) {
                                case 6:
                                    kdc kdcVar = (kdc) jzbVar.b;
                                    float f7 = kdcVar.k1;
                                    zcc zccVar2 = kdcVar.z1;
                                    kdcVar.b(f7, f6 / zccVar2.a(), true);
                                    kdcVar.j();
                                    if (zccVar2.d && kdcVar.q(kdcVar.l1)) {
                                        zccVar2.d(kdcVar.D1, true);
                                    }
                                    kdcVar.y();
                                    break;
                                default:
                                    r3d r3dVar = (r3d) jzbVar.b;
                                    r3dVar.b(r3dVar.y);
                                    r3dVar.f();
                                    r3dVar.O.d(r3dVar.e(), true);
                                    r3dVar.m();
                                    break;
                            }
                            zccVar.q = Float.NaN;
                        }
                        if (zccVar.f == f4) {
                            zccVar.j = false;
                            return;
                        }
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                    zccVar.j = false;
                    return;
                }
                return;
            case 10:
                aic aicVar = (aic) this.b;
                aicVar.J.setVisibility(0);
                aicVar.J.setAlpha(0.0f);
                aicVar.J.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 12:
                bxc bxcVar = (bxc) this.b;
                String str = bxcVar.h2;
                if (str != null) {
                    if (bxcVar.p2 >= 0) {
                        ConnectionsManager.getInstance(bxcVar.a).cancelRequest(bxcVar.p2, true);
                        bxcVar.p2 = -1;
                    }
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    bxcVar.p2 = ConnectionsManager.getInstance(bxcVar.a).sendRequest(tLMethod_contacts_search, new aka(bxcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                o2d o2dVar = (o2d) this.b;
                if (o2dVar.d && (ie8Var = o2dVar.f) != null && ie8Var.isAttachedToWindow()) {
                    o2dVar.k();
                    PhotoViewer photoViewer = o2dVar.a.a;
                    m2d m2dVar = photoViewer.J2;
                    if (m2dVar != null) {
                        j2 = m2dVar.S();
                    }
                    qrb qrbVar2 = o2dVar.b;
                    if (qrbVar2 != null) {
                        qrbVar2.m(j2);
                    }
                    if (o2dVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < o2dVar.g.size()) {
                                nrb nrbVar2 = (nrb) o2dVar.g.get(i8);
                                if (j2 >= nrbVar2.a && j2 < nrbVar2.b) {
                                    nrbVar = nrbVar2;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    z3 = (nrbVar == null || TextUtils.isEmpty(nrbVar.c)) ? false : false;
                    if (z3) {
                        if (nrbVar != o2dVar.h || !TextUtils.equals(nrbVar.c, o2dVar.f.getText())) {
                            o2dVar.h = nrbVar;
                            o2dVar.f.setText(nrbVar.c);
                        }
                        o2dVar.f.setSpokenWords(nrbVar.d);
                        o2dVar.f.B(j2);
                    }
                    if (z3 != o2dVar.i) {
                        o2dVar.i = z3;
                        o2dVar.f.animate().cancel();
                        ViewPropertyAnimator animate = o2dVar.f.animate();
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
                    iu8 iu8Var = photoViewer.l3;
                    if (iu8Var != null && iu8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    gt8 gt8Var = photoViewer.X1;
                    if (gt8Var != null && photoViewer.d2 != null && gt8Var.getVisibility() == 0 && (ut8Var = photoViewer.U1) != null && ut8Var.getVisibility() == 0) {
                        height = cn.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - cn.M(8.0f)) - photoViewer.i0.getHeight();
                    if (o2dVar.f.getTranslationY() != M) {
                        o2dVar.f.setTranslationY(M);
                    }
                    o2dVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                j5d j5dVar = (j5d) this.b;
                j5dVar.setScrollState(0);
                j5dVar.s();
                return;
            case 15:
                y5d y5dVar = (y5d) this.b;
                if (y5dVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f8 = (((float) elapsedRealtime) / 200.0f) + y5dVar.j0;
                    y5dVar.j0 = f8;
                    y5dVar.setAnimationIdicatorProgress(y5dVar.e0.getInterpolation(f8));
                    float f9 = y5dVar.j0;
                    if (f9 > 1.0f) {
                        y5dVar.j0 = 1.0f;
                        f9 = 1.0f;
                    }
                    if (f9 < 1.0f) {
                        cn.g3(y5dVar.m0);
                        return;
                    }
                    y5dVar.N = false;
                    y5dVar.setEnabled(true);
                    x5d x5dVar = y5dVar.H;
                    if (x5dVar != null) {
                        x5dVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                l8d l8dVar = (l8d) this.b;
                uc1 uc1Var = l8dVar.b;
                if (uc1Var != null) {
                    uc1Var.b();
                }
                long c = oc1.c();
                boolean a = uc1.a(VoIPService.getSharedInstance());
                if (c != l8dVar.c || a != l8dVar.d) {
                    l8dVar.c = c;
                    l8dVar.d = a;
                    lv8 lv8Var = l8dVar.a;
                    if (lv8Var != null) {
                        lv8Var.e();
                    }
                }
                cn.h3(this, 500L);
                return;
            case 17:
                ied iedVar = (ied) this.b;
                if (iedVar.a != null && iedVar.e != null) {
                    iedVar.m1();
                    if (iedVar.s) {
                        iedVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                oed oedVar = (oed) this.b;
                yed yedVar = oedVar.K;
                if (oedVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (yedVar.a) {
                        long j3 = yedVar.j;
                        if (j3 == 0) {
                            yedVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            yedVar.j = nanoTime;
                            if (yedVar.i - yedVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f10 = yedVar.d;
                                yedVar.d = rl4.z(yedVar.b, f10, exp, f10);
                                float f11 = yedVar.e;
                                yedVar.e = rl4.z(yedVar.c, f11, exp, f11);
                            }
                        }
                    }
                    if (yedVar.a) {
                        f2 = xyb.z(yedVar.b, yedVar.d, 15.0f, -15.0f);
                    } else {
                        f2 = 0.0f;
                    }
                    oedVar.O = f2;
                    if (yedVar.a) {
                        f3 = xyb.z(yedVar.c, yedVar.e, 15.0f, -15.0f);
                    }
                    float c2 = oed.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f12 = oedVar.P;
                    float z5 = rl4.z(oedVar.O, f12, 1.0f, f12);
                    oedVar.P = z5;
                    float f13 = oedVar.Q;
                    float z6 = rl4.z(c2, f13, 1.0f, f13);
                    oedVar.Q = z6;
                    float f14 = oedVar.i0;
                    oedVar.b((z5 * f14) + oedVar.R + oedVar.h0, (z6 * f14) + oedVar.S);
                    oedVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                lnd lndVar = (lnd) this.b;
                fi7 fi7Var = lndVar.n;
                if (fi7Var != null && lndVar.getParentActivity() != null && lndVar.s != null) {
                    pq7.v1(lnd.g0(lndVar)).U4(6, 0, fi7.E0(fi7Var.k), 0L, null);
                    cn.h3(lndVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (ood.h.remove(this)) {
                    cn.r(this);
                    ((xo1) this.b).run();
                    return;
                }
                return;
            case 21:
                dud dudVar = (dud) this.b;
                dc5 dc5Var = dudVar.d;
                Context context = dudVar.c;
                dc5Var.getClass();
                if (!xc5.a.getAndSet(true)) {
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
                ((oud) this.b).a();
                return;
            case 23:
                yb5 yb5Var = ((oud) ((tld) this.b).b).b;
                yb5Var.d(yb5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((cvd) this.b).k.b(new vx2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                gwd gwdVar = (gwd) this.b;
                ReentrantLock reentrantLock = gwdVar.o;
                reentrantLock.lock();
                try {
                    gwdVar.j();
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
                o2e o2eVar = (o2e) this.b;
                synchronized (o2e.i) {
                    if (o2eVar.d()) {
                        o2eVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public l3b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public l3b(zvd zvdVar, re reVar) {
        this.a = (byte) 25;
        this.b = reVar;
    }
}
