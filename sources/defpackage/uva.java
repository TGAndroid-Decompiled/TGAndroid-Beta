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
public final class uva implements Runnable {
    public final byte a;
    public final Object b;

    public uva(mld mldVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(mldVar);
        this.b = mldVar;
    }

    private final void a() {
        n2d n2dVar = (n2d) this.b;
        synchronized (n2dVar.a) {
            if (!n2dVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(n2dVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            n2dVar.d();
            if (!n2dVar.b()) {
                return;
            }
            n2dVar.c = 1;
            n2dVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        sjb sjbVar;
        c7b c7bVar;
        e9 e9Var;
        w78 w78Var;
        in8 in8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        tjb tjbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ShutterButton shutterButton = (ShutterButton) this.b;
                vva vvaVar = shutterButton.e;
                if (vvaVar != null) {
                    final q62 q62Var = (q62) vvaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
                    u22 u22Var = chatAttachAlertPhotoLayout.d;
                    b72 b72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = u22Var.Z1;
                    e eVar = u22Var.k1;
                    if ((b == 2 || (eVar instanceof zv1)) && !chatAttachAlertPhotoLayout.E0 && !u22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !u22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.R();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                m0c.x(null, 2131749227, new j41(chatAttachAlertPhotoLayout.e0, q62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.i1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(bm.M(30.0f)).setDuration(150L).setInterpolator(a73.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-bm.M(30.0f)).setDuration(150L);
                                a73 a73Var = a73.f;
                                duration.setInterpolator(a73Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                                e eVar2 = u22Var.k1;
                                if ((eVar2 instanceof zv1) && ((zv1) eVar2).z()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                q62Var.a = bm.t0(z);
                                bm.V3(b72Var, true);
                                b72Var.setText(bm.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        q62 q62Var2 = q62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.h3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.h3(q62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                bm.h2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = q62Var.a;
                                if (u22Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new bf1(q62Var, (byte) 16), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        q62 q62Var2 = q62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = q62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(bm.h0(i2, true, false));
                                                    bm.h3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                bm.h3(q62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(wva.b);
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
                v6b v6bVar = (v6b) this.b;
                try {
                    u6b u6bVar = v6bVar.a;
                    if (u6bVar != null) {
                        u6bVar.g();
                        v6bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                ((pdb) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 3:
                long currentTimeMillis = System.currentTimeMillis();
                tdb tdbVar = (tdb) this.b;
                int[][] iArr = tdbVar.f;
                int[][] iArr2 = tdbVar.e;
                long[][] jArr = tdbVar.d;
                long[][] jArr2 = tdbVar.c;
                RandomAccessFile randomAccessFile = tdbVar.r;
                cv5 cv5Var = tdbVar.s;
                if (Math.abs(currentTimeMillis - tdbVar.b) >= 2000) {
                    tdbVar.b = currentTimeMillis;
                    try {
                        cv5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    cv5Var.write(tdbVar.k(jArr2[i2][i4]), 0, 8);
                                    cv5Var.write(tdbVar.k(jArr[i2][i4]), 0, 8);
                                    cv5Var.write(tdbVar.j(iArr2[i2][i4]), 0, 4);
                                    cv5Var.write(tdbVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                cv5Var.write(tdbVar.j(tdbVar.n[i2]), 0, 4);
                                cv5Var.write(tdbVar.k(tdbVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    cv5Var.write(tdbVar.k(jArr2[i5][7]), 0, 8);
                                    cv5Var.write(tdbVar.k(jArr[i5][7]), 0, 8);
                                    cv5Var.write(tdbVar.j(iArr2[i5][7]), 0, 4);
                                    cv5Var.write(tdbVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(cv5Var.a, 0, cv5Var.b);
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
                teb tebVar = (teb) this.b;
                View view = tebVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                tebVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 5:
                ((gob) this.b).M0 = false;
                return;
            case 6:
                tib tibVar = (tib) this.b;
                tibVar.b = false;
                tibVar.invalidate();
                return;
            case 7:
                wjb wjbVar = (wjb) this.b;
                TreeMap treeMap = wjbVar.t;
                if (!wjbVar.i && (sjbVar = wjbVar.y) != null && wjbVar.m >= 0) {
                    int b2 = wjb.b(sjbVar.get());
                    boolean z4 = wjbVar.n;
                    int i6 = wjbVar.m;
                    if (!z4 ? !(i6 < b2 || i6 > Math.max(0, wjbVar.d) + b2) : i6 == b2) {
                        bm.h3(this, 100L);
                        return;
                    }
                    zf4.b("Dictation: captions: chunk " + wjbVar.m + " dropped, the video is in " + b2);
                    AtomicBoolean atomicBoolean = wjbVar.o;
                    if (atomicBoolean != null) {
                        atomicBoolean.set(true);
                        wjbVar.o = null;
                        return;
                    } else if (!wjbVar.n && (c7bVar = wjbVar.I) != null) {
                        c7bVar.run();
                        wjbVar.I = null;
                        njb njbVar = (njb) treeMap.get(Integer.valueOf(wjbVar.m));
                        if (njbVar != null && !njbVar.c) {
                            treeMap.remove(Integer.valueOf(wjbVar.m));
                        }
                        wjbVar.m = -1;
                        wjbVar.A = false;
                        wjbVar.q();
                        wjbVar.o();
                        return;
                    } else {
                        bm.h3(this, 100L);
                        return;
                    }
                }
                return;
            case 8:
                ((ThemeEditorView) this.b).a = false;
                try {
                    p0c.k();
                    p0c.n();
                    p0c.p();
                    p0c.j(false, false);
                    r1c.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.L1;
                    if (launchActivity != null) {
                        launchActivity.c0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 9:
                b5c b5cVar = (b5c) this.b;
                View view2 = b5cVar.a;
                if (b5cVar.j) {
                    float e3 = b5cVar.e();
                    if (b5cVar.d && e3 != 0.0f) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        b5cVar.k = uptimeMillis;
                        float f4 = b5cVar.f;
                        float i7 = Utilities.i(xr1.i(e3, 1.0f, ((float) Math.min(uptimeMillis - b5cVar.k, 32L)) / 1000.0f, f4), 0.0f, 1.0f - b5cVar.e);
                        b5cVar.f = i7;
                        float f5 = i7 - f4;
                        if (f5 != 0.0f) {
                            b5cVar.q = f4;
                            ztb ztbVar = b5cVar.b;
                            float f6 = (-f5) * b5cVar.c.c * b5cVar.i;
                            switch (ztbVar.a) {
                                case 4:
                                    m5c m5cVar = (m5c) ztbVar.b;
                                    float f7 = m5cVar.h1;
                                    b5c b5cVar2 = m5cVar.w1;
                                    m5cVar.b(f7, f6 / b5cVar2.a(), true);
                                    m5cVar.j();
                                    if (b5cVar2.d && m5cVar.q(m5cVar.i1)) {
                                        b5cVar2.d(m5cVar.A1, true);
                                    }
                                    m5cVar.y();
                                    break;
                                default:
                                    huc hucVar = (huc) ztbVar.b;
                                    hucVar.b(hucVar.y);
                                    hucVar.f();
                                    hucVar.L.d(hucVar.e(), true);
                                    hucVar.m();
                                    break;
                            }
                            b5cVar.q = Float.NaN;
                        }
                        if (b5cVar.f == f4) {
                            b5cVar.j = false;
                            return;
                        }
                        view2.invalidate();
                        view2.postOnAnimation(this);
                        return;
                    }
                    b5cVar.j = false;
                    return;
                }
                return;
            case 10:
                cac cacVar = (cac) this.b;
                cacVar.G.setVisibility(0);
                cacVar.G.setAlpha(0.0f);
                cacVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (e9Var = actionMenuView.K) != null) {
                    e9Var.l();
                    return;
                }
                return;
            case 12:
                toc tocVar = (toc) this.b;
                String str = tocVar.e2;
                if (str != null) {
                    if (tocVar.m2 >= 0) {
                        ConnectionsManager.getInstance(tocVar.a).cancelRequest(tocVar.m2, true);
                        tocVar.m2 = -1;
                    }
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tocVar.m2 = ConnectionsManager.getInstance(tocVar.a).sendRequest(tLMethod_contacts_search, new mca(tocVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                ftc ftcVar = (ftc) this.b;
                if (ftcVar.d && (w78Var = ftcVar.f) != null && w78Var.isAttachedToWindow()) {
                    ftcVar.k();
                    PhotoViewer photoViewer = ftcVar.a.a;
                    ctc ctcVar = photoViewer.G2;
                    if (ctcVar != null) {
                        j2 = ctcVar.S();
                    }
                    wjb wjbVar2 = ftcVar.b;
                    if (wjbVar2 != null) {
                        wjbVar2.m(j2);
                    }
                    if (ftcVar.g != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 < ftcVar.g.size()) {
                                tjb tjbVar2 = (tjb) ftcVar.g.get(i8);
                                if (j2 >= tjbVar2.a && j2 < tjbVar2.b) {
                                    tjbVar = tjbVar2;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                    z3 = (tjbVar == null || TextUtils.isEmpty(tjbVar.c)) ? false : false;
                    if (z3) {
                        if (tjbVar != ftcVar.h || !TextUtils.equals(tjbVar.c, ftcVar.f.getText())) {
                            ftcVar.h = tjbVar;
                            ftcVar.f.setText(tjbVar.c);
                        }
                        ftcVar.f.setSpokenWords(tjbVar.d);
                        ftcVar.f.B(j2);
                    }
                    if (z3 != ftcVar.i) {
                        ftcVar.i = z3;
                        ftcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = ftcVar.f.animate();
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
                    wn8 wn8Var = photoViewer.i3;
                    if (wn8Var != null && wn8Var.getVisibility() == 0) {
                        height = bm.V1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    tm8 tm8Var = photoViewer.U1;
                    if (tm8Var != null && photoViewer.a2 != null && tm8Var.getVisibility() == 0 && (in8Var = photoViewer.R1) != null && in8Var.getVisibility() == 0) {
                        height = bm.V1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - bm.M(8.0f)) - photoViewer.f0.getHeight();
                    if (ftcVar.f.getTranslationY() != M) {
                        ftcVar.f.setTranslationY(M);
                    }
                    ftcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                yvc yvcVar = (yvc) this.b;
                yvcVar.setScrollState(0);
                yvcVar.s();
                return;
            case 15:
                nwc nwcVar = (nwc) this.b;
                if (nwcVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f8 = (((float) elapsedRealtime) / 200.0f) + nwcVar.g0;
                    nwcVar.g0 = f8;
                    nwcVar.setAnimationIdicatorProgress(nwcVar.b0.getInterpolation(f8));
                    float f9 = nwcVar.g0;
                    if (f9 > 1.0f) {
                        nwcVar.g0 = 1.0f;
                        f9 = 1.0f;
                    }
                    if (f9 < 1.0f) {
                        bm.g3(nwcVar.j0);
                        return;
                    }
                    nwcVar.K = false;
                    nwcVar.setEnabled(true);
                    mwc mwcVar = nwcVar.E;
                    if (mwcVar != null) {
                        mwcVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                zyc zycVar = (zyc) this.b;
                bb1 bb1Var = zycVar.b;
                if (bb1Var != null) {
                    bb1Var.b();
                }
                long c = va1.c();
                boolean a = bb1.a(VoIPService.getSharedInstance());
                if (c != zycVar.c || a != zycVar.d) {
                    zycVar.c = c;
                    zycVar.d = a;
                    zo8 zo8Var = zycVar.a;
                    if (zo8Var != null) {
                        zo8Var.e();
                    }
                }
                bm.h3(this, 500L);
                return;
            case 17:
                s4d s4dVar = (s4d) this.b;
                if (s4dVar.a != null && s4dVar.e != null) {
                    s4dVar.f1();
                    if (s4dVar.s) {
                        s4dVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                y4d y4dVar = (y4d) this.b;
                i5d i5dVar = y4dVar.H;
                if (y4dVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (i5dVar.a) {
                        long j3 = i5dVar.j;
                        if (j3 == 0) {
                            i5dVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            i5dVar.j = nanoTime;
                            if (i5dVar.i - i5dVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f10 = i5dVar.d;
                                i5dVar.d = ho4.z(i5dVar.b, f10, exp, f10);
                                float f11 = i5dVar.e;
                                i5dVar.e = ho4.z(i5dVar.c, f11, exp, f11);
                            }
                        }
                    }
                    if (i5dVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, i5dVar.b - i5dVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    y4dVar.L = f2;
                    if (i5dVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, i5dVar.c - i5dVar.e));
                    }
                    float c2 = y4d.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f12 = y4dVar.M;
                    float z5 = ho4.z(y4dVar.L, f12, 1.0f, f12);
                    y4dVar.M = z5;
                    float f13 = y4dVar.N;
                    float z6 = ho4.z(c2, f13, 1.0f, f13);
                    y4dVar.N = z6;
                    float f14 = y4dVar.f0;
                    y4dVar.b((z5 * f14) + y4dVar.O + y4dVar.e0, (z6 * f14) + y4dVar.P);
                    y4dVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                vdd vddVar = (vdd) this.b;
                fc7 fc7Var = vddVar.n;
                if (fc7Var != null && vddVar.getParentActivity() != null && vddVar.s != null) {
                    pk7.u1(vdd.Z(vddVar)).S4(6, 0, fc7.E0(fc7Var.k), 0L, null);
                    bm.h3(vddVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (zed.h.remove(this)) {
                    bm.r(this);
                    ((an1) this.b).run();
                    return;
                }
                return;
            case 21:
                nkd nkdVar = (nkd) this.b;
                p65 p65Var = nkdVar.d;
                Context context = nkdVar.c;
                p65Var.getClass();
                if (!i75.a.getAndSet(true)) {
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
                ((ykd) this.b).a();
                return;
            case 23:
                k65 k65Var = ((ykd) ((oq9) this.b).b).b;
                k65Var.d(k65Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((mld) this.b).k.b(new kv2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                omd omdVar = (omd) this.b;
                ReentrantLock reentrantLock = omdVar.o;
                reentrantLock.lock();
                try {
                    omdVar.j();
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
                atd atdVar = (atd) this.b;
                synchronized (atd.i) {
                    if (atdVar.d()) {
                        atdVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public uva(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uva(jmd jmdVar, qd qdVar) {
        this.a = (byte) 25;
        this.b = qdVar;
    }
}
