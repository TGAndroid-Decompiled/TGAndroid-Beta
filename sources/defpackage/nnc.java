package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
public final class nnc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public nnc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        ylc ylcVar = (ylc) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (ylcVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) ylcVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        float[] fArr;
        switch (this.a) {
            case 0:
                rnc rncVar = (rnc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                rncVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                ooc oocVar = rncVar.w;
                if (oocVar != null) {
                    oocVar.d();
                    rncVar.w = null;
                }
                qqc qqcVar = rncVar.s;
                pqc pqcVar = qqcVar.d;
                pqcVar.a = null;
                int[] iArr = pqcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    pqcVar.b = null;
                }
                qqcVar.e = null;
                rncVar.J.release();
                if (rncVar.r != null) {
                    rncVar.c("eglBase detach and release.");
                    rncVar.r.detachCurrent();
                    rncVar.r.release();
                    rncVar.r = null;
                }
                rncVar.e.clear();
                countDownLatch.countDown();
                return;
            case 1:
                ((rnc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 2:
                rnc rncVar2 = (rnc) this.b;
                n25 n25Var = (n25) this.c;
                qqc qqcVar2 = rncVar2.s;
                ooc oocVar2 = rncVar2.w;
                if (tn8.A(oocVar2) && oocVar2.g != null && (fArr = oocVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = oocVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = oocVar2.l;
                    int i = (int) (oocVar2.i[0] / f3);
                    int i2 = (int) (oocVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, oocVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, oocVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    mc5 mc5Var = (mc5) n25Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        hl.d3(new vf4(mc5Var, createBitmap, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                noc nocVar = (noc) this.b;
                nocVar.V.a(new wnc(nocVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 4:
                noc nocVar2 = (noc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                fpc.T = false;
                fpc.b();
                ViewPropertyAnimator duration = nocVar2.L.animate().setDuration(150L);
                v43 v43Var = v43.f;
                duration.setInterpolator(v43Var).start();
                nocVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                nocVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                nocVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                nocVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                nocVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(v43Var).start();
                nocVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(v43Var).start();
                nocVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(v43Var).start();
                nocVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(v43Var).start();
                valueAnimator.addListener(new doc(nocVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(v43Var);
                valueAnimator.start();
                return;
            case 5:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 6:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((rs1) this.c);
                return;
            case 8:
                wrc wrcVar = (wrc) this.b;
                orc orcVar = (orc) this.c;
                if (wrcVar.c == 0 && wrcVar.L == orcVar && orcVar.R) {
                    orcVar.R = false;
                    orcVar.f0 = -1;
                    orcVar.invalidate();
                    return;
                }
                return;
            case 9:
                l7 l7Var = (l7) this.c;
                if (((wrc) this.b).Y == l7Var) {
                    hl.F3(l7Var);
                    return;
                }
                return;
            case 10:
                wrc wrcVar2 = (wrc) this.b;
                String str = (String) this.c;
                wrcVar2.k0 = false;
                if (wrcVar2.c == 0) {
                    orc orcVar2 = wrcVar2.L;
                    if (orcVar2 != null) {
                        orcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    wrcVar2.g0 = str.trim();
                    wrcVar2.h0 = wrcVar2.b().size();
                    orc orcVar3 = wrcVar2.L;
                    if (orcVar3 != null) {
                        orcVar3.setRevertShown(true);
                        wrcVar2.L.setRebuildNext(true);
                    }
                    wrcVar2.q();
                    orc orcVar4 = wrcVar2.L;
                    if (orcVar4 != null) {
                        orcVar4.setRebuildNext(false);
                        wrcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    Log.d("VoiceLive", "field: style failed");
                    orc orcVar5 = wrcVar2.L;
                    if (orcVar5 != null) {
                        orcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 11:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 12:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((ggc) this.c);
                return;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                ylc ylcVar = (ylc) ((usc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new nnc(ylcVar, atomicBoolean, (byte) 14), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((ggc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 16:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(xd6.M0(2131748525, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new gd6(hl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 17:
                ((ei5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 18:
                wn7[] wn7VarArr = (wn7[]) this.b;
                wn7VarArr[0].setOnDismissListener(new oo8((TLRPC.User) this.c, (byte) 16));
                wn7VarArr[0].dismiss();
                return;
            case 19:
                ((fx0) this.b).a((Canvas) this.c);
                return;
            case 20:
                ((ivc) this.b).e((Canvas) this.c);
                return;
            case 21:
                ((ivc) this.b).f((Canvas) this.c);
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((tvc) this.b).h);
                return;
            case 23:
                vvc vvcVar = (vvc) this.b;
                xvc xvcVar = (xvc) this.c;
                vvcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = vvcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = vvcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vvcVar.j);
                        EGLSurface eGLSurface2 = xvcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(vvcVar.i, eGLSurface2);
                        }
                        xvcVar.h = EGL14.EGL_NO_SURFACE;
                        if (vvcVar.f.length == 0) {
                            vvcVar.b();
                        }
                    }
                    return;
                } finally {
                    xvcVar.b.release();
                }
            case 24:
                ((ngc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 25:
                dxc dxcVar = (dxc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!dxcVar.b1 && userFull != null) {
                    dxcVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    dxcVar.d(cardVar);
                    return;
                }
                return;
            case 26:
                hxc hxcVar = (hxc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof zuc) {
                    hxcVar.getClass();
                    if (e31.a(eVar)) {
                        e31.b0(eVar).I(2131623990, xd6.M0(2131742731, null), xd6.M0(2131742730, null)).j();
                    }
                }
                hxcVar.finishFragment();
                return;
            case 27:
                nxc nxcVar = (nxc) this.b;
                nxcVar.getClass();
                ((l55) this.c).C();
                nxcVar.a.g3.O(true);
                return;
            case 28:
                nxc nxcVar2 = (nxc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nxcVar2.getResourceProvider(), nxcVar2.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131742774, null);
                alertDialog$Builder.a.U = xd6.M0(2131742776, null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.j(xd6.M0(2131742779, null), new r0a(nxcVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            default:
                ((id[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
        }
    }
}
