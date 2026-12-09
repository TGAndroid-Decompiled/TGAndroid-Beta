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
public final class rjc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public rjc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        egb egbVar;
        xo3 xo3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                sjc sjcVar = (sjc) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList2 = sjcVar.e;
                ArrayList arrayList3 = sjcVar.d;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject).chats);
                }
                xi7.s1(sjcVar.a).d4(arrayList3, false);
                sjcVar.c = false;
                sjcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 1:
                ikc ikcVar = (ikc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList4 = ikcVar.a2;
                arrayList4.clear();
                ikcVar.m2 = -1;
                if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                    xi7 s1 = xi7.s1(ikcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i3);
                        i3++;
                        long n = gi3.n(peer);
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
                        long n2 = gi3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                ikcVar.b1(true, true);
                return;
            case 2:
                qd6 qd6Var = (qd6) this.b;
                if (((gja) this.c).a instanceof i2) {
                    qd6Var.cancel(false);
                    return;
                }
                return;
            case 3:
                ((VideoAds) this.c).lambda$showPremium$19((ys8) this.b);
                return;
            case 4:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$show$16((glc) this.b);
                return;
            case 6:
                kj5.U0((Context) this.c, null, (f83) this.b, null);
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
                doc docVar = (doc) this.c;
                n84 n84Var = (n84) this.b;
                Throwable cause = n84Var.getCause();
                if ((cause instanceof is6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    mf4.g(n84Var, true);
                    mf4.d("av1 codec failed, we think this codec is not supported");
                    xi7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = doc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = docVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            aoc aocVar = (aoc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = aocVar.d;
                                if (i5 < arrayList8.size()) {
                                    coc cocVar = (coc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(cocVar.m) && !doc.C0(cocVar.m)) {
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
                    docVar.O = arrayList;
                    if (arrayList != null) {
                        docVar.j0(arrayList, docVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = docVar.n;
                if (textureView != null && ((!docVar.F && (cause instanceof ks6)) || (cause instanceof job))) {
                    docVar.F = true;
                    if (docVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(docVar.n);
                            viewGroup.removeView(docVar.n);
                            viewGroup.addView(docVar.n, indexOfChild);
                        }
                        er3 er3Var = docVar.b;
                        if (er3Var != null) {
                            er3Var.postRunnable(new inc(docVar, (byte) 3));
                            return;
                        }
                        b94 b94Var = docVar.d;
                        TextureView textureView2 = docVar.n;
                        b94Var.y1();
                        if (textureView2 != null && textureView2 == b94Var.X) {
                            b94Var.y1();
                            b94Var.i1();
                            b94Var.q1(null);
                            b94Var.f1(0, 0);
                        }
                        docVar.d.s1(docVar.n);
                        ArrayList arrayList9 = docVar.O;
                        if (arrayList9 != null) {
                            docVar.j0(arrayList9, docVar.P);
                        } else {
                            boolean z = docVar.W;
                            Uri uri = docVar.S;
                            String str = docVar.U;
                            if (z) {
                                docVar.k0(uri, str, docVar.T, docVar.V);
                            } else {
                                docVar.i0(uri, str);
                            }
                        }
                        docVar.g0();
                        return;
                    }
                    return;
                }
                docVar.K.onError(docVar, n84Var);
                return;
            case 11:
                ((doc) ((gu9) this.c).f).L.r(true, (float[]) this.b);
                return;
            case 12:
                eoc eocVar = (eoc) this.c;
                if (eocVar.b == ((egb[]) this.b)[0]) {
                    if (xi7.e1().getBoolean("asr_video_captions", false) && (xo3Var = (egbVar = eocVar.b).f) != null && (DictationAsr.F((vo3) xo3Var.b) || DictationAsr.B((vo3) egbVar.f.b))) {
                        eocVar.b();
                    }
                    eocVar.a.a();
                    return;
                }
                return;
            case 13:
                eoc eocVar2 = (eoc) this.c;
                if (eocVar2.b == ((egb) this.b) && eocVar2.d) {
                    eocVar2.d();
                    return;
                }
                return;
            case 14:
                String str2 = wkc.a;
                ((w84) ((ooc) ((vec) this.c).c)).a.G.K((pm2) this.b);
                return;
            case 15:
                zoc zocVar = (zoc) this.b;
                String str3 = wkc.a;
                b94 b94Var2 = ((w84) ((ooc) ((vec) this.c).c)).a;
                b94Var2.k0 = zocVar;
                b94Var2.m.e(25, new lc3(zocVar));
                return;
            case 16:
                String str4 = wkc.a;
                nc3 nc3Var = ((w84) ((ooc) ((vec) this.c).c)).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1030, new nw2(U, (Exception) this.b, (byte) 18));
                return;
            case 17:
                String str5 = wkc.a;
                nc3 nc3Var2 = ((w84) ((ooc) ((vec) this.c).c)).a.s;
                ok U2 = nc3Var2.U();
                nc3Var2.V(U2, 1019, new nw2(U2, (String) this.b, (byte) 25));
                return;
            case 18:
                roc rocVar = (roc) this.c;
                hf4.H(rocVar.s);
                bm.f3(new rjc(rocVar, hf4.K((TLRPC.Document) this.b), (byte) 19));
                return;
            case 19:
                roc rocVar2 = (roc) this.c;
                rocVar2.e = (File) this.b;
                rocVar2.a();
                return;
            case 20:
                voc vocVar = (voc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (vocVar.x != null) {
                        Bitmap bitmap2 = vocVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        vocVar.w = vocVar.x;
                    }
                    vocVar.x = bitmap;
                    Bitmap bitmap3 = vocVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    vocVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(vocVar.M);
                    vocVar.K.setShader(vocVar.H);
                    vocVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = vocVar.getLayoutParams();
                    if (vocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        vocVar.setVisibility(0);
                        vocVar.requestLayout();
                    }
                }
                vocVar.f = null;
                return;
            case 21:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 22:
                isc iscVar = (isc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                iscVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                ftc ftcVar = iscVar.w;
                if (ftcVar != null) {
                    ftcVar.d();
                    iscVar.w = null;
                }
                evc evcVar = iscVar.s;
                dvc dvcVar = evcVar.d;
                dvcVar.a = null;
                int[] iArr = dvcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    dvcVar.b = null;
                }
                evcVar.e = null;
                iscVar.J.release();
                if (iscVar.r != null) {
                    iscVar.c("eglBase detach and release.");
                    iscVar.r.detachCurrent();
                    iscVar.r.release();
                    iscVar.r = null;
                }
                iscVar.e.clear();
                countDownLatch.countDown();
                return;
            case 23:
                ((isc) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 24:
                isc iscVar2 = (isc) this.c;
                c35 c35Var = (c35) this.b;
                evc evcVar2 = iscVar2.s;
                ftc ftcVar2 = iscVar2.w;
                if (js8.A(ftcVar2) && ftcVar2.g != null && (fArr = ftcVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = ftcVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = ftcVar2.l;
                    int i6 = (int) (ftcVar2.i[0] / f3);
                    int i7 = (int) (ftcVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, ftcVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, ftcVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                    GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    yf5 yf5Var = (yf5) c35Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        bm.f3(new di4(yf5Var, createBitmap, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                etc etcVar = (etc) this.c;
                etcVar.V.a(new nsc(etcVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 26:
                etc etcVar2 = (etc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                vtc.T = false;
                vtc.b();
                ViewPropertyAnimator duration = etcVar2.L.animate().setDuration(150L);
                t63 t63Var = t63.f;
                duration.setInterpolator(t63Var).start();
                etcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                etcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                etcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                etcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                etcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(t63Var).start();
                etcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t63Var).start();
                etcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t63Var).start();
                etcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(t63Var).start();
                valueAnimator.addListener(new usc(etcVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(t63Var);
                valueAnimator.start();
                return;
            case 27:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            case 28:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$59((zt1) this.b);
                return;
        }
    }
}
