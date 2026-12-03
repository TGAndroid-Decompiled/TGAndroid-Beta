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
public final class jmc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public jmc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        jpb jpbVar = (jpb) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (jpbVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) jpbVar.c) != null) {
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
                tpc tpcVar = (tpc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                tpcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                rqc rqcVar = tpcVar.w;
                if (rqcVar != null) {
                    rqcVar.d();
                    tpcVar.w = null;
                }
                qsc qscVar = tpcVar.s;
                psc pscVar = qscVar.d;
                pscVar.a = null;
                int[] iArr = pscVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    pscVar.b = null;
                }
                qscVar.e = null;
                tpcVar.J.release();
                if (tpcVar.r != null) {
                    tpcVar.c("eglBase detach and release.");
                    tpcVar.r.detachCurrent();
                    tpcVar.r.release();
                    tpcVar.r = null;
                }
                tpcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 2:
                ((tpc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 3:
                tpc tpcVar2 = (tpc) this.b;
                p35 p35Var = (p35) this.c;
                qsc qscVar2 = tpcVar2.s;
                rqc rqcVar2 = tpcVar2.w;
                if (op8.A(rqcVar2) && rqcVar2.g != null && (fArr = rqcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = rqcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = rqcVar2.l;
                    int i = (int) (rqcVar2.i[0] / f3);
                    int i2 = (int) (rqcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, rqcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, rqcVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    ge5 ge5Var = (ge5) p35Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        pl.e3(new ji4(ge5Var, createBitmap, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                qqc qqcVar = (qqc) this.b;
                qqcVar.V.a(new ypc(qqcVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 5:
                qqc qqcVar2 = (qqc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                hrc.T = false;
                hrc.b();
                ViewPropertyAnimator duration = qqcVar2.L.animate().setDuration(150L);
                k63 k63Var = k63.f;
                duration.setInterpolator(k63Var).start();
                qqcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
                qqcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
                qqcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
                qqcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
                qqcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(k63Var).start();
                qqcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k63Var).start();
                qqcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k63Var).start();
                qqcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(k63Var).start();
                valueAnimator.addListener(new fqc(qqcVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(k63Var);
                valueAnimator.start();
                return;
            case 6:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((rt1) this.c);
                return;
            case 9:
                wtc wtcVar = (wtc) this.b;
                otc otcVar = (otc) this.c;
                if (wtcVar.c == 0 && wtcVar.L == otcVar && otcVar.R) {
                    otcVar.R = false;
                    otcVar.f0 = -1;
                    otcVar.invalidate();
                    return;
                }
                return;
            case 10:
                l7 l7Var = (l7) this.c;
                if (((wtc) this.b).Y == l7Var) {
                    pl.G3(l7Var);
                    return;
                }
                return;
            case 11:
                wtc wtcVar2 = (wtc) this.b;
                String str = (String) this.c;
                wtcVar2.k0 = false;
                if (wtcVar2.c == 0) {
                    otc otcVar2 = wtcVar2.L;
                    if (otcVar2 != null) {
                        otcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    wtcVar2.g0 = str.trim();
                    wtcVar2.h0 = wtcVar2.b().size();
                    otc otcVar3 = wtcVar2.L;
                    if (otcVar3 != null) {
                        otcVar3.setRevertShown(true);
                        wtcVar2.L.setRebuildNext(true);
                    }
                    wtcVar2.p();
                    otc otcVar4 = wtcVar2.L;
                    if (otcVar4 != null) {
                        otcVar4.setRebuildNext(false);
                        wtcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    ve4.b("VoiceLive: field: style failed");
                    otc otcVar5 = wtcVar2.L;
                    if (otcVar5 != null) {
                        otcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 12:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 13:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((jic) this.c);
                return;
            case 14:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                jpb jpbVar = (jpb) ((uuc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new jmc(jpbVar, atomicBoolean, (byte) 15), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 15:
                a();
                return;
            case 16:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((jic) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 17:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(qf6.M0(2131748522, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new ze6(pl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 18:
                ((xj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 19:
                mp7[] mp7VarArr = (mp7[]) this.b;
                mp7VarArr[0].setOnDismissListener(new jf8((TLRPC.User) this.c, (byte) 17));
                mp7VarArr[0].dismiss();
                return;
            case 20:
                ((dy0) this.b).a((Canvas) this.c);
                return;
            case 21:
                ((ixc) this.b).e((Canvas) this.c);
                return;
            case 22:
                ((ixc) this.b).f((Canvas) this.c);
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((txc) this.b).h);
                return;
            case 24:
                vxc vxcVar = (vxc) this.b;
                xxc xxcVar = (xxc) this.c;
                vxcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = vxcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = vxcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vxcVar.j);
                        EGLSurface eGLSurface2 = xxcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(vxcVar.i, eGLSurface2);
                        }
                        xxcVar.h = EGL14.EGL_NO_SURFACE;
                        if (vxcVar.f.length == 0) {
                            vxcVar.b();
                        }
                    }
                    return;
                } finally {
                    xxcVar.b.release();
                }
            case 25:
                ((qic) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 26:
                ezc ezcVar = (ezc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!ezcVar.b1 && userFull != null) {
                    ezcVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    ezcVar.d(cardVar);
                    return;
                }
                return;
            case 27:
                hzc hzcVar = (hzc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof ywc) {
                    hzcVar.getClass();
                    if (c41.a(eVar)) {
                        c41.b0(eVar).I(2131623990, qf6.M0(2131742723, null), qf6.M0(2131742722, null)).j();
                    }
                }
                hzcVar.finishFragment();
                return;
            case 28:
                nzc nzcVar = (nzc) this.b;
                nzcVar.getClass();
                ((e75) this.c).C();
                nzcVar.a.g3.O(true);
                return;
            default:
                nzc nzcVar2 = (nzc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nzcVar2.getResourceProvider(), nzcVar2.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131742766, null);
                alertDialog$Builder.a.U = qf6.M0(2131742768, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.j(qf6.M0(2131742771, null), new k2a(nzcVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
        }
    }
}
