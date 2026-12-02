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

    public ppa(rdd rddVar) {
        this.a = (byte) 24;
        Objects.requireNonNull(rddVar);
        this.b = rddVar;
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
                ol.e3(qpaVar.G, 1000L);
                return;
            case 1:
                ShutterButton shutterButton = (ShutterButton) this.b;
                hqa hqaVar = shutterButton.e;
                if (hqaVar != null) {
                    final q62 q62Var = (q62) hqaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
                    w22 w22Var = chatAttachAlertPhotoLayout.d;
                    a72 a72Var = chatAttachAlertPhotoLayout.g0;
                    byte b = w22Var.Z1;
                    e eVar = w22Var.k1;
                    if ((b == 2 || (eVar instanceof bw1)) && !chatAttachAlertPhotoLayout.E0 && !w22Var.W0 && chatAttachAlertPhotoLayout.e0 != null && !w22Var.H0) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.I0) {
                                utb.x(null, 2131749301, new b41(chatAttachAlertPhotoLayout.e0, q62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.c1 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i = 0; i < 2; i++) {
                                    chatAttachAlertPhotoLayout.h0[i].animate().alpha(0.0f).translationX(ol.M(30.0f)).setDuration(150L).setInterpolator(j63.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.D0.animate().alpha(0.0f).translationX(-ol.M(30.0f)).setDuration(150L);
                                j63 j63Var = j63.f;
                                duration.setInterpolator(j63Var).start();
                                chatAttachAlertPhotoLayout.C0.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                                e eVar2 = w22Var.k1;
                                if ((eVar2 instanceof bw1) && ((bw1) eVar2).y()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                q62Var.a = ol.t0(z);
                                ol.S3(a72Var, true);
                                a72Var.setText(ol.h0(0, true, false));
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
                                                    chatAttachAlertPhotoLayout2.g0.setText(ol.h0(i2, true, false));
                                                    ol.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ol.e3(q62Var2.e.t0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                ol.e2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.e0.getCameraSessionObject();
                                File file = q62Var.a;
                                if (w22Var.Z1 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new re1(q62Var, (byte) 17), new Runnable() {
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
                                                    chatAttachAlertPhotoLayout2.g0.setText(ol.h0(i2, true, false));
                                                    ol.e3(chatAttachAlertPhotoLayout2.t0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                ol.e3(q62Var2.e.t0, 1000L);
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
                as5 as5Var = t7bVar.s;
                if (Math.abs(currentTimeMillis - t7bVar.b) >= 2000) {
                    t7bVar.b = currentTimeMillis;
                    try {
                        as5Var.b();
                        int i2 = 0;
                        while (true) {
                            int i3 = 7;
                            if (i2 < 3) {
                                int i4 = 0;
                                while (i4 < i3) {
                                    int[][] iArr3 = iArr;
                                    as5Var.write(t7bVar.k(jArr2[i2][i4]), 0, 8);
                                    as5Var.write(t7bVar.k(jArr[i2][i4]), 0, 8);
                                    as5Var.write(t7bVar.j(iArr2[i2][i4]), 0, 4);
                                    as5Var.write(t7bVar.j(iArr3[i2][i4]), 0, 4);
                                    i4++;
                                    i3 = i3;
                                    iArr = iArr3;
                                }
                                as5Var.write(t7bVar.j(t7bVar.n[i2]), 0, 4);
                                as5Var.write(t7bVar.k(t7bVar.h[i2]), 0, 8);
                                i2++;
                                iArr = iArr;
                            } else {
                                int[][] iArr4 = iArr;
                                for (int i5 = 0; i5 < 3; i5++) {
                                    as5Var.write(t7bVar.k(jArr2[i5][7]), 0, 8);
                                    as5Var.write(t7bVar.k(jArr[i5][7]), 0, 8);
                                    as5Var.write(t7bVar.j(iArr2[i5][7]), 0, 4);
                                    as5Var.write(t7bVar.j(iArr4[i5][7]), 0, 4);
                                }
                                randomAccessFile.seek(0L);
                                randomAccessFile.write(as5Var.a, 0, as5Var.b);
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
                    xtb.k();
                    xtb.n();
                    xtb.p();
                    xtb.j(false, false);
                    vub.b0(null, true);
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
                    float height = (photoViewer.f0.getHeight() - photoViewer.t2.bottom) - ol.M(8.0f);
                    ni8 ni8Var = photoViewer.i3;
                    if (ni8Var != null && ni8Var.getVisibility() == 0) {
                        height = ol.S1(height, Math.min(height, photoViewer.i3.getY()), Utilities.i(photoViewer.i3.getAlpha(), 1.0f, 0.0f));
                    }
                    lh8 lh8Var = photoViewer.U1;
                    if (lh8Var != null && photoViewer.a2 != null && lh8Var.getVisibility() == 0 && (zh8Var = photoViewer.R1) != null && zh8Var.getVisibility() == 0) {
                        height = ol.S1(height, Math.min(height, photoViewer.R1.getTranslationY() + ((photoViewer.U1.getY() + photoViewer.a2.getTop()) - photoViewer.U1.getScrollY())), Utilities.i(photoViewer.U1.getAlpha(), 1.0f, 0.0f));
                    }
                    float M = (height - ol.M(8.0f)) - nlcVar.f.getHeight();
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
                        ol.d3(vocVar.j0);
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
                qa1 qa1Var = ircVar.b;
                if (qa1Var != null) {
                    qa1Var.b();
                }
                long c = ka1.c();
                boolean a = qa1.a(VoIPService.getSharedInstance());
                if (c != ircVar.c || a != ircVar.d) {
                    ircVar.c = c;
                    ircVar.d = a;
                    sj8 sj8Var = ircVar.a;
                    if (sj8Var != null) {
                        sj8Var.e();
                    }
                }
                ol.e3(this, 500L);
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
                                oxcVar.d = jg4.A(oxcVar.b, f6, exp, f6);
                                float f7 = oxcVar.e;
                                oxcVar.e = jg4.A(oxcVar.c, f7, exp, f7);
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
                    float A = jg4.A(fxcVar.L, f8, 1.0f, f8);
                    fxcVar.M = A;
                    float f9 = fxcVar.N;
                    float A2 = jg4.A(c2, f9, 1.0f, f9);
                    fxcVar.N = A2;
                    float f10 = fxcVar.f0;
                    fxcVar.b((A * f10) + fxcVar.O + fxcVar.e0, (A2 * f10) + fxcVar.P);
                    fxcVar.postOnAnimation(this);
                    return;
                }
                return;
            case 19:
                a6d a6dVar = (a6d) this.b;
                t87 t87Var = a6dVar.n;
                if (t87Var != null && a6dVar.getParentActivity() != null && a6dVar.s != null) {
                    zg7.s1(a6d.Z(a6dVar)).O4(6, 0, t87.B0(t87Var.k), 0L, null);
                    ol.e3(a6dVar.s, 25000L);
                    return;
                }
                return;
            case 20:
                if (c7d.h.remove(this)) {
                    ol.r(this);
                    ((in1) this.b).run();
                    return;
                }
                return;
            case 21:
                scd scdVar = (scd) this.b;
                t35 t35Var = scdVar.d;
                Context context = scdVar.c;
                t35Var.getClass();
                if (!m45.a.getAndSet(true)) {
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
                ((ddd) this.b).a();
                return;
            case 23:
                n35 n35Var = ((ddd) ((yt8) this.b).b).b;
                n35Var.d(n35Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 24:
                ((rdd) this.b).k.b(new ru2(4, null, null));
                return;
            case 25:
                return;
            case 26:
                ted tedVar = (ted) this.b;
                ReentrantLock reentrantLock = tedVar.o;
                reentrantLock.lock();
                try {
                    tedVar.j();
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
                gld gldVar = (gld) this.b;
                synchronized (gld.i) {
                    if (gldVar.d()) {
                        gldVar.f(15);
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

    public ppa(oed oedVar, ld ldVar) {
        this.a = (byte) 25;
        this.b = ldVar;
    }
}
