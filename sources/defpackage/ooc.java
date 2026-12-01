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
public final class ooc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ooc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        mob mobVar = (mob) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (mobVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) mobVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        float[] fArr;
        switch (this.a) {
            case 0:
                soc socVar = (soc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                socVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                qpc qpcVar = socVar.w;
                if (qpcVar != null) {
                    qpcVar.d();
                    socVar.w = null;
                }
                qrc qrcVar = socVar.s;
                prc prcVar = qrcVar.d;
                prcVar.a = null;
                int[] iArr = prcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    prcVar.b = null;
                }
                qrcVar.e = null;
                socVar.J.release();
                if (socVar.r != null) {
                    socVar.c("eglBase detach and release.");
                    socVar.r.detachCurrent();
                    socVar.r.release();
                    socVar.r = null;
                }
                socVar.e.clear();
                countDownLatch.countDown();
                return;
            case 1:
                ((soc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 2:
                soc socVar2 = (soc) this.b;
                t25 t25Var = (t25) this.c;
                qrc qrcVar2 = socVar2.s;
                qpc qpcVar2 = socVar2.w;
                if (vo8.A(qpcVar2) && qpcVar2.g != null && (fArr = qpcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = qpcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = qpcVar2.l;
                    int i = (int) (qpcVar2.i[0] / f3);
                    int i2 = (int) (qpcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, qpcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, qpcVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    kd5 kd5Var = (kd5) t25Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        gl.d3(new nh4(kd5Var, createBitmap, (byte) 23));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ppc ppcVar = (ppc) this.b;
                ppcVar.V.a(new xoc(ppcVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 4:
                ppc ppcVar2 = (ppc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                gqc.T = false;
                gqc.b();
                ViewPropertyAnimator duration = ppcVar2.L.animate().setDuration(150L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                ppcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ppcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ppcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ppcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ppcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                ppcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                ppcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                ppcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                valueAnimator.addListener(new epc(ppcVar2, (byte) 2));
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
                wsc wscVar = (wsc) this.b;
                osc oscVar = (osc) this.c;
                if (wscVar.c == 0 && wscVar.L == oscVar && oscVar.R) {
                    oscVar.R = false;
                    oscVar.f0 = -1;
                    oscVar.invalidate();
                    return;
                }
                return;
            case 9:
                l7 l7Var = (l7) this.c;
                if (((wsc) this.b).Y == l7Var) {
                    gl.F3(l7Var);
                    return;
                }
                return;
            case 10:
                wsc wscVar2 = (wsc) this.b;
                String str = (String) this.c;
                wscVar2.k0 = false;
                if (wscVar2.c == 0) {
                    osc oscVar2 = wscVar2.L;
                    if (oscVar2 != null) {
                        oscVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    wscVar2.g0 = str.trim();
                    wscVar2.h0 = wscVar2.b().size();
                    osc oscVar3 = wscVar2.L;
                    if (oscVar3 != null) {
                        oscVar3.setRevertShown(true);
                        wscVar2.L.setRebuildNext(true);
                    }
                    wscVar2.q();
                    osc oscVar4 = wscVar2.L;
                    if (oscVar4 != null) {
                        oscVar4.setRebuildNext(false);
                        wscVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    Log.d("VoiceLive", "field: style failed");
                    osc oscVar5 = wscVar2.L;
                    if (oscVar5 != null) {
                        oscVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 11:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 12:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((ihc) this.c);
                return;
            case 13:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                mob mobVar = (mob) ((utc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new ooc(mobVar, atomicBoolean, (byte) 14), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((ihc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 16:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ue6.M0(2131748525, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new de6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 17:
                ((bj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 18:
                vo7[] vo7VarArr = (vo7[]) this.b;
                vo7VarArr[0].setOnDismissListener(new pe8((TLRPC.User) this.c, (byte) 17));
                vo7VarArr[0].dismiss();
                return;
            case 19:
                ((qx0) this.b).a((Canvas) this.c);
                return;
            case 20:
                ((iwc) this.b).e((Canvas) this.c);
                return;
            case 21:
                ((iwc) this.b).f((Canvas) this.c);
                return;
            case 22:
                ((ViewGroup) this.c).removeView(((twc) this.b).h);
                return;
            case 23:
                vwc vwcVar = (vwc) this.b;
                xwc xwcVar = (xwc) this.c;
                vwcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = vwcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = vwcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, vwcVar.j);
                        EGLSurface eGLSurface2 = xwcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(vwcVar.i, eGLSurface2);
                        }
                        xwcVar.h = EGL14.EGL_NO_SURFACE;
                        if (vwcVar.f.length == 0) {
                            vwcVar.b();
                        }
                    }
                    return;
                } finally {
                    xwcVar.b.release();
                }
            case 24:
                ((phc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 25:
                eyc eycVar = (eyc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!eycVar.b1 && userFull != null) {
                    eycVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    eycVar.d(cardVar);
                    return;
                }
                return;
            case 26:
                iyc iycVar = (iyc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof zvc) {
                    iycVar.getClass();
                    if (p31.a(eVar)) {
                        p31.b0(eVar).I(2131623990, ue6.M0(2131742731, null), ue6.M0(2131742730, null)).j();
                    }
                }
                iycVar.finishFragment();
                return;
            case 27:
                oyc oycVar = (oyc) this.b;
                oycVar.getClass();
                ((i65) this.c).C();
                oycVar.a.g3.O(true);
                return;
            case 28:
                oyc oycVar2 = (oyc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, oycVar2.getResourceProvider(), oycVar2.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131742774, null);
                alertDialog$Builder.a.U = ue6.M0(2131742776, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131742779, null), new q1a(oycVar2, (c) this.c, (byte) 26));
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
