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
public final class roc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public roc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        pob pobVar = (pob) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (pobVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) pobVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        float[] fArr;
        switch (this.a) {
            case 0:
                voc vocVar = (voc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                vocVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                tpc tpcVar = vocVar.w;
                if (tpcVar != null) {
                    tpcVar.d();
                    vocVar.w = null;
                }
                trc trcVar = vocVar.s;
                src srcVar = trcVar.d;
                srcVar.a = null;
                int[] iArr = srcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    srcVar.b = null;
                }
                trcVar.e = null;
                vocVar.J.release();
                if (vocVar.r != null) {
                    vocVar.c("eglBase detach and release.");
                    vocVar.r.detachCurrent();
                    vocVar.r.release();
                    vocVar.r = null;
                }
                vocVar.e.clear();
                countDownLatch.countDown();
                return;
            case 1:
                ((voc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 2:
                voc vocVar2 = (voc) this.b;
                u25 u25Var = (u25) this.c;
                trc trcVar2 = vocVar2.s;
                tpc tpcVar2 = vocVar2.w;
                if (yo8.A(tpcVar2) && tpcVar2.g != null && (fArr = tpcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = tpcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = tpcVar2.l;
                    int i = (int) (tpcVar2.i[0] / f3);
                    int i2 = (int) (tpcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, tpcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, tpcVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    ld5 ld5Var = (ld5) u25Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        gl.d3(new oh4(ld5Var, createBitmap, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                spc spcVar = (spc) this.b;
                spcVar.V.a(new apc(spcVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 4:
                spc spcVar2 = (spc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                jqc.T = false;
                jqc.b();
                ViewPropertyAnimator duration = spcVar2.L.animate().setDuration(150L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                spcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                spcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                spcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                spcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                spcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                spcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                spcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                spcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                valueAnimator.addListener(new hpc(spcVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(q53Var);
                valueAnimator.start();
                return;
            case 5:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 6:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((dt1) this.c);
                return;
            case 8:
                zsc zscVar = (zsc) this.b;
                rsc rscVar = (rsc) this.c;
                if (zscVar.c == 0 && zscVar.L == rscVar && rscVar.R) {
                    rscVar.R = false;
                    rscVar.f0 = -1;
                    rscVar.invalidate();
                    return;
                }
                return;
            case 9:
                l7 l7Var = (l7) this.c;
                if (((zsc) this.b).Y == l7Var) {
                    gl.F3(l7Var);
                    return;
                }
                return;
            case 10:
                zsc zscVar2 = (zsc) this.b;
                String str = (String) this.c;
                zscVar2.k0 = false;
                if (zscVar2.c == 0) {
                    rsc rscVar2 = zscVar2.L;
                    if (rscVar2 != null) {
                        rscVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    zscVar2.g0 = str.trim();
                    zscVar2.h0 = zscVar2.b().size();
                    rsc rscVar3 = zscVar2.L;
                    if (rscVar3 != null) {
                        rscVar3.setRevertShown(true);
                        zscVar2.L.setRebuildNext(true);
                    }
                    zscVar2.q();
                    rsc rscVar4 = zscVar2.L;
                    if (rscVar4 != null) {
                        rscVar4.setRebuildNext(false);
                        zscVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    Log.d("VoiceLive", "field: style failed");
                    rsc rscVar5 = zscVar2.L;
                    if (rscVar5 != null) {
                        rscVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 11:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 12:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((lhc) this.c);
                return;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                pob pobVar = (pob) ((xtc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new roc(pobVar, atomicBoolean, (byte) 14), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((lhc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 16:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ve6.M0(2131748525, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new ee6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 17:
                ((cj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 18:
                wo7[] wo7VarArr = (wo7[]) this.b;
                wo7VarArr[0].setOnDismissListener(new se8((TLRPC.User) this.c, (byte) 17));
                wo7VarArr[0].dismiss();
                return;
            case 19:
                ((qx0) this.b).a((Canvas) this.c);
                return;
            case 20:
                ((lwc) this.b).e((Canvas) this.c);
                return;
            case 21:
                ((lwc) this.b).f((Canvas) this.c);
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((wwc) this.b).h);
                return;
            case 23:
                ywc ywcVar = (ywc) this.b;
                axc axcVar = (axc) this.c;
                ywcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = ywcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = ywcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ywcVar.j);
                        EGLSurface eGLSurface2 = axcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(ywcVar.i, eGLSurface2);
                        }
                        axcVar.h = EGL14.EGL_NO_SURFACE;
                        if (ywcVar.f.length == 0) {
                            ywcVar.b();
                        }
                    }
                    return;
                } finally {
                    axcVar.b.release();
                }
            case 24:
                ((shc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 25:
                hyc hycVar = (hyc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!hycVar.b1 && userFull != null) {
                    hycVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    hycVar.d(cardVar);
                    return;
                }
                return;
            case 26:
                lyc lycVar = (lyc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof cwc) {
                    lycVar.getClass();
                    if (p31.a(eVar)) {
                        p31.b0(eVar).I(2131623990, ve6.M0(2131742731, null), ve6.M0(2131742730, null)).j();
                    }
                }
                lycVar.finishFragment();
                return;
            case 27:
                ryc rycVar = (ryc) this.b;
                rycVar.getClass();
                ((j65) this.c).C();
                rycVar.a.g3.O(true);
                return;
            case 28:
                ryc rycVar2 = (ryc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rycVar2.getResourceProvider(), rycVar2.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131742774, null);
                alertDialog$Builder.a.U = ve6.M0(2131742776, null);
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.j(ve6.M0(2131742779, null), new t1a(rycVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            default:
                ((hd[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
        }
    }
}
