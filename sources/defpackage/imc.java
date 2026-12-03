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
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class imc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public imc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        ipb ipbVar = (ipb) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (ipbVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) ipbVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        float[] fArr;
        switch (this.a) {
            case 0:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 1:
                spc spcVar = (spc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                spcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                qqc qqcVar = spcVar.w;
                if (qqcVar != null) {
                    qqcVar.d();
                    spcVar.w = null;
                }
                psc pscVar = spcVar.s;
                osc oscVar = pscVar.d;
                oscVar.a = null;
                int[] iArr = oscVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    oscVar.b = null;
                }
                pscVar.e = null;
                spcVar.J.release();
                if (spcVar.r != null) {
                    spcVar.c("eglBase detach and release.");
                    spcVar.r.detachCurrent();
                    spcVar.r.release();
                    spcVar.r = null;
                }
                spcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 2:
                ((spc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 3:
                spc spcVar2 = (spc) this.b;
                n35 n35Var = (n35) this.c;
                psc pscVar2 = spcVar2.s;
                qqc qqcVar2 = spcVar2.w;
                if (np8.A(qqcVar2) && qqcVar2.g != null && (fArr = qqcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = qqcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = qqcVar2.l;
                    int i = (int) (qqcVar2.i[0] / f3);
                    int i2 = (int) (qqcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, qqcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, qqcVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    ee5 ee5Var = (ee5) n35Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        ol.d3(new ii4(ee5Var, createBitmap, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                pqc pqcVar = (pqc) this.b;
                pqcVar.V.a(new xpc(pqcVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 5:
                pqc pqcVar2 = (pqc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                grc.T = false;
                grc.b();
                ViewPropertyAnimator duration = pqcVar2.L.animate().setDuration(150L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                pqcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                pqcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                pqcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                pqcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                pqcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                pqcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                pqcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                pqcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                valueAnimator.addListener(new eqc(pqcVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(j63Var);
                valueAnimator.start();
                return;
            case 6:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((qt1) this.c);
                return;
            case 9:
                vtc vtcVar = (vtc) this.b;
                ntc ntcVar = (ntc) this.c;
                if (vtcVar.c == 0 && vtcVar.L == ntcVar && ntcVar.R) {
                    ntcVar.R = false;
                    ntcVar.f0 = -1;
                    ntcVar.invalidate();
                    return;
                }
                return;
            case 10:
                l7 l7Var = (l7) this.c;
                if (((vtc) this.b).Y == l7Var) {
                    ol.F3(l7Var);
                    return;
                }
                return;
            case 11:
                vtc vtcVar2 = (vtc) this.b;
                String str = (String) this.c;
                vtcVar2.k0 = false;
                if (vtcVar2.c == 0) {
                    ntc ntcVar2 = vtcVar2.L;
                    if (ntcVar2 != null) {
                        ntcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    vtcVar2.g0 = str.trim();
                    vtcVar2.h0 = vtcVar2.b().size();
                    ntc ntcVar3 = vtcVar2.L;
                    if (ntcVar3 != null) {
                        ntcVar3.setRevertShown(true);
                        vtcVar2.L.setRebuildNext(true);
                    }
                    vtcVar2.p();
                    ntc ntcVar4 = vtcVar2.L;
                    if (ntcVar4 != null) {
                        ntcVar4.setRebuildNext(false);
                        vtcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    ue4.b("VoiceLive: field: style failed");
                    ntc ntcVar5 = vtcVar2.L;
                    if (ntcVar5 != null) {
                        ntcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 12:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 13:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((iic) this.c);
                return;
            case 14:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                ipb ipbVar = (ipb) ((tuc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new imc(ipbVar, atomicBoolean, (byte) 15), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 15:
                a();
                return;
            case 16:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((iic) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 17:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(of6.M0(2131748522, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new xe6(ol.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 18:
                ((vj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 19:
                lp7[] lp7VarArr = (lp7[]) this.b;
                lp7VarArr[0].setOnDismissListener(new if8((TLRPC.User) this.c, (byte) 17));
                lp7VarArr[0].dismiss();
                return;
            case 20:
                ((cy0) this.b).a((Canvas) this.c);
                return;
            case 21:
                ((hxc) this.b).e((Canvas) this.c);
                return;
            case 22:
                ((hxc) this.b).f((Canvas) this.c);
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((sxc) this.b).h);
                return;
            case 24:
                uxc uxcVar = (uxc) this.b;
                wxc wxcVar = (wxc) this.c;
                uxcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = uxcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = uxcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, uxcVar.j);
                        EGLSurface eGLSurface2 = wxcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(uxcVar.i, eGLSurface2);
                        }
                        wxcVar.h = EGL14.EGL_NO_SURFACE;
                        if (uxcVar.f.length == 0) {
                            uxcVar.b();
                        }
                    }
                    return;
                } finally {
                    wxcVar.b.release();
                }
            case 25:
                ((pic) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 26:
                dzc dzcVar = (dzc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!dzcVar.b1 && userFull != null) {
                    dzcVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    dzcVar.d(cardVar);
                    return;
                }
                return;
            case 27:
                gzc gzcVar = (gzc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof xwc) {
                    gzcVar.getClass();
                    if (b41.a(eVar)) {
                        b41.b0(eVar).I(2131623990, of6.M0(2131742725, null), of6.M0(2131742724, null)).j();
                    }
                }
                gzcVar.finishFragment();
                return;
            case 28:
                mzc mzcVar = (mzc) this.b;
                mzcVar.getClass();
                ((c75) this.c).C();
                mzcVar.a.g3.O(true);
                return;
            default:
                mzc mzcVar2 = (mzc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mzcVar2.getResourceProvider(), mzcVar2.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131742768, null);
                alertDialog$Builder.a.U = of6.M0(2131742770, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131742773, null), new j2a(mzcVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
        }
    }
}
