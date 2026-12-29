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
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class lkf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public lkf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        float[] fArr;
        PowerManager.WakeLock wakeLock;
        switch (this.a) {
            case 0:
                okf okfVar = (okf) this.b;
                t15 t15Var = (t15) this.c;
                knf knfVar = okfVar.s;
                llf llfVar = okfVar.w;
                if (nu8.B(llfVar) && llfVar.g != null && (fArr = llfVar.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = llfVar.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = llfVar.l;
                    int i = (int) (llfVar.i[0] / f3);
                    int i2 = (int) (llfVar.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, llfVar.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, llfVar.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    nh5 nh5Var = (nh5) t15Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        nm.h3(new va5(nh5Var, createBitmap, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jlf jlfVar = (jlf) this.b;
                jlfVar.Y.a(new tkf(jlfVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 2:
                jlf jlfVar2 = (jlf) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                amf.W = false;
                amf.b();
                ViewPropertyAnimator duration = jlfVar2.O.animate().setDuration(150L);
                i63 i63Var = i63.f;
                duration.setInterpolator(i63Var).start();
                jlfVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
                jlfVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
                jlfVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
                jlfVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
                jlfVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i63Var).start();
                jlfVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i63Var).start();
                jlfVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i63Var).start();
                jlfVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i63Var).start();
                valueAnimator.addListener(new blf(jlfVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(i63Var);
                valueAnimator.start();
                return;
            case 3:
                ((VoIPService) this.b).lambda$startScreenCapture$61((y1d) this.c);
                return;
            case 4:
                ((VoIPService) this.b).lambda$startGroupCall$24((ayc) this.c);
                return;
            case 5:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((tt1) this.c);
                return;
            case 6:
                sof sofVar = (sof) this.b;
                String str = (String) this.c;
                sofVar.q0 = false;
                if (sofVar.c == 0) {
                    iof iofVar = sofVar.R;
                    if (iofVar != null) {
                        iofVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    sofVar.m0 = str.trim();
                    sofVar.n0 = sofVar.a().size();
                    iof iofVar2 = sofVar.R;
                    if (iofVar2 != null) {
                        iofVar2.setRevertShown(true);
                        sofVar.R.setRebuildNext(true);
                    }
                    sofVar.p();
                    iof iofVar3 = sofVar.R;
                    if (iofVar3 != null) {
                        iofVar3.setRebuildNext(false);
                        sofVar.R.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    ug4.b("VoiceLive: field: style failed");
                    iof iofVar4 = sofVar.R;
                    if (iofVar4 != null) {
                        iofVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 7:
                sof sofVar2 = (sof) this.b;
                iof iofVar5 = (iof) this.c;
                if (sofVar2.c == 0 && sofVar2.R == iofVar5 && iofVar5.T) {
                    iofVar5.T = false;
                    iofVar5.h0 = -1;
                    iofVar5.invalidate();
                    return;
                }
                return;
            case 8:
                l7 l7Var = (l7) this.c;
                if (((sof) this.b).e0 == l7Var) {
                    nm.J3(l7Var);
                    return;
                }
                return;
            case 9:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 10:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((nbf) this.c);
                return;
            case 11:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                ul9 ul9Var = (ul9) ((qpf) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new lkf(ul9Var, atomicBoolean, (byte) 12), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 12:
                ul9 ul9Var2 = (ul9) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (ul9Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) ul9Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 13:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((nbf) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 14:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(fj6.M0(2131748415, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new xh6(nm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 15:
                ((rm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 16:
                pvf pvfVar = new pvf();
                pvfVar.v0((TL_wallet.nftItem) this.c);
                ((wrf) this.b).presentFragment(pvfVar);
                return;
            case 17:
                kt7[] kt7VarArr = (kt7[]) this.b;
                kt7VarArr[0].setOnDismissListener(new jk8((k2d) this.c, (byte) 18));
                kt7VarArr[0].dismiss();
                return;
            case 18:
                ((vy0) this.b).a((Canvas) this.c);
                return;
            case 19:
                ((fsf) this.b).e((Canvas) this.c);
                return;
            case 20:
                ((fsf) this.b).f((Canvas) this.c);
                return;
            case 21:
                ((ViewGroup) this.c).removeView(((qsf) this.b).h);
                return;
            case 22:
                ssf ssfVar = (ssf) this.b;
                usf usfVar = (usf) this.c;
                ssfVar.getClass();
                try {
                    EGLDisplay eGLDisplay = ssfVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = ssfVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, ssfVar.j);
                        EGLSurface eGLSurface2 = usfVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(ssfVar.i, eGLSurface2);
                        }
                        usfVar.h = EGL14.EGL_NO_SURFACE;
                        if (ssfVar.f.length == 0) {
                            ssfVar.b();
                        }
                    }
                    return;
                } finally {
                    usfVar.b.release();
                }
            case 23:
                ((ubf) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 24:
                auf aufVar = (auf) this.b;
                l2d l2dVar = (l2d) this.c;
                if (!aufVar.e1 && l2dVar != null) {
                    aufVar.G1 = SystemClock.elapsedRealtime();
                    TL_wallet.card cardVar = l2dVar.wallet_card;
                    if (cardVar == null) {
                        cardVar = new TL_wallet.card();
                    }
                    aufVar.d(cardVar);
                    return;
                }
                return;
            case 25:
                euf eufVar = (euf) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof wrf) {
                    eufVar.getClass();
                    if (v41.a(eVar)) {
                        v41.b0(eVar).I(2131623990, fj6.M0(2131742496, null), fj6.M0(2131742495, null)).j();
                    }
                }
                eufVar.finishFragment();
                return;
            case 26:
                luf lufVar = (luf) this.b;
                lufVar.getClass();
                ((fb5) this.c).C();
                lufVar.a.j3.O(true);
                return;
            case 27:
                luf lufVar2 = (luf) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lufVar2.getResourceProvider(), lufVar2.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131742539, null);
                alertDialog$Builder.a.X = fj6.M0(2131742541, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131742544, null), new wkf(lufVar2, (c) this.c, (byte) 4));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 28:
                ((ze[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            default:
                ((ViewGroup) this.c).removeView(((tvf) this.b).h);
                return;
        }
    }
}
