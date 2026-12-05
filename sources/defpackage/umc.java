package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PowerManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.EglBase;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class umc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public umc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        wqb wqbVar = (wqb) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (wqbVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) wqbVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override
    public final void run() {
        afb afbVar;
        oo3 oo3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                bnc bncVar = (bnc) this.b;
                f84 f84Var = (f84) this.c;
                Throwable cause = f84Var.getCause();
                if ((cause instanceof xq6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    ef4.g(f84Var, true);
                    ef4.d("av1 codec failed, we think this codec is not supported");
                    kh7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = bnc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = bncVar.O;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            ymc ymcVar = (ymc) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = ymcVar.d;
                                if (i3 < arrayList3.size()) {
                                    anc ancVar = (anc) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(ancVar.m) && !bnc.C0(ancVar.m)) {
                                        arrayList3.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        arrayList2.remove(i2);
                                        i2--;
                                    }
                                    i2++;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                    bncVar.O = arrayList;
                    if (arrayList != null) {
                        bncVar.j0(arrayList, bncVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = bncVar.n;
                if (textureView != null && ((!bncVar.F && (cause instanceof zq6)) || (cause instanceof fnb))) {
                    bncVar.F = true;
                    if (bncVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(bncVar.n);
                            viewGroup.removeView(bncVar.n);
                            viewGroup.addView(bncVar.n, indexOfChild);
                        }
                        wq3 wq3Var = bncVar.b;
                        if (wq3Var != null) {
                            wq3Var.postRunnable(new pub(bncVar, (byte) 27));
                            return;
                        }
                        t84 t84Var = bncVar.d;
                        TextureView textureView2 = bncVar.n;
                        t84Var.y1();
                        if (textureView2 != null && textureView2 == t84Var.X) {
                            t84Var.y1();
                            t84Var.i1();
                            t84Var.q1(null);
                            t84Var.f1(0, 0);
                        }
                        bncVar.d.s1(bncVar.n);
                        ArrayList arrayList4 = bncVar.O;
                        if (arrayList4 != null) {
                            bncVar.j0(arrayList4, bncVar.P);
                        } else {
                            boolean z = bncVar.W;
                            Uri uri = bncVar.S;
                            String str = bncVar.U;
                            if (z) {
                                bncVar.k0(uri, str, bncVar.T, bncVar.V);
                            } else {
                                bncVar.i0(uri, str);
                            }
                        }
                        bncVar.g0();
                        return;
                    }
                    return;
                }
                bncVar.K.onError(bncVar, f84Var);
                return;
            case 1:
                ((bnc) ((at9) this.b).f).L.v(true, (float[]) this.c);
                return;
            case 2:
                cnc cncVar = (cnc) this.b;
                if (cncVar.b == ((afb[]) this.c)[0]) {
                    if (kh7.e1().getBoolean("asr_video_captions", false) && (oo3Var = (afbVar = cncVar.b).f) != null && (DictationAsr.F((mo3) oo3Var.b) || DictationAsr.B((mo3) afbVar.f.b))) {
                        cncVar.b();
                    }
                    cncVar.a.a();
                    return;
                }
                return;
            case 3:
                cnc cncVar2 = (cnc) this.b;
                if (cncVar2.b == ((afb) this.c) && cncVar2.d) {
                    cncVar2.d();
                    return;
                }
                return;
            case 4:
                String str2 = wjc.a;
                ((o84) ((mnc) ((dkb) this.b).c)).a.G.M((gm2) this.c);
                return;
            case 5:
                ync yncVar = (ync) this.c;
                String str3 = wjc.a;
                t84 t84Var2 = ((o84) ((mnc) ((dkb) this.b).c)).a;
                t84Var2.k0 = yncVar;
                t84Var2.m.e(25, new bc3(yncVar));
                return;
            case 6:
                String str4 = wjc.a;
                dc3 dc3Var = ((o84) ((mnc) ((dkb) this.b).c)).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1030, new dw2(U, (Exception) this.c, (byte) 18));
                return;
            case 7:
                String str5 = wjc.a;
                dc3 dc3Var2 = ((o84) ((mnc) ((dkb) this.b).c)).a.s;
                ck U2 = dc3Var2.U();
                dc3Var2.V(U2, 1019, new dw2(U2, (String) this.c, (byte) 25));
                return;
            case 8:
                qnc qncVar = (qnc) this.b;
                ze4.H(qncVar.s);
                pl.e3(new umc(qncVar, ze4.K((TLRPC.Document) this.c), (byte) 9));
                return;
            case 9:
                qnc qncVar2 = (qnc) this.b;
                qncVar2.e = (File) this.c;
                qncVar2.a();
                return;
            case 10:
                unc uncVar = (unc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (uncVar.x != null) {
                        Bitmap bitmap2 = uncVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        uncVar.w = uncVar.x;
                    }
                    uncVar.x = bitmap;
                    Bitmap bitmap3 = uncVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    uncVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(uncVar.M);
                    uncVar.K.setShader(uncVar.H);
                    uncVar.invalidate();
                    int M = pl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = uncVar.getLayoutParams();
                    if (uncVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        uncVar.setVisibility(0);
                        uncVar.requestLayout();
                    }
                }
                uncVar.f = null;
                return;
            case 11:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 12:
                irc ircVar = (irc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ircVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                fsc fscVar = ircVar.w;
                if (fscVar != null) {
                    fscVar.d();
                    ircVar.w = null;
                }
                fuc fucVar = ircVar.s;
                euc eucVar = fucVar.d;
                eucVar.a = null;
                int[] iArr = eucVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    eucVar.b = null;
                }
                fucVar.e = null;
                ircVar.J.release();
                if (ircVar.r != null) {
                    ircVar.c("eglBase detach and release.");
                    ircVar.r.detachCurrent();
                    ircVar.r.release();
                    ircVar.r = null;
                }
                ircVar.e.clear();
                countDownLatch.countDown();
                return;
            case 13:
                ((irc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 14:
                irc ircVar2 = (irc) this.b;
                x35 x35Var = (x35) this.c;
                fuc fucVar2 = ircVar2.s;
                fsc fscVar2 = ircVar2.w;
                if (xq8.A(fscVar2) && fscVar2.g != null && (fArr = fscVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = fscVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = fscVar2.l;
                    int i4 = (int) (fscVar2.i[0] / f3);
                    int i5 = (int) (fscVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, fscVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, fscVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                    GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    ne5 ne5Var = (ne5) x35Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        pl.e3(new vh4(ne5Var, createBitmap, (byte) 25));
                        return;
                    }
                    return;
                }
                return;
            case 15:
                esc escVar = (esc) this.b;
                escVar.V.a(new nrc(escVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 16:
                esc escVar2 = (esc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                vsc.T = false;
                vsc.b();
                ViewPropertyAnimator duration = escVar2.L.animate().setDuration(150L);
                j63 j63Var = j63.f;
                duration.setInterpolator(j63Var).start();
                escVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                escVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                escVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                escVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                escVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(j63Var).start();
                escVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                escVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                escVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(j63Var).start();
                valueAnimator.addListener(new urc(escVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(j63Var);
                valueAnimator.start();
                return;
            case 17:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 18:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 19:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((qt1) this.c);
                return;
            case 20:
                lvc lvcVar = (lvc) this.b;
                dvc dvcVar = (dvc) this.c;
                if (lvcVar.c == 0 && lvcVar.L == dvcVar && dvcVar.R) {
                    dvcVar.R = false;
                    dvcVar.f0 = -1;
                    dvcVar.invalidate();
                    return;
                }
                return;
            case 21:
                m7 m7Var = (m7) this.c;
                if (((lvc) this.b).Y == m7Var) {
                    pl.G3(m7Var);
                    return;
                }
                return;
            case 22:
                lvc lvcVar2 = (lvc) this.b;
                String str6 = (String) this.c;
                lvcVar2.k0 = false;
                if (lvcVar2.c == 0) {
                    dvc dvcVar2 = lvcVar2.L;
                    if (dvcVar2 != null) {
                        dvcVar2.setBusy(false);
                        return;
                    }
                    return;
                } else if (str6 != null && !str6.trim().isEmpty()) {
                    lvcVar2.g0 = str6.trim();
                    lvcVar2.h0 = lvcVar2.b().size();
                    dvc dvcVar3 = lvcVar2.L;
                    if (dvcVar3 != null) {
                        dvcVar3.setRevertShown(true);
                        lvcVar2.L.setRebuildNext(true);
                    }
                    lvcVar2.p();
                    dvc dvcVar4 = lvcVar2.L;
                    if (dvcVar4 != null) {
                        dvcVar4.setRebuildNext(false);
                        lvcVar2.L.setBusy(false);
                        return;
                    }
                    return;
                } else {
                    ef4.b("VoiceLive: field: style failed");
                    dvc dvcVar5 = lvcVar2.L;
                    if (dvcVar5 != null) {
                        dvcVar5.setBusy(false);
                        return;
                    }
                    return;
                }
            case 23:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 24:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((yjc) this.c);
                return;
            case 25:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                wqb wqbVar = (wqb) ((jwc) this.b).c;
                if (atomicBoolean.get()) {
                    new Thread(new umc(wqbVar, atomicBoolean, (byte) 26), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ((yjc) this.b).a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 28:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ag6.M0(2131748522, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new jf6(pl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            default:
                ((fk5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
        }
    }
}
