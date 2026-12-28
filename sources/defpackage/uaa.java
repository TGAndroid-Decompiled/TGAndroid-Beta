package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import j$.util.Objects;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
public final class uaa implements Runnable {
    public final byte a;
    public final Object b;

    public uaa(s4g s4gVar) {
        this.a = (byte) 28;
        Objects.requireNonNull(s4gVar);
        this.b = s4gVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        vfb vfbVar;
        oeb oebVar;
        c9 c9Var;
        j68 j68Var;
        gl8 gl8Var;
        float f;
        long j;
        float f2;
        byte b = this.a;
        long j2 = 0;
        float f3 = 0.0f;
        wfb wfbVar = null;
        boolean z3 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                waa waaVar = (waa) obj;
                String str = waaVar.h2;
                if (str != null) {
                    waaVar.W0(waaVar.l2, str, false);
                    return;
                }
                return;
            case 1:
                eda edaVar = (eda) obj;
                edaVar.a();
                RectF rectF = edaVar.r;
                edaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                nm.i3(edaVar.H, 1000L);
                return;
            case 2:
                kna knaVar = (kna) obj;
                fh0 fh0Var = knaVar.b;
                if (fh0Var == null) {
                    fh0Var = new fh0(knaVar, (byte) 4);
                    knaVar.b = fh0Var;
                }
                int i = knaVar.c + 1;
                knaVar.c = i;
                fh0Var.b = i;
                knaVar.postDelayed(fh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 3:
                ora oraVar = (ora) obj;
                RectF rectF2 = oraVar.s;
                oraVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                nm.i3(oraVar.J, 1000L);
                return;
            case 4:
                ShutterButton shutterButton = (ShutterButton) obj;
                fsa fsaVar = shutterButton.e;
                if (fsaVar != null) {
                    final o62 o62Var = (o62) fsaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o62Var.e;
                    v22 v22Var = chatAttachAlertPhotoLayout.d;
                    z62 z62Var = chatAttachAlertPhotoLayout.j0;
                    byte b2 = v22Var.c2;
                    e eVar = v22Var.n1;
                    if ((b2 == 2 || (eVar instanceof yv1)) && !chatAttachAlertPhotoLayout.H0 && !v22Var.Z0 && chatAttachAlertPhotoLayout.h0 != null && !v22Var.K0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.L0) {
                                emb.w(null, 2131749197, new u41(chatAttachAlertPhotoLayout.h0, o62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.l1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i2 = 0; i2 < 2; i2++) {
                                    chatAttachAlertPhotoLayout.k0[i2].animate().alpha(0.0f).translationX(nm.M(30.0f)).setDuration(150L).setInterpolator(h63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.G0.animate().alpha(0.0f).translationX(-nm.M(30.0f)).setDuration(150L);
                                h63 h63Var = h63.f;
                                duration.setInterpolator(h63Var).start();
                                chatAttachAlertPhotoLayout.F0.animate().alpha(0.0f).setDuration(150L).setInterpolator(h63Var).start();
                                e eVar2 = v22Var.n1;
                                if ((eVar2 instanceof yv1) && ((yv1) eVar2).C()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                o62Var.a = nm.t0(z);
                                nm.W3(z62Var, true);
                                z62Var.setText(nm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.v0 = 0;
                                chatAttachAlertPhotoLayout.w0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r2;
                                        o62 o62Var2 = o62Var;
                                        switch (b3) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i3;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i3, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                nm.i3(o62Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                nm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.h0.getCameraSessionObject();
                                File file = o62Var.a;
                                if (v22Var.c2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ld1(o62Var, (byte) 18), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b3 = r2;
                                        o62 o62Var2 = o62Var;
                                        switch (b3) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = o62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.w0 != null) {
                                                    int i3 = chatAttachAlertPhotoLayout2.v0 + 1;
                                                    chatAttachAlertPhotoLayout2.v0 = i3;
                                                    chatAttachAlertPhotoLayout2.j0.setText(nm.h0(i3, true, false));
                                                    nm.i3(chatAttachAlertPhotoLayout2.w0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                nm.i3(o62Var2.e.w0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.h0);
                                chatAttachAlertPhotoLayout.z0.a(gsa.b);
                                chatAttachAlertPhotoLayout.h0.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
            case 5:
                j3b j3bVar = (j3b) obj;
                try {
                    i3b i3bVar = j3bVar.a;
                    if (i3bVar != null) {
                        i3bVar.g();
                        j3bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 6:
                ((z9b) obj).e0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 7:
                long currentTimeMillis = System.currentTimeMillis();
                bab babVar = (bab) obj;
                int[][] iArr = babVar.f;
                int[][] iArr2 = babVar.e;
                long[][] jArr = babVar.d;
                long[][] jArr2 = babVar.c;
                RandomAccessFile randomAccessFile = babVar.r;
                vu5 vu5Var = babVar.s;
                if (Math.abs(currentTimeMillis - babVar.b) >= 2000) {
                    babVar.b = currentTimeMillis;
                    try {
                        vu5Var.b();
                        int i3 = 0;
                        while (i3 < 3) {
                            int i4 = 0;
                            while (i4 < 7) {
                                vu5Var.write(babVar.k(jArr2[i3][i4]), 0, 8);
                                vu5 vu5Var2 = vu5Var;
                                vu5Var2.write(babVar.k(jArr[i3][i4]), 0, 8);
                                vu5Var2.write(babVar.j(iArr2[i3][i4]), 0, 4);
                                vu5Var2.write(babVar.j(iArr[i3][i4]), 0, 4);
                                i4++;
                                vu5Var = vu5Var2;
                            }
                            vu5 vu5Var3 = vu5Var;
                            vu5Var3.write(babVar.j(babVar.n[i3]), 0, 4);
                            vu5Var3.write(babVar.k(babVar.h[i3]), 0, 8);
                            i3++;
                            vu5Var = vu5Var3;
                        }
                        vu5 vu5Var4 = vu5Var;
                        for (int i5 = 0; i5 < 3; i5++) {
                            vu5Var4.write(babVar.k(jArr2[i5][7]), 0, 8);
                            vu5Var4.write(babVar.k(jArr[i5][7]), 0, 8);
                            vu5Var4.write(babVar.j(iArr2[i5][7]), 0, 4);
                            vu5Var4.write(babVar.j(iArr[i5][7]), 0, 4);
                        }
                        randomAccessFile.seek(0L);
                        randomAccessFile.write(vu5Var4.a, 0, vu5Var4.b);
                        randomAccessFile.getFD().sync();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 8:
                zab zabVar = (zab) obj;
                View view = zabVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                zabVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 9:
                ((gkb) obj).P0 = false;
                return;
            case 10:
                yeb yebVar = (yeb) obj;
                yebVar.b = false;
                yebVar.invalidate();
                return;
            case 11:
                zfb zfbVar = (zfb) obj;
                TreeMap treeMap = zfbVar.t;
                if (!zfbVar.i && (vfbVar = zfbVar.y) != null && zfbVar.m >= 0) {
                    int b3 = zfb.b(vfbVar.get());
                    boolean z4 = zfbVar.n;
                    int i6 = zfbVar.m;
                    if (!z4 ? !(i6 < b3 || i6 > Math.max(0, zfbVar.d) + b3) : i6 == b3) {
                        nm.i3(this, 100L);
                        return;
                    }
                    tg4.b("Dictation: captions: chunk " + zfbVar.m + " dropped, the video is in " + b3);
                    AtomicBoolean atomicBoolean = zfbVar.o;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        zfbVar.o = null;
                        return;
                    } else if (!zfbVar.n && (oebVar = zfbVar.I) != null) {
                        oebVar.run();
                        zfbVar.I = null;
                        qfb qfbVar = (qfb) treeMap.get(Integer.valueOf(zfbVar.m));
                        if (qfbVar != null && !qfbVar.c) {
                            treeMap.remove(Integer.valueOf(zfbVar.m));
                        }
                        zfbVar.m = -1;
                        zfbVar.A = false;
                        zfbVar.q();
                        zfbVar.o();
                        return;
                    } else {
                        nm.i3(this, 100L);
                        return;
                    }
                }
                return;
            case 12:
                ((ThemeEditorView) obj).a = false;
                try {
                    aje.k();
                    aje.n();
                    aje.p();
                    aje.j(false, false);
                    cke.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.N1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 13:
                fne fneVar = (fne) obj;
                View view2 = fneVar.a;
                if (fneVar.j) {
                    float e3 = fneVar.e();
                    if (fneVar.d && e3 != 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        fneVar.k = uptimeMillis;
                        float f4 = fneVar.f;
                        float i7 = Utilities.i(mq1.f(e3, 1.0f, ((float) Math.min(uptimeMillis - fneVar.k, 32L)) / 1000.0f, f4), 0.0f, 1.0f - fneVar.e);
                        fneVar.f = i7;
                        float f5 = i7 - f4;
                        if (f5 != 0.0f) {
                            fneVar.q = f4;
                            uce uceVar = fneVar.b;
                            float f6 = (-f5) * fneVar.c.c * fneVar.i;
                            switch (uceVar.a) {
                                case 5:
                                    qne qneVar = (qne) uceVar.b;
                                    float f7 = qneVar.k1;
                                    fne fneVar2 = qneVar.z1;
                                    qneVar.b(f7, f6 / fneVar2.a(), true);
                                    qneVar.j();
                                    if (fneVar2.d && qneVar.q(qneVar.l1)) {
                                        fneVar2.d(qneVar.D1, true);
                                    }
                                    qneVar.y();
                                    break;
                                default:
                                    kdf kdfVar = (kdf) uceVar.b;
                                    kdfVar.b(kdfVar.y);
                                    kdfVar.f();
                                    kdfVar.O.d(kdfVar.e(), true);
                                    kdfVar.m();
                                    break;
                            }
                            fneVar.q = Float.NaN;
                        }
                        if (fneVar.f == f4) {
                            fneVar.j = false;
                            return;
                        }
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                    fneVar.j = false;
                    return;
                }
                return;
            case 14:
                dse dseVar = (dse) obj;
                dseVar.J.setVisibility(0);
                dseVar.J.setAlpha(0.0f);
                dseVar.J.animate().alpha(1.0f).start();
                return;
            case 15:
                ActionMenuView actionMenuView = ((Toolbar) obj).a;
                if (actionMenuView != null && (c9Var = actionMenuView.N) != null) {
                    c9Var.l();
                    return;
                }
                return;
            case 16:
                u6f u6fVar = (u6f) obj;
                String str2 = u6fVar.h2;
                if (str2 != null) {
                    if (u6fVar.p2 >= 0) {
                        ConnectionsManager.getInstance(u6fVar.a).cancelRequest(u6fVar.p2, true);
                        u6fVar.p2 = -1;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str2;
                    u6fVar.p2 = ConnectionsManager.getInstance(u6fVar.a).sendRequest(tLMethod, new kpa(u6fVar, (byte) 21));
                    return;
                }
                return;
            case 17:
                ecf ecfVar = (ecf) obj;
                if (ecfVar.d && (j68Var = ecfVar.f) != null && j68Var.isAttachedToWindow()) {
                    ecfVar.k();
                    PhotoViewer photoViewer = ecfVar.a.a;
                    ccf ccfVar = photoViewer.J2;
                    if (ccfVar != null) {
                        j2 = ccfVar.S();
                    }
                    zfb zfbVar2 = ecfVar.b;
                    if (zfbVar2 != null) {
                        zfbVar2.m(j2);
                    }
                    if (ecfVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < ecfVar.g.size()) {
                                wfb wfbVar2 = (wfb) ecfVar.g.get(i8);
                                if (j2 >= wfbVar2.a && j2 < wfbVar2.b) {
                                    wfbVar = wfbVar2;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    z3 = (wfbVar == null || TextUtils.isEmpty(wfbVar.c)) ? false : false;
                    if (z3) {
                        if (wfbVar != ecfVar.h || !TextUtils.equals(wfbVar.c, ecfVar.f.getText())) {
                            ecfVar.h = wfbVar;
                            ecfVar.f.setText(wfbVar.c);
                        }
                        ecfVar.f.setSpokenWords(wfbVar.d);
                        ecfVar.f.B(j2);
                    }
                    if (z3 != ecfVar.i) {
                        ecfVar.i = z3;
                        ecfVar.f.animate().cancel();
                        ViewPropertyAnimator animate = ecfVar.f.animate();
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
                    float height = (photoViewer.i0.getHeight() - photoViewer.w2.bottom) - nm.M(8.0f);
                    tl8 tl8Var = photoViewer.l3;
                    if (tl8Var != null && tl8Var.getVisibility() == 0) {
                        height = nm.V1(height, Math.min(height, photoViewer.l3.getY()), Utilities.i(photoViewer.l3.getAlpha(), 1.0f, 0.0f));
                    }
                    sk8 sk8Var = photoViewer.X1;
                    if (sk8Var != null && photoViewer.d2 != null && sk8Var.getVisibility() == 0 && (gl8Var = photoViewer.U1) != null && gl8Var.getVisibility() == 0) {
                        height = nm.V1(height, Math.min(height, photoViewer.U1.getTranslationY() + ((photoViewer.X1.getY() + photoViewer.d2.getTop()) - photoViewer.X1.getScrollY())), Utilities.i(photoViewer.X1.getAlpha(), 1.0f, 0.0f));
                    }
                    for (int i9 = 0; i9 < photoViewer.i0.getChildCount(); i9++) {
                        View childAt = photoViewer.i0.getChildAt(i9);
                        if (childAt instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) childAt;
                            if (viewGroup.getChildCount() > 0) {
                                View childAt2 = viewGroup.getChildAt(0);
                                if ((childAt2 instanceof s31) && !((s31) childAt2).top && childAt2.getVisibility() == 0 && childAt2.getHeight() > 0) {
                                    float y = childAt2.getY() + childAt.getY();
                                    if (y < photoViewer.i0.getHeight()) {
                                        height = Math.min(height, y);
                                    }
                                }
                            }
                        }
                    }
                    float M = (height - nm.M(8.0f)) - photoViewer.i0.getHeight();
                    if (ecfVar.f.getTranslationY() != M) {
                        ecfVar.f.setTranslationY(M);
                    }
                    ecfVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 18:
                dff dffVar = (dff) obj;
                dffVar.setScrollState(0);
                dffVar.s();
                return;
            case 19:
                sff sffVar = (sff) obj;
                if (sffVar.N) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f8 = (((float) elapsedRealtime) / 200.0f) + sffVar.j0;
                    sffVar.j0 = f8;
                    sffVar.setAnimationIdicatorProgress(sffVar.e0.getInterpolation(f8));
                    float f9 = sffVar.j0;
                    if (f9 > 1.0f) {
                        sffVar.j0 = 1.0f;
                        f9 = 1.0f;
                    }
                    if (f9 < 1.0f) {
                        nm.h3(sffVar.m0);
                        return;
                    }
                    sffVar.N = false;
                    sffVar.setEnabled(true);
                    rff rffVar = sffVar.H;
                    if (rffVar != null) {
                        rffVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                fif fifVar = (fif) obj;
                gb1 gb1Var = fifVar.b;
                if (gb1Var != null) {
                    gb1Var.b();
                }
                long c = ttg.c();
                boolean a = gb1.a(VoIPService.getSharedInstance());
                if (c != fifVar.c || a != fifVar.d) {
                    fifVar.c = c;
                    fifVar.d = a;
                    xm8 xm8Var = fifVar.a;
                    if (xm8Var != null) {
                        xm8Var.e();
                    }
                }
                nm.i3(this, 500L);
                return;
            case 21:
                cof cofVar = (cof) obj;
                if (cofVar.a != null && cofVar.e != null) {
                    cofVar.p1();
                    if (cofVar.s) {
                        cofVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                iof iofVar = (iof) obj;
                rof rofVar = iofVar.K;
                if (iofVar.e0) {
                    long nanoTime = System.nanoTime();
                    if (rofVar.a) {
                        long j3 = rofVar.j;
                        if (j3 == 0) {
                            rofVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            rofVar.j = nanoTime;
                            if (rofVar.i - rofVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f10 = rofVar.d;
                                rofVar.d = rh4.z(rofVar.b, f10, exp, f10);
                                float f11 = rofVar.e;
                                rofVar.e = rh4.z(rofVar.c, f11, exp, f11);
                            }
                        }
                    }
                    if (rofVar.a) {
                        f2 = emb.z(rofVar.b, rofVar.d, 15.0f, -15.0f);
                    } else {
                        f2 = 0.0f;
                    }
                    iofVar.O = f2;
                    if (rofVar.a) {
                        f3 = emb.z(rofVar.c, rofVar.e, 15.0f, -15.0f);
                    }
                    float c2 = iof.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f12 = iofVar.P;
                    float z5 = rh4.z(iofVar.O, f12, 1.0f, f12);
                    iofVar.P = z5;
                    float f13 = iofVar.Q;
                    float z6 = rh4.z(c2, f13, 1.0f, f13);
                    iofVar.Q = z6;
                    float f14 = iofVar.i0;
                    iofVar.b((z5 * f14) + iofVar.R + iofVar.h0, (z6 * f14) + iofVar.S);
                    iofVar.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                cxf cxfVar = (cxf) obj;
                xa7 xa7Var = cxfVar.n;
                if (xa7Var != null && cxfVar.getParentActivity() != null && cxfVar.s != null) {
                    gj7.w1(cxf.h0(cxfVar)).W4(6, 0, xa7.E0(xa7Var.k), 0L, null);
                    nm.i3(cxfVar.s, 25000L);
                    return;
                }
                return;
            case 24:
                if (fyf.h.remove(this)) {
                    nm.r(this);
                    ((gn1) obj).run();
                    return;
                }
                return;
            case 25:
                t3g t3gVar = (t3g) obj;
                v75 v75Var = t3gVar.d;
                Context context = t3gVar.c;
                v75Var.getClass();
                if (!o85.a.getAndSet(true)) {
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
            case 26:
                ((e4g) obj).a();
                return;
            case 27:
                p75 p75Var = ((e4g) ((q19) obj).b).b;
                p75Var.d(p75Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 28:
                ((s4g) obj).k.b(new vu2(4, null, null));
                return;
            default:
                return;
        }
    }

    public uaa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uaa(p5g p5gVar, ne neVar) {
        this.a = (byte) 29;
        this.b = neVar;
    }
}
