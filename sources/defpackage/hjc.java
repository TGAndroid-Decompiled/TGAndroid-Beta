package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class hjc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hjc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        zfb zfbVar;
        wo3 wo3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ijc ijcVar = (ijc) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList2 = ijcVar.e;
                ArrayList arrayList3 = ijcVar.d;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject).chats);
                }
                li7.s1(ijcVar.a).d4(arrayList3, false);
                ijcVar.c = false;
                ijcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 1:
                yjc yjcVar = (yjc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList4 = yjcVar.a2;
                arrayList4.clear();
                yjcVar.m2 = -1;
                if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                    li7 s1 = li7.s1(yjcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i3);
                        i3++;
                        long n = fi3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList4.add(b22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size3 = arrayList6.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = fi3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                yjcVar.b1(true, true);
                return;
            case 2:
                pd6 pd6Var = (pd6) this.b;
                if (((zia) this.c).a instanceof i2) {
                    pd6Var.cancel(false);
                    return;
                }
                return;
            case 3:
                ((VideoAds) this.c).lambda$showPremium$19((os8) this.b);
                return;
            case 4:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$show$16((xkc) this.b);
                return;
            case 6:
                jj5.U0((Context) this.c, null, (d83) this.b, null);
                return;
            case 7:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.c, (Point) this.b);
                return;
            case 8:
                VideoFileRenderer.a((VideoFileRenderer) this.c, (VideoFrame) this.b);
                return;
            case 9:
                VideoFileRenderer.c((VideoFileRenderer) this.c, (CountDownLatch) this.b);
                return;
            case 10:
                tnc tncVar = (tnc) this.c;
                m84 m84Var = (m84) this.b;
                Throwable cause = m84Var.getCause();
                if ((cause instanceof hs6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    lf4.g(m84Var, true);
                    lf4.d("av1 codec failed, we think this codec is not supported");
                    li7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = tnc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = tncVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            qnc qncVar = (qnc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = qncVar.d;
                                if (i5 < arrayList8.size()) {
                                    snc sncVar = (snc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(sncVar.m) && !tnc.C0(sncVar.m)) {
                                        arrayList8.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                } else {
                                    if (arrayList8.isEmpty()) {
                                        arrayList7.remove(i4);
                                        i4--;
                                    }
                                    i4++;
                                }
                            }
                        }
                        arrayList = arrayList7;
                    }
                    tncVar.O = arrayList;
                    if (arrayList != null) {
                        tncVar.j0(arrayList, tncVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = tncVar.n;
                if (textureView != null && ((!tncVar.F && (cause instanceof js6)) || (cause instanceof fob))) {
                    tncVar.F = true;
                    if (tncVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(tncVar.n);
                            viewGroup.removeView(tncVar.n);
                            viewGroup.addView(tncVar.n, indexOfChild);
                        }
                        dr3 dr3Var = tncVar.b;
                        if (dr3Var != null) {
                            dr3Var.postRunnable(new jnc(tncVar, (byte) 1));
                            return;
                        }
                        a94 a94Var = tncVar.d;
                        TextureView textureView2 = tncVar.n;
                        a94Var.y1();
                        if (textureView2 != null && textureView2 == a94Var.X) {
                            a94Var.y1();
                            a94Var.i1();
                            a94Var.q1(null);
                            a94Var.f1(0, 0);
                        }
                        tncVar.d.s1(tncVar.n);
                        ArrayList arrayList9 = tncVar.O;
                        if (arrayList9 != null) {
                            tncVar.j0(arrayList9, tncVar.P);
                        } else {
                            boolean z = tncVar.W;
                            Uri uri = tncVar.S;
                            String str = tncVar.U;
                            if (z) {
                                tncVar.k0(uri, str, tncVar.T, tncVar.V);
                            } else {
                                tncVar.i0(uri, str);
                            }
                        }
                        tncVar.g0();
                        return;
                    }
                    return;
                }
                tncVar.K.onError(tncVar, m84Var);
                return;
            case 11:
                ((tnc) ((yt9) this.c).f).L.r(true, (float[]) this.b);
                return;
            case 12:
                unc uncVar = (unc) this.c;
                if (uncVar.b == ((zfb[]) this.b)[0]) {
                    if (li7.e1().getBoolean("asr_video_captions", false) && (wo3Var = (zfbVar = uncVar.b).f) != null && (DictationAsr.F((uo3) wo3Var.b) || DictationAsr.B((uo3) zfbVar.f.b))) {
                        uncVar.b();
                    }
                    uncVar.a.a();
                    return;
                }
                return;
            case 13:
                unc uncVar2 = (unc) this.c;
                if (uncVar2.b == ((zfb) this.b) && uncVar2.d) {
                    uncVar2.d();
                    return;
                }
                return;
            case 14:
                String str2 = nkc.a;
                ((v84) ((eoc) ((qec) this.c).c)).a.G.H((pm2) this.b);
                return;
            case 15:
                poc pocVar = (poc) this.b;
                String str3 = nkc.a;
                a94 a94Var2 = ((v84) ((eoc) ((qec) this.c).c)).a;
                a94Var2.k0 = pocVar;
                a94Var2.m.e(25, new jc3(pocVar));
                return;
            case 16:
                String str4 = nkc.a;
                lc3 lc3Var = ((v84) ((eoc) ((qec) this.c).c)).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1030, new lw2(U, (Exception) this.b, (byte) 18));
                return;
            case 17:
                String str5 = nkc.a;
                lc3 lc3Var2 = ((v84) ((eoc) ((qec) this.c).c)).a.s;
                nk U2 = lc3Var2.U();
                lc3Var2.V(U2, 1019, new lw2(U2, (String) this.b, (byte) 25));
                return;
            case 18:
                hoc hocVar = (hoc) this.c;
                gf4.H(hocVar.s);
                am.f3(new hjc(hocVar, gf4.K((TLRPC.Document) this.b), (byte) 19));
                return;
            case 19:
                hoc hocVar2 = (hoc) this.c;
                hocVar2.e = (File) this.b;
                hocVar2.a();
                return;
            case 20:
                loc locVar = (loc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (locVar.x != null) {
                        Bitmap bitmap2 = locVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        locVar.w = locVar.x;
                    }
                    locVar.x = bitmap;
                    Bitmap bitmap3 = locVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    locVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(locVar.M);
                    locVar.K.setShader(locVar.H);
                    locVar.invalidate();
                    int M = am.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = locVar.getLayoutParams();
                    if (locVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        locVar.setVisibility(0);
                        locVar.requestLayout();
                    }
                }
                locVar.f = null;
                return;
            case 21:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 22:
                zrc zrcVar = (zrc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                zrcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                wsc wscVar = zrcVar.w;
                if (wscVar != null) {
                    wscVar.d();
                    zrcVar.w = null;
                }
                vuc vucVar = zrcVar.s;
                uuc uucVar = vucVar.d;
                uucVar.a = null;
                int[] iArr = uucVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    uucVar.b = null;
                }
                vucVar.e = null;
                zrcVar.J.release();
                if (zrcVar.r != null) {
                    zrcVar.c("eglBase detach and release.");
                    zrcVar.r.detachCurrent();
                    zrcVar.r.release();
                    zrcVar.r = null;
                }
                zrcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 23:
                ((zrc) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 24:
                zrc zrcVar2 = (zrc) this.c;
                c35 c35Var = (c35) this.b;
                vuc vucVar2 = zrcVar2.s;
                wsc wscVar2 = zrcVar2.w;
                if (zr8.A(wscVar2) && wscVar2.g != null && (fArr = wscVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = wscVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = wscVar2.l;
                    int i6 = (int) (wscVar2.i[0] / f3);
                    int i7 = (int) (wscVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, wscVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, wscVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                    GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    yf5 yf5Var = (yf5) c35Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        am.f3(new ci4(yf5Var, createBitmap, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                vsc vscVar = (vsc) this.c;
                vscVar.V.a(new esc(vscVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 26:
                vsc vscVar2 = (vsc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                mtc.T = false;
                mtc.b();
                ViewPropertyAnimator duration = vscVar2.L.animate().setDuration(150L);
                r63 r63Var = r63.f;
                duration.setInterpolator(r63Var).start();
                vscVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                vscVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                vscVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                vscVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                vscVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(r63Var).start();
                vscVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r63Var).start();
                vscVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r63Var).start();
                vscVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(r63Var).start();
                valueAnimator.addListener(new lsc(vscVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(r63Var);
                valueAnimator.start();
                return;
            case 27:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            case 28:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$59((wt1) this.b);
                return;
        }
    }
}
