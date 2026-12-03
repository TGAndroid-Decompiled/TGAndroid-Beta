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
public final class ppa implements Runnable {
    public final byte a;
    public final Object b;

    public ppa(qdd qddVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(qddVar);
        this.b = qddVar;
    }

    private final void a() {
        tuc tucVar = (tuc) this.b;
        synchronized (tucVar.a) {
            if (!tucVar.b()) {
                return;
            }
            Log.e("WakeLock", String.valueOf(tucVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
            tucVar.d();
            if (!tucVar.b()) {
                return;
            }
            tucVar.c = 1;
            tucVar.e();
        }
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        b9 b9Var;
        n28 n28Var;
        zh8 zh8Var;
        float f;
        long j;
        float f2;
        long j2 = 0;
        float f3 = 0.0f;
        idb idbVar = null;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                qpa qpaVar = (qpa) this.b;
                RectF rectF = qpaVar.s;
                qpaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pl.f3(qpaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                hqa hqaVar = shutterButton.e;
                if (hqaVar != null) {
                    final r62 r62Var = (r62) hqaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r62Var.e;
                    x22 x22Var = chatAttachAlertPhotoLayout.d;
                    b72 b72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = x22Var.Z1;
                    e eVar = x22Var.k1;
                    if ((b == 2 || (eVar instanceof cw1)) && !chatAttachAlertPhotoLayout.E0 && !x22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !x22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                zzb.x(null, 2131749301, new c41(chatAttachAlertPhotoLayout.e0, r62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(pl.M(30.0f)).setDuration(150L).setInterpolator(k63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-pl.M(30.0f)).setDuration(150L);
                                k63 k63Var = k63.f;
                                duration.setInterpolator(k63Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(k63Var).start();
                                e eVar2 = x22Var.k1;
                                if ((eVar2 instanceof cw1) && ((cw1) eVar2).y()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                r62Var.a = pl.t0(z);
                                pl.T3(b72Var, true);
                                b72Var.setText(pl.h0(0, true, false));
                                chatAttachAlertPhotoLayout.s0 = 0;
                                chatAttachAlertPhotoLayout.t0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r62 r62Var2 = r62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = r62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(pl.h0(i2, true, false));
                                                    pl.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                pl.f3(r62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                pl.f2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = r62Var.a;
                                if (x22Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new se1(r62Var, (byte) 17), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        r62 r62Var2 = r62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = r62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.t0 != null) {
                                                    int i2 = chatAttachAlertPhotoLayout2.s0 + 1;
                                                    chatAttachAlertPhotoLayout2.s0 = i2;
                                                    chatAttachAlertPhotoLayout2.g0.setText(pl.h0(i2, true, false));
                                                    pl.f3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                pl.f3(r62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.e0);
                                chatAttachAlertPhotoLayout.w0.a(iqa.b);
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
                x0b x0bVar = (x0b) this.b;
                try {
                    w0b w0bVar = x0bVar.a;
                    if (w0bVar != null) {
                        w0bVar.g();
                        x0bVar.invalidate();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 4:
                ((p7b) this.b).b0.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                long currentTimeMillis = System.currentTimeMillis();
                t7b t7bVar = (t7b) this.b;
                int[][] iArr = t7bVar.f;
                int[][] iArr2 = t7bVar.e;
                long[][] jArr = t7bVar.d;
                long[][] jArr2 = t7bVar.c;
                RandomAccessFile randomAccessFile = t7bVar.r;
                bs5 bs5Var = t7bVar.s;
                if (Math.abs(currentTimeMillis - t7bVar.b) >= 2000) {
                    t7bVar.b = currentTimeMillis;
                    try {
                        bs5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    bs5Var.write(t7bVar.k(jArr2[i2][i4]), 0, 8);
                                    bs5Var.write(t7bVar.k(jArr[i2][i4]), 0, 8);
                                    bs5Var.write(t7bVar.j(iArr2[i2][i4]), 0, 4);
                                    bs5Var.write(t7bVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                bs5Var.write(t7bVar.j(t7bVar.n[i2]), 0, 4);
                                bs5Var.write(t7bVar.k(t7bVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    bs5Var.write(t7bVar.k(jArr2[i5][7]), 0, 8);
                                    bs5Var.write(t7bVar.k(jArr[i5][7]), 0, 8);
                                    bs5Var.write(t7bVar.j(iArr2[i5][7]), 0, 4);
                                    bs5Var.write(t7bVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(bs5Var.a, 0, bs5Var.b);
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
                t8b t8bVar = (t8b) this.b;
                View view = t8bVar.s;
                if (view != null) {
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                        view.setAlpha(0.0f);
                    }
                    view.animate().setListener(null).cancel();
                    view.animate().alpha(1.0f).setDuration(150L).start();
                    return;
                }
                t8bVar.c.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                return;
            case 7:
                ((xhb) this.b).M0 = false;
                return;
            case 8:
                tcb tcbVar = (tcb) this.b;
                tcbVar.b = false;
                tcbVar.invalidate();
                return;
            case 9:
                ((ThemeEditorView) this.b).a = false;
                try {
                    wtb.k();
                    wtb.n();
                    wtb.p();
                    wtb.j(false, false);
                    uub.b0(null, true);
                    LaunchActivity launchActivity = LaunchActivity.H1;
                    if (launchActivity != null) {
                        launchActivity.b0();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 10:
                a3c a3cVar = (a3c) this.b;
                a3cVar.G.setVisibility(0);
                a3cVar.G.setAlpha(0.0f);
                a3cVar.G.animate().alpha(1.0f).start();
                return;
            case 11:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (b9Var = actionMenuView.K) != null) {
                    b9Var.l();
                    return;
                }
                return;
            case 12:
                thc thcVar = (thc) this.b;
                String str = thcVar.e2;
                if (str != null) {
                    if (thcVar.m2 >= 0) {
                        ConnectionsManager.getInstance(thcVar.a).cancelRequest(thcVar.m2, true);
                        thcVar.m2 = -1;
                    }
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    thcVar.m2 = ConnectionsManager.getInstance(thcVar.a).sendRequest(tL_contacts_search, new iv9(thcVar, (byte) 22));
                    return;
                }
                return;
            case 13:
                nlc nlcVar = (nlc) this.b;
                if (nlcVar.d && (n28Var = nlcVar.f) != null && n28Var.isAttachedToWindow()) {
                    PhotoViewer photoViewer = nlcVar.a.a;
                    mlc mlcVar = photoViewer.G2;
                    if (mlcVar != null) {
                        j2 = mlcVar.S();
                    }
                    ldb ldbVar = nlcVar.b;
                    if (ldbVar != null && ldbVar.o && !ldbVar.h && !ldbVar.e(ldb.a(j2))) {
                        ldbVar.f();
                    }
                    if (nlcVar.g != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 < nlcVar.g.size()) {
                                idb idbVar2 = (idb) nlcVar.g.get(i6);
                                if (j2 >= idbVar2.a && j2 < idbVar2.b) {
                                    idbVar = idbVar2;
                                } else {
                                    i6++;
                                }
                            }
                        }
                    }
                    z3 = (idbVar == null || TextUtils.isEmpty(idbVar.c)) ? false : false;
                    if (z3) {
                        if (idbVar != nlcVar.h || !TextUtils.equals(idbVar.c, nlcVar.f.getText())) {
                            nlcVar.h = idbVar;
                            nlcVar.f.setText(idbVar.c);
                        }
                        nlcVar.f.setSpokenWords(idbVar.d);
                        nlcVar.f.B(j2);
                    }
                    if (z3 != nlcVar.i) {
                        nlcVar.i = z3;
                        nlcVar.f.animate().cancel();
                        ViewPropertyAnimator animate = nlcVar.f.animate();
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - pl.M(8.0f);
                    ni8 ni8Var = photoViewer.i3;
                    if (ni8Var != null && ni8Var.getVisibility() == 0) {
                        height = pl.T1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    lh8 lh8Var = photoViewer.U1;
                    if (lh8Var != null && photoViewer.a2 != null && lh8Var.getVisibility() == 0 && (zh8Var = photoViewer.R1) != null && zh8Var.getVisibility() == 0) {
                        height = pl.T1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - pl.M(8.0f)) - nlcVar.f.getHeight();
                    if (nlcVar.f.getTranslationY() != M) {
                        nlcVar.f.setTranslationY(M);
                    }
                    nlcVar.f.postOnAnimation(this);
                    return;
                }
                return;
            case 14:
                goc gocVar = (goc) this.b;
                gocVar.setScrollState(0);
                gocVar.s();
                return;
            case 15:
                voc vocVar = (voc) this.b;
                if (vocVar.K) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f4 = (((float) elapsedRealtime) / 200.0f) + vocVar.g0;
                    vocVar.g0 = f4;
                    vocVar.setAnimationIdicatorProgress(vocVar.b0.getInterpolation(f4));
                    float f5 = vocVar.g0;
                    if (f5 > 1.0f) {
                        vocVar.g0 = 1.0f;
                        f5 = 1.0f;
                    }
                    if (f5 < 1.0f) {
                        pl.e3(vocVar.j0);
                        return;
                    }
                    vocVar.K = false;
                    vocVar.setEnabled(true);
                    uoc uocVar = vocVar.E;
                    if (uocVar != null) {
                        uocVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                irc ircVar = (irc) this.b;
                ra1 ra1Var = ircVar.b;
                if (ra1Var != null) {
                    ra1Var.b();
                }
                long c = la1.c();
                boolean a = ra1.a(VoIPService.getSharedInstance());
                if (c != ircVar.c || a != ircVar.d) {
                    ircVar.c = c;
                    ircVar.d = a;
                    sj8 sj8Var = ircVar.a;
                    if (sj8Var != null) {
                        sj8Var.e();
                    }
                }
                pl.f3(this, 500L);
                return;
            case 17:
                ywc ywcVar = (ywc) this.b;
                if (ywcVar.a != null && ywcVar.e != null) {
                    ywcVar.e1();
                    if (ywcVar.s) {
                        ywcVar.a.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                fxc fxcVar = (fxc) this.b;
                oxc oxcVar = fxcVar.H;
                if (fxcVar.b0) {
                    long nanoTime = System.nanoTime();
                    if (oxcVar.a) {
                        long j3 = oxcVar.j;
                        if (j3 == 0) {
                            oxcVar.j = nanoTime;
                        } else {
                            float min = Math.min(0.1f, Math.max(0.0f, ((float) (nanoTime - j3)) * 1.0E-9f));
                            oxcVar.j = nanoTime;
                            if (oxcVar.i - oxcVar.h >= 1000000000) {
                                float exp = 1.0f - ((float) Math.exp((-min) / 1.0f));
                                float f6 = oxcVar.d;
                                oxcVar.d = en4.z(oxcVar.b, f6, exp, f6);
                                float f7 = oxcVar.e;
                                oxcVar.e = en4.z(oxcVar.c, f7, exp, f7);
                            }
                        }
                    }
                    if (oxcVar.a) {
                        f2 = Math.max(-15.0f, Math.min(15.0f, oxcVar.b - oxcVar.d));
                    } else {
                        f2 = 0.0f;
                    }
                    fxcVar.L = f2;
                    if (oxcVar.a) {
                        f3 = Math.max(-15.0f, Math.min(15.0f, oxcVar.c - oxcVar.e));
                    }
                    float c2 = fxc.c(f3 * 1.5f, -15.0f, 15.0f);
                    float f8 = fxcVar.M;
                    float z4 = en4.z(fxcVar.L, f8, 1.0f, f8);
                    fxcVar.M = z4;
                    float f9 = fxcVar.N;
                    float z5 = en4.z(c2, f9, 1.0f, f9);
                    fxcVar.N = z5;
                    float f10 = fxcVar.f0;
                    fxcVar.b((z4 * f10) + fxcVar.O + fxcVar.e0, (z5 * f10) + fxcVar.P);
                    fxcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                a6d a6dVar = (a6d) this.b;
                u87 u87Var = a6dVar.n;
                if (u87Var != null && a6dVar.getParentActivity() != null && a6dVar.s != null) {
                    ah7.s1(a6d.Z(a6dVar)).Q4(6, 0, u87.B0(u87Var.k), 0L, null);
                    pl.f3(a6dVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (c7d.h.remove(this)) {
                    pl.r(this);
                    ((jn1) this.b).run();
                    return;
                }
                return;
            case 21:
                rcd rcdVar = (rcd) this.b;
                u35 u35Var = rcdVar.d;
                Context context = rcdVar.c;
                u35Var.getClass();
                if (!n45.a.getAndSet(true)) {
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
                ((cdd) this.b).a();
                return;
            case 23:
                o35 o35Var = ((cdd) ((yt8) this.b).b).b;
                o35Var.d(o35Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((qdd) this.b).k.b(new su2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                sed sedVar = (sed) this.b;
                ReentrantLock reentrantLock = sedVar.o;
                reentrantLock.lock();
                try {
                    sedVar.j();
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
                fld fldVar = (fld) this.b;
                synchronized (fld.i) {
                    if (fldVar.d()) {
                        fldVar.f(15);
                        return;
                    }
                    return;
                }
        }
    }

    public ppa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ppa(ned nedVar, md mdVar) {
        this.a = (byte) 25;
        this.b = mdVar;
    }
}
