package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class d3b implements Runnable {
    public final byte a;
    public final Object b;

    public d3b(ief iefVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(iefVar);
        this.b = iefVar;
    }

    private final void a() {
        ive iveVar = (ive) this.b;
        synchronized (iveVar.a) {
            if (!iveVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(iveVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            iveVar.d();
            if (!iveVar.b()) {
                return;
            }
            iveVar.c = 1;
            iveVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        frb frbVar;
        lpb lpbVar;
        e9 e9Var;
        de8 de8Var;
        qt8 qt8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        grb grbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                e3b e3bVar = shutterButton.e;
                if (e3bVar != null) {
                    final o82 o82Var = (o82) e3bVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o82Var.e;
                    t42 t42Var = chatAttachAlertPhotoLayout.d;
                    z82 z82Var = chatAttachAlertPhotoLayout.j0;
                    byte b = t42Var.c2;
                    e eVar = t42Var.n1;
                    if ((b == 2 || (eVar instanceof rx1)) && !chatAttachAlertPhotoLayout.H0 && !t42Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !t42Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                ayb.v(null, 2131749197, new x51(chatAttachAlertPhotoLayout.h0, o82Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.k0[i].animate().alpha(0.0f).translationX(an.M(30.0f)).setDuration(150L).setInterpolator(d93.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-an.M(30.0f)).setDuration(150L);
                                d93 d93Var = d93.f;
                                duration.setInterpolator(d93Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(d93Var).start();
                                e eVar2 = t42Var.n1;
                                if ((eVar2 instanceof rx1) && ((rx1) eVar2).B()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                o82Var.a = an.t0(z);
                                an.W3(z82Var, true);
                                z82Var.setText(an.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        o82 o82Var2 = o82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(an.h0(i2, true, false));
                                                    an.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                an.i3(o82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                an.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = o82Var.a;
                                if (t42Var.c2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ue1(o82Var, (byte) 18), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        o82 o82Var2 = o82Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o82Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i2;
                                                    chatAttachAlertPhotoLayout2.j0.setText(an.h0(i2, true, false));
                                                    an.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                an.i3(o82Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(f3b.b);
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
                neb nebVar = (neb) this.b;
                try {
                    meb mebVar = nebVar.a;
                    if (mebVar != null) {
                        mebVar.g();
                        nebVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
                ((elb) this.b).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                ilb ilbVar = (ilb) this.b;
                int[][] iArr = ilbVar.f;
                int[][] iArr2 = ilbVar.e;
                long[][] jArr = ilbVar.d;
                long[][] jArr2 = ilbVar.c;
                RandomAccessFile randomAccessFile = ilbVar.r;
                l06 l06Var = ilbVar.s;
                if (Math.abs(currentTimeMillis - ilbVar.b) >= 2000) {
                    ilbVar.b = currentTimeMillis;
                    try {
                        l06Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    l06Var.write(ilbVar.k(jArr2[i2][i4]), 0, 8);
                                    l06Var.write(ilbVar.k(jArr[i2][i4]), 0, 8);
                                    l06Var.write(ilbVar.j(iArr2[i2][i4]), 0, 4);
                                    l06Var.write(ilbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                l06Var.write(ilbVar.j(ilbVar.n[i2]), 0, 4);
                                l06Var.write(ilbVar.k(ilbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    l06Var.write(ilbVar.k(jArr2[i5][7]), 0, 8);
                                    l06Var.write(ilbVar.k(jArr[i5][7]), 0, 8);
                                    l06Var.write(ilbVar.j(iArr2[i5][7]), 0, 4);
                                    l06Var.write(ilbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(l06Var.a, 0, l06Var.b);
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
                hmb hmbVar = (hmb) this.b;
                View view = hmbVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                hmbVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((uvb) this.b).P0 = false;
                return;
            case 6:
                iqb iqbVar = (iqb) this.b;
                iqbVar.b = false;
                iqbVar.invalidate();
                return;
            case 7:
                jrb jrbVar = (jrb) this.b;
                TreeMap treeMap = jrbVar.t;
                if (!jrbVar.i && (frbVar = jrbVar.y) != null && jrbVar.m >= 0) {
                    int b2 = jrb.b(frbVar.get());
                    boolean z4 = jrbVar.n;
                    int i6 = jrbVar.m;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, jrbVar.d) + b2) : i6 == b2) {
                        an.i3(this, 100L);
                        return;
                    }
                    mk4.b("Dictation: captions: chunk " + jrbVar.m + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = jrbVar.o;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        jrbVar.o = null;
                        return;
                    } else if (!jrbVar.n && (lpbVar = jrbVar.I) != null) {
                        lpbVar.run();
                        jrbVar.I = null;
                        arb arbVar = (arb) treeMap.get(Integer.valueOf(jrbVar.m));
                        if (arbVar != null && !arbVar.c) {
                            treeMap.remove(Integer.valueOf(jrbVar.m));
                        }
                        jrbVar.m = -1;
                        jrbVar.A = false;
                        jrbVar.q();
                        jrbVar.o();
                        return;
                    } else {
                        an.i3(this, 100L);
                        return;
                    }
                }
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    ord.k();
                    ord.n();
                    ord.p();
                    ord.j(false, false);
                    qsd.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 9:
                dwd dwdVar = (dwd) this.b;
                View view2 = dwdVar.a;
                if (dwdVar.j) {
                    float e3 = dwdVar.e();
                    if (dwdVar.d && e3 != 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        dwdVar.k = uptimeMillis;
                        float f4 = dwdVar.f;
                        float i7 = Utilities.i(xr1.f(e3, 1.0f, ((float) Math.min(uptimeMillis - dwdVar.k, 32L)) / 1000.0f, f4), 0.0f, 1.0f - dwdVar.e);
                        dwdVar.f = i7;
                        float f5 = i7 - f4;
                        if (f5 != 0.0f) {
                            dwdVar.q = f4;
                            ryb rybVar = dwdVar.b;
                            float f6 = (-f5) * dwdVar.c.c * dwdVar.i;
                            switch (rybVar.a) {
                                case 7:
                                    owd owdVar = (owd) rybVar.b;
                                    float f7 = owdVar.k1;
                                    dwd dwdVar2 = owdVar.z1;
                                    owdVar.b(f7, f6 / dwdVar2.a(), true);
                                    owdVar.j();
                                    if (dwdVar2.d && owdVar.q(owdVar.l1)) {
                                        dwdVar2.d(owdVar.D1, true);
                                    }
                                    owdVar.y();
                                    break;
                                default:
                                    xme xmeVar = (xme) rybVar.b;
                                    xmeVar.b(xmeVar.y);
                                    xmeVar.f();
                                    xmeVar.O.d(xmeVar.e(), true);
                                    xmeVar.m();
                                    break;
                            }
                            dwdVar.q = Float.NaN;
                        }
                        if (dwdVar.f == f4) {
                            dwdVar.j = false;
                            return;
                        }
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                    dwdVar.j = false;
                    return;
                }
                return;
            case 10:
                d1e d1eVar = (d1e) this.b;
                d1eVar.J.setVisibility(0);
                d1eVar.J.setAlpha(0.0f);
                d1eVar.J.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.N) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 12:
                gge ggeVar = (gge) this.b;
                String str = ggeVar.h2;
                if (str != null) {
                    if (ggeVar.p2 >= 0) {
                        ConnectionsManager.getInstance(ggeVar.a).cancelRequest(ggeVar.p2, true);
                        ggeVar.p2 = -1;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str;
                    ggeVar.p2 = ConnectionsManager.getInstance(ggeVar.a).sendRequest(tLMethod, new sja(ggeVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                tle tleVar = (tle) this.b;
                if (tleVar.d && (de8Var = tleVar.f) != null && de8Var.isAttachedToWindow()) {
                    tleVar.k();
                    PhotoViewer photoViewer = tleVar.a.a;
                    rle rleVar = photoViewer.J2;
                    if (rleVar != null) {
                        j2 = rleVar.S();
                    }
                    jrb jrbVar2 = tleVar.b;
                    if (jrbVar2 != null) {
                        jrbVar2.m(j2);
                    }
                    if (tleVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < tleVar.g.size()) {
                                grb grbVar2 = (grb) tleVar.g.get(i8);
                                if (j2 >= grbVar2.a && j2 < grbVar2.b) {
                                    grbVar = grbVar2;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    z3 = (grbVar == null || TextUtils.isEmpty(grbVar.c)) ? false : false;
                    if (z3) {
                        if (grbVar != tleVar.h || !TextUtils.equals(grbVar.c, tleVar.f.getText())) {
                            tleVar.h = grbVar;
                            tleVar.f.setText(grbVar.c);
                        }
                        tleVar.f.setSpokenWords(grbVar.d);
                        tleVar.f.B(j2);
                    }
                    if (z3 != tleVar.i) {
                        tleVar.i = z3;
                        tleVar.f.animate().cancel();
                        ViewPropertyAnimator animate = tleVar.f.animate();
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
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - an.M(8.0f);
                    eu8 eu8Var = photoViewer.l3;
                    if (eu8Var != null && eu8Var.getVisibility() == 0) {
                        height = an.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    ct8 ct8Var = photoViewer.X1;
                    if (ct8Var != null && photoViewer.d2 != null && ct8Var.getVisibility() == 0 && (qt8Var = photoViewer.U1) != null && qt8Var.getVisibility() == 0) {
                        height = an.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    for (int i9 = 0; i9 < photoViewer.i0.getChildCount(); i9++) {
                        View childAt = photoViewer.i0.getChildAt(i9);
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) childAt;
                            if (viewGroup.getChildCount() > 0) {
                                View childAt2 = viewGroup.getChildAt(0);
                                if ((childAt2 instanceof u41) && !((u41) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                    float y = childAt2.getY() + childAt.getY();
                                    if (y < photoViewer.i0.getHeight()) {
                                        height = Math.min(height, y);
                                    }
                                }
                            }
                        }
                    }
                    float M = (height - an.M(8.0f)) - photoViewer.i0.getHeight();
                    if (tleVar.f.getTranslationY() != M) {
                        tleVar.f.setTranslationY(M);
                    }
                    tleVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                poe poeVar = (poe) this.b;
                poeVar.setScrollState(0);
                poeVar.s();
                return;
            case 15:
                epe epeVar = (epe) this.b;
                if (epeVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f8 = (((float) elapsedRealtime) / 200.0f) + epeVar.j0;
                    epeVar.j0 = f8;
                    epeVar.setAnimationIdicatorProgress(epeVar.e0.getInterpolation(f8));
                    float f9 = epeVar.j0;
                    if (f9 > 1.0f) {
                        epeVar.j0 = 1.0f;
                        f9 = 1.0f;
                    }
                    if (f9 < 1.0f) {
                        an.h3(epeVar.m0);
                        return;
                    }
                    epeVar.N = false;
                    epeVar.setEnabled(true);
                    dpe dpeVar = epeVar.H;
                    if (dpeVar != null) {
                        dpeVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                tre treVar = (tre) this.b;
                oc1 oc1Var = treVar.b;
                if (oc1Var != null) {
                    oc1Var.b();
                }
                long c = ic1.c();
                boolean a = oc1.a(VoIPService.getSharedInstance());
                if (c != treVar.c || a != treVar.d) {
                    treVar.c = c;
                    treVar.d = a;
                    hv8 hv8Var = treVar.a;
                    if (hv8Var != null) {
                        hv8Var.e();
                    }
                }
                an.i3(this, 500L);
                return;
            case 17:
                pxe pxeVar = (pxe) this.b;
                if (pxeVar.a != null && pxeVar.e != null) {
                    pxeVar.p1();
                    if (pxeVar.s) {
                        pxeVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                vxe vxeVar = (vxe) this.b;
                fye fyeVar = vxeVar.K;
                if (vxeVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (fyeVar.a) {
                        long j3 = fyeVar.j;
                        if (j3 == 0) {
                            fyeVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            fyeVar.j = nanoTime;
                            if (fyeVar.i - fyeVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f10 = fyeVar.d;
                                fyeVar.d = kl4.z(fyeVar.b, f10, exp, f10);
                                float f11 = fyeVar.e;
                                fyeVar.e = kl4.z(fyeVar.c, f11, exp, f11);
                            }
                        }
                    }
                    if (fyeVar.a) {
                        f2 = ayb.z(fyeVar.b, fyeVar.d, 15.0f, -15.0f);
                    } else {
                        f2 = 0.0f;
                    }
                    vxeVar.O = f2;
                    if (fyeVar.a) {
                        f3 = ayb.z(fyeVar.c, fyeVar.e, 15.0f, -15.0f);
                    }
                    float c2 = vxe.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f12 = vxeVar.P;
                    float z5 = kl4.z(vxeVar.O, f12, 1.0f, f12);
                    vxeVar.P = z5;
                    float f13 = vxeVar.Q;
                    float z6 = kl4.z(c2, f13, 1.0f, f13);
                    vxeVar.Q = z6;
                    float f14 = vxeVar.i0;
                    vxeVar.b((z5 * f14) + vxeVar.R + vxeVar.h0, (z6 * f14) + vxeVar.S);
                    vxeVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                r6f r6fVar = (r6f) this.b;
                vh7 vh7Var = r6fVar.n;
                if (vh7Var != null && r6fVar.getParentActivity() != null && r6fVar.s != null) {
                    kq7.w1(r6f.h0(r6fVar)).W4(6, 0, vh7.E0(vh7Var.k), 0L, null);
                    an.i3(r6fVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (v7f.h.remove(this)) {
                    an.r(this);
                    ((ro1) this.b).run();
                    return;
                }
                return;
            case 21:
                jdf jdfVar = (jdf) this.b;
                xb5 xb5Var = jdfVar.d;
                Context context = jdfVar.c;
                xb5Var.getClass();
                if (!rc5.a.getAndSet(true)) {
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
                ((udf) this.b).a();
                return;
            case 23:
                sb5 sb5Var = ((udf) ((c89) this.b).b).b;
                sb5Var.d(sb5Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((ief) this.b).k.b(new nx2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                mff mffVar = (mff) this.b;
                ReentrantLock reentrantLock = mffVar.o;
                reentrantLock.lock();
                try {
                    mffVar.j();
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
                vlf vlfVar = (vlf) this.b;
                synchronized (vlf.i) {
                    if (vlfVar.d()) {
                        vlfVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public d3b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public d3b(fff fffVar, re reVar) {
        this.a = (byte) 25;
        this.b = reVar;
    }
}
