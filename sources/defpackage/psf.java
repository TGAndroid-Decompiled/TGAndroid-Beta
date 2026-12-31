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
public final class psf implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public psf(Object obj, Object obj2, byte b) {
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
                ssf ssfVar = (ssf) this.b;
                dz4 dz4Var = (dz4) this.c;
                nvf nvfVar = ssfVar.s;
                otf otfVar = ssfVar.w;
                if (qp8.B(otfVar) && otfVar.g != null && (fArr = otfVar.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = otfVar.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = otfVar.l;
                    int i = (int) (otfVar.i[0] / f3);
                    int i2 = (int) (otfVar.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, otfVar.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, otfVar.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                    GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    qe5 qe5Var = (qe5) dz4Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        pm.h3(new b85(qe5Var, createBitmap, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mtf mtfVar = (mtf) this.b;
                mtfVar.Y.a(new xsf(mtfVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 2:
                mtf mtfVar2 = (mtf) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                duf.W = false;
                duf.b();
                ViewPropertyAnimator duration = mtfVar2.O.animate().setDuration(150L);
                t43 t43Var = t43.f;
                duration.setInterpolator(t43Var).start();
                mtfVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                mtfVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                mtfVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                mtfVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                mtfVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t43Var).start();
                mtfVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                mtfVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                mtfVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43Var).start();
                valueAnimator.addListener(new etf(mtfVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(t43Var);
                valueAnimator.start();
                return;
            case 3:
                ((VoIPService) this.b).lambda$startScreenCapture$61((g8d) this.c);
                return;
            case 4:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((vs1) this.c);
                return;
            case 5:
                ((VoIPService) this.b).lambda$startGroupCall$24((i4d) this.c);
                return;
            case 6:
                vwf vwfVar = (vwf) this.b;
                String str = (String) this.c;
                vwfVar.q0 = false;
                if (vwfVar.c == 0) {
                    lwf lwfVar = vwfVar.R;
                    if (lwfVar != null) {
                        lwfVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str != null && !str.trim().isEmpty()) {
                    vwfVar.m0 = str.trim();
                    vwfVar.n0 = vwfVar.a().size();
                    lwf lwfVar2 = vwfVar.R;
                    if (lwfVar2 != null) {
                        lwfVar2.setRevertShown(true);
                        vwfVar.R.setRebuildNext(true);
                    }
                    vwfVar.r();
                    lwf lwfVar3 = vwfVar.R;
                    if (lwfVar3 != null) {
                        lwfVar3.setRebuildNext(false);
                        vwfVar.R.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    qe4.b("VoiceLive: field: style failed");
                    lwf lwfVar4 = vwfVar.R;
                    if (lwfVar4 != null) {
                        lwfVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 7:
                vwf vwfVar2 = (vwf) this.b;
                lwf lwfVar5 = (lwf) this.c;
                if (vwfVar2.c == 0 && vwfVar2.R == lwfVar5 && lwfVar5.T) {
                    lwfVar5.T = false;
                    lwfVar5.h0 = -1;
                    lwfVar5.invalidate();
                    return;
                }
                return;
            case 8:
                n7 n7Var = (n7) this.c;
                if (((vwf) this.b).e0 == n7Var) {
                    pm.J3(n7Var);
                    return;
                }
                return;
            case 9:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 10:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((rjf) this.c);
                return;
            case 11:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                k49 k49Var = (k49) ((txf) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new psf(k49Var, atomicBoolean, (byte) 12), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 12:
                k49 k49Var2 = (k49) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (k49Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) k49Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 13:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((rjf) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 14:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(rf6.M0(2131748415, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new je6(pm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 15:
                ((nj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 16:
                m3g m3gVar = new m3g();
                m3gVar.u0((wud) this.c);
                ((wzf) this.b).presentFragment(m3gVar);
                return;
            case 17:
                ep7[] ep7VarArr = (ep7[]) this.b;
                ep7VarArr[0].setOnDismissListener(new of8((s8d) this.c, (byte) 18));
                ep7VarArr[0].dismiss();
                return;
            case 18:
                ((ky0) this.b).a((Canvas) this.c);
                return;
            case 19:
                ((f0g) this.b).e((Canvas) this.c);
                return;
            case 20:
                ((f0g) this.b).f((Canvas) this.c);
                return;
            case 21:
                ((ViewGroup) this.c).removeView(((q0g) this.b).h);
                return;
            case 22:
                s0g s0gVar = (s0g) this.b;
                u0g u0gVar = (u0g) this.c;
                s0gVar.getClass();
                try {
                    EGLDisplay eGLDisplay = s0gVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = s0gVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, s0gVar.j);
                        EGLSurface eGLSurface2 = u0gVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(s0gVar.i, eGLSurface2);
                        }
                        u0gVar.h = EGL14.EGL_NO_SURFACE;
                        if (s0gVar.f.length == 0) {
                            s0gVar.b();
                        }
                    }
                    return;
                } finally {
                    u0gVar.b.release();
                }
            case 23:
                ((yjf) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 24:
                y1g y1gVar = (y1g) this.b;
                t8d t8dVar = (t8d) this.c;
                if (!y1gVar.e1 && t8dVar != null) {
                    y1gVar.G1 = SystemClock.elapsedRealtime();
                    oud oudVar = t8dVar.wallet_card;
                    if (oudVar == null) {
                        oudVar = new oud();
                    }
                    y1gVar.d(oudVar);
                    return;
                }
                return;
            case 25:
                c2g c2gVar = (c2g) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof wzf) {
                    c2gVar.getClass();
                    if (j41.a(eVar)) {
                        j41.b0(eVar).I(2131623990, rf6.M0(2131742494, null), rf6.M0(2131742493, null)).j();
                    }
                }
                c2gVar.finishFragment();
                return;
            case 26:
                j2g j2gVar = (j2g) this.b;
                j2gVar.getClass();
                ((l85) this.c).C();
                j2gVar.a.j3.O(true);
                return;
            case 27:
                j2g j2gVar2 = (j2g) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j2gVar2.getResourceProvider(), j2gVar2.getParentActivity());
                alertDialog$Builder.a.V = rf6.M0(2131742537, null);
                alertDialog$Builder.a.X = rf6.M0(2131742539, null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.j(rf6.M0(2131742542, null), new vtf(j2gVar2, (c) this.c, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 28:
                ((bf[]) this.b)[0].dismiss();
                ((Runnable) this.c).run();
                return;
            default:
                ((ViewGroup) this.c).removeView(((q3g) this.b).h);
                return;
        }
    }
}
