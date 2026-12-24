package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PowerManager;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.EglBase;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class dtc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public dtc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        awb awbVar = (awb) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (awbVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) awbVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        int i;
        float[] fArr;
        switch (this.a) {
            case 0:
                ftc ftcVar = (ftc) this.b;
                if (ftcVar.b == ((wjb) this.c) && ftcVar.d) {
                    ftcVar.j();
                    return;
                }
                return;
            case 1:
                String str = spc.a;
                ((j94) ((qtc) ((zob) this.b).c)).a.G.H((zm2) this.c);
                return;
            case 2:
                buc bucVar = (buc) this.c;
                String str2 = spc.a;
                o94 o94Var = ((j94) ((qtc) ((zob) this.b).c)).a;
                o94Var.k0 = bucVar;
                o94Var.m.e(25, new sc3(bucVar));
                return;
            case 3:
                String str3 = spc.a;
                uc3 uc3Var = ((j94) ((qtc) ((zob) this.b).c)).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1030, new vw2(U, (Exception) this.c, (byte) 18));
                return;
            case 4:
                String str4 = spc.a;
                uc3 uc3Var2 = ((j94) ((qtc) ((zob) this.b).c)).a.s;
                ok U2 = uc3Var2.U();
                uc3Var2.V(U2, 1019, new vw2(U2, (String) this.c, (byte) 25));
                return;
            case 5:
                ttc ttcVar = (ttc) this.b;
                uf4.I(ttcVar.E);
                bm.g3(new dtc(ttcVar, uf4.L((TLRPC.Document) this.c), (byte) 6));
                return;
            case 6:
                ttc ttcVar2 = (ttc) this.b;
                ttcVar2.r = (File) this.c;
                ttcVar2.b();
                return;
            case 7:
                xtc xtcVar = (xtc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (xtcVar.x != null) {
                        Bitmap bitmap2 = xtcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        xtcVar.w = xtcVar.x;
                    }
                    xtcVar.x = bitmap;
                    Bitmap bitmap3 = xtcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    xtcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(xtcVar.M);
                    xtcVar.K.setShader(xtcVar.H);
                    xtcVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = xtcVar.getLayoutParams();
                    if (xtcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        xtcVar.setVisibility(0);
                        xtcVar.requestLayout();
                    }
                }
                xtcVar.f = null;
                return;
            case 8:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 9:
                kxc kxcVar = (kxc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                kxcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                iyc iycVar = kxcVar.w;
                if (iycVar != null) {
                    iycVar.d();
                    kxcVar.w = null;
                }
                i0d i0dVar = kxcVar.s;
                h0d h0dVar = i0dVar.d;
                h0dVar.a = null;
                int[] iArr = h0dVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    h0dVar.b = null;
                }
                i0dVar.e = null;
                kxcVar.J.release();
                if (kxcVar.r != null) {
                    kxcVar.c("eglBase detach and release.");
                    kxcVar.r.detachCurrent();
                    kxcVar.r.release();
                    kxcVar.r = null;
                }
                kxcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 10:
                ((kxc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 11:
                kxc kxcVar2 = (kxc) this.b;
                c45 c45Var = (c45) this.c;
                i0d i0dVar2 = kxcVar2.s;
                iyc iycVar2 = kxcVar2.w;
                if (vu8.B(iycVar2) && iycVar2.g != null && (fArr = iycVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = iycVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = iycVar2.l;
                    int i2 = (int) (iycVar2.i[0] / f3);
                    int i3 = (int) (iycVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, iycVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, iycVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i2 * i3) << 2);
                    GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    jh5 jh5Var = (jh5) c45Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        bm.g3(new pi4(jh5Var, createBitmap, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                hyc hycVar = (hyc) this.b;
                hycVar.V.a(new pxc(hycVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 13:
                hyc hycVar2 = (hyc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                yyc.T = false;
                yyc.b();
                ViewPropertyAnimator duration = hycVar2.L.animate().setDuration(150L);
                a73 a73Var = a73.f;
                duration.setInterpolator(a73Var).start();
                hycVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                hycVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                hycVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                hycVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                hycVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(a73Var).start();
                hycVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(a73Var).start();
                hycVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(a73Var).start();
                hycVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(a73Var).start();
                valueAnimator.addListener(new xxc(hycVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(a73Var);
                valueAnimator.start();
                return;
            case 14:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 15:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 16:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((pt1) this.c);
                return;
            case 17:
                q1d q1dVar = (q1d) this.b;
                String str5 = (String) this.c;
                q1dVar.n0 = false;
                if (q1dVar.c == 0) {
                    h1d h1dVar = q1dVar.O;
                    if (h1dVar != null) {
                        h1dVar.setBusy(false);
                        return;
                    }
                    return;
                } else if (str5 != null && !str5.trim().isEmpty()) {
                    q1dVar.j0 = str5.trim();
                    q1dVar.k0 = q1dVar.b().size();
                    h1d h1dVar2 = q1dVar.O;
                    if (h1dVar2 != null) {
                        h1dVar2.setRevertShown(true);
                        q1dVar.O.setRebuildNext(true);
                    }
                    q1dVar.r();
                    h1d h1dVar3 = q1dVar.O;
                    if (h1dVar3 != null) {
                        h1dVar3.setRebuildNext(false);
                        q1dVar.O.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    zf4.b("VoiceLive: field: style failed");
                    h1d h1dVar4 = q1dVar.O;
                    if (h1dVar4 != null) {
                        h1dVar4.setBusy(false);
                        return;
                    }
                    return;
                }
            case 18:
                q1d q1dVar2 = (q1d) this.b;
                h1d h1dVar5 = (h1d) this.c;
                if (q1dVar2.c == 0 && q1dVar2.O == h1dVar5 && h1dVar5.Q) {
                    h1dVar5.Q = false;
                    h1dVar5.e0 = -1;
                    h1dVar5.invalidate();
                    return;
                }
                return;
            case 19:
                n7 n7Var = (n7) this.c;
                if (((q1d) this.b).b0 == n7Var) {
                    bm.I3(n7Var);
                    return;
                }
                return;
            case 20:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 21:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((vpc) this.c);
                return;
            case 22:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                awb awbVar = (awb) ((o2d) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new dtc(awbVar, atomicBoolean, (byte) 23), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 23:
                a();
                return;
            case 24:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((vpc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 25:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(wi6.M0(2131748448, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new fi6(bm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 26:
                ((zm5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 27:
                ct7[] ct7VarArr = (ct7[]) this.b;
                ct7VarArr[0].setOnDismissListener(new qk8((TLRPC.User) this.c, (byte) 18));
                ct7VarArr[0].dismiss();
                return;
            case 28:
                ((jy0) this.b).a((Canvas) this.c);
                return;
            default:
                ((b5d) this.b).e((Canvas) this.c);
                return;
        }
    }
}
