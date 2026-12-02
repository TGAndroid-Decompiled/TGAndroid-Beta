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
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class olc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public olc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        qob qobVar = (qob) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (qobVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) qobVar.c) != null) {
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
                yoc yocVar = (yoc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                yocVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                wpc wpcVar = yocVar.w;
                if (wpcVar != null) {
                    wpcVar.d();
                    yocVar.w = null;
                }
                vrc vrcVar = yocVar.s;
                urc urcVar = vrcVar.d;
                urcVar.a = null;
                int[] iArr = urcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    urcVar.b = null;
                }
                vrcVar.e = null;
                yocVar.J.release();
                if (yocVar.r != null) {
                    yocVar.c("eglBase detach and release.");
                    yocVar.r.detachCurrent();
                    yocVar.r.release();
                    yocVar.r = null;
                }
                yocVar.e.clear();
                countDownLatch.countDown();
                return;
            case 2:
                ((yoc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 3:
                yoc yocVar2 = (yoc) this.b;
                t25 t25Var = (t25) this.c;
                vrc vrcVar2 = yocVar2.s;
                wpc wpcVar2 = yocVar2.w;
                if (zo8.A(wpcVar2) && wpcVar2.g != null && (fArr = wpcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = wpcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = wpcVar2.l;
                    int i = (int) (wpcVar2.i[0] / f3);
                    int i2 = (int) (wpcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, wpcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, wpcVar2.f[0], 0);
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
            case 4:
                vpc vpcVar = (vpc) this.b;
                vpcVar.V.a(new dpc(vpcVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 5:
                vpc vpcVar2 = (vpc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                mqc.T = false;
                mqc.b();
                ViewPropertyAnimator duration = vpcVar2.L.animate().setDuration(150L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                vpcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                vpcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                vpcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                valueAnimator.addListener(new kpc(vpcVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(q53Var);
                valueAnimator.start();
                return;
            case 6:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((dt1) this.c);
                return;
            case 9:
                btc btcVar = (btc) this.b;
                tsc tscVar = (tsc) this.c;
                if (btcVar.c == 0 && btcVar.L == tscVar && tscVar.R) {
                    tscVar.R = false;
                    tscVar.f0 = -1;
                    tscVar.invalidate();
                    return;
                }
                return;
            case 10:
                l7 l7Var = (l7) this.c;
                if (((btc) this.b).Y == l7Var) {
                    gl.F3(l7Var);
                    return;
                }
                return;
            case 11:
                btc btcVar2 = (btc) this.b;
                String str = (String) this.c;
                btcVar2.k0 = false;
                if (btcVar2.c == 0) {
                    tsc tscVar2 = btcVar2.L;
                    if (tscVar2 != null) {
                        tscVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    btcVar2.g0 = str.trim();
                    btcVar2.h0 = btcVar2.b().size();
                    tsc tscVar3 = btcVar2.L;
                    if (tscVar3 != null) {
                        tscVar3.setRevertShown(true);
                        btcVar2.L.setRebuildNext(true);
                    }
                    btcVar2.q();
                    tsc tscVar4 = btcVar2.L;
                    if (tscVar4 != null) {
                        tscVar4.setRebuildNext(false);
                        btcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    Log.d("VoiceLive", "field: style failed");
                    tsc tscVar5 = btcVar2.L;
                    if (tscVar5 != null) {
                        tscVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 12:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 13:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((ohc) this.c);
                return;
            case 14:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                qob qobVar = (qob) ((ztc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new olc(qobVar, atomicBoolean, (byte) 15), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 15:
                a();
                return;
            case 16:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((ohc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 17:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ue6.M0(2131748522, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new de6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 18:
                ((bj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 19:
                wo7[] wo7VarArr = (wo7[]) this.b;
                wo7VarArr[0].setOnDismissListener(new te8((TLRPC.User) this.c, (byte) 17));
                wo7VarArr[0].dismiss();
                return;
            case 20:
                ((qx0) this.b).a((Canvas) this.c);
                return;
            case 21:
                ((mwc) this.b).e((Canvas) this.c);
                return;
            case 22:
                ((mwc) this.b).f((Canvas) this.c);
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((xwc) this.b).h);
                return;
            case 24:
                zwc zwcVar = (zwc) this.b;
                bxc bxcVar = (bxc) this.c;
                zwcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = zwcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = zwcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, zwcVar.j);
                        EGLSurface eGLSurface2 = bxcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(zwcVar.i, eGLSurface2);
                        }
                        bxcVar.h = EGL14.EGL_NO_SURFACE;
                        if (zwcVar.f.length == 0) {
                            zwcVar.b();
                        }
                    }
                    return;
                } finally {
                    bxcVar.b.release();
                }
            case 25:
                ((vhc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 26:
                iyc iycVar = (iyc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (!iycVar.b1 && userFull != null) {
                    iycVar.D1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = userFull.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    iycVar.d(cardVar);
                    return;
                }
                return;
            case 27:
                myc mycVar = (myc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof dwc) {
                    mycVar.getClass();
                    if (p31.a(eVar)) {
                        p31.b0(eVar).I(2131623990, ue6.M0(2131742726, null), ue6.M0(2131742725, null)).j();
                    }
                }
                mycVar.finishFragment();
                return;
            case 28:
                syc sycVar = (syc) this.b;
                sycVar.getClass();
                ((i65) this.c).C();
                sycVar.a.g3.O(true);
                return;
            default:
                syc sycVar2 = (syc) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sycVar2.getResourceProvider(), sycVar2.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131742769, null);
                alertDialog$Builder.a.U = ue6.M0(2131742771, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131742774, null), new u1a(sycVar2, (c) this.c, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
        }
    }
}
