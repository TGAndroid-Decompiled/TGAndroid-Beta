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
public final class flc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public flc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        vhb vhbVar;
        lp3 lp3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                glc glcVar = (glc) this.c;
                TLObject tLObject = (TLObject) this.b;
                glcVar.getClass();
                if (tLObject != null) {
                    glcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject).period / 60;
                    glcVar.getNotificationCenter().k(327, new Object[0]);
                    glcVar.r0 = false;
                    glcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 1:
                klc klcVar = (klc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList2 = klcVar.e;
                ArrayList arrayList3 = klcVar.d;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                }
                mj7.s1(klcVar.a).d4(arrayList3, false);
                klcVar.c = false;
                klcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 2:
                amc amcVar = (amc) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                ArrayList arrayList4 = amcVar.a2;
                arrayList4.clear();
                amcVar.m2 = -1;
                if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                    mj7 s1 = mj7.s1(amcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i3);
                        i3++;
                        long n = si3.n(peer);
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
                        long n2 = si3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                amcVar.b1(true, true);
                return;
            case 3:
                oe6 oe6Var = (oe6) this.b;
                if (((nka) this.c).a instanceof i2) {
                    oe6Var.cancel(false);
                    return;
                }
                return;
            case 4:
                ((VideoAds) this.c).lambda$showPremium$19((st8) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 6:
                ((VideoAds) this.c).lambda$show$16((zmc) this.b);
                return;
            case 7:
                hk5.U0((Context) this.c, null, (r83) this.b, null);
                return;
            case 8:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.c, (Point) this.b);
                return;
            case 9:
                VideoFileRenderer.a((VideoFileRenderer) this.c, (VideoFrame) this.b);
                return;
            case 10:
                VideoFileRenderer.c((VideoFileRenderer) this.c, (CountDownLatch) this.b);
                return;
            case 11:
                vpc vpcVar = (vpc) this.c;
                d94 d94Var = (d94) this.b;
                Throwable cause = d94Var.getCause();
                if ((cause instanceof ft6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    cg4.g(d94Var, true);
                    cg4.d("av1 codec failed, we think this codec is not supported");
                    mj7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = vpc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = vpcVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            spc spcVar = (spc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = spcVar.d;
                                if (i5 < arrayList8.size()) {
                                    upc upcVar = (upc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(upcVar.m) && !vpc.C0(upcVar.m)) {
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
                    vpcVar.O = arrayList;
                    if (arrayList != null) {
                        vpcVar.j0(arrayList, vpcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = vpcVar.n;
                if (textureView != null && ((!vpcVar.F && (cause instanceof it6)) || (cause instanceof bqb))) {
                    vpcVar.F = true;
                    if (vpcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(vpcVar.n);
                            viewGroup.removeView(vpcVar.n);
                            viewGroup.addView(vpcVar.n, indexOfChild);
                        }
                        ur3 ur3Var = vpcVar.b;
                        if (ur3Var != null) {
                            ur3Var.postRunnable(new toc(vpcVar, (byte) 4));
                            return;
                        }
                        r94 r94Var = vpcVar.d;
                        TextureView textureView2 = vpcVar.n;
                        r94Var.y1();
                        if (textureView2 != null && textureView2 == r94Var.X) {
                            r94Var.y1();
                            r94Var.i1();
                            r94Var.q1(null);
                            r94Var.f1(0, 0);
                        }
                        vpcVar.d.s1(vpcVar.n);
                        ArrayList arrayList9 = vpcVar.O;
                        if (arrayList9 != null) {
                            vpcVar.j0(arrayList9, vpcVar.P);
                        } else {
                            boolean z = vpcVar.W;
                            Uri uri = vpcVar.S;
                            String str = vpcVar.U;
                            if (z) {
                                vpcVar.k0(uri, str, vpcVar.T, vpcVar.V);
                            } else {
                                vpcVar.i0(uri, str);
                            }
                        }
                        vpcVar.g0();
                        return;
                    }
                    return;
                }
                vpcVar.K.onError(vpcVar, d94Var);
                return;
            case 12:
                ((vpc) ((hv9) this.c).f).L.v(true, (float[]) this.b);
                return;
            case 13:
                xpc xpcVar = (xpc) this.c;
                if (xpcVar.b == ((vhb[]) this.b)[0]) {
                    if (mj7.e1().getBoolean("asr_video_captions", false) && (lp3Var = (vhbVar = xpcVar.b).f) != null && (DictationAsr.I((jp3) lp3Var.b) || DictationAsr.D((jp3) vhbVar.f.b))) {
                        xpcVar.c();
                    }
                    xpcVar.a.a();
                    return;
                }
                return;
            case 14:
                xpc xpcVar2 = (xpc) this.c;
                if (xpcVar2.b == ((vhb) this.b) && xpcVar2.d) {
                    xpcVar2.e();
                    return;
                }
                return;
            case 15:
                String str2 = pmc.a;
                ((m94) ((hqc) ((sgc) this.c).c)).a.G.J((bn2) this.b);
                return;
            case 16:
                sqc sqcVar = (sqc) this.b;
                String str3 = pmc.a;
                r94 r94Var2 = ((m94) ((hqc) ((sgc) this.c).c)).a;
                r94Var2.k0 = sqcVar;
                r94Var2.m.e(25, new xc3(sqcVar));
                return;
            case 17:
                String str4 = pmc.a;
                zc3 zc3Var = ((m94) ((hqc) ((sgc) this.c).c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1030, new yw2(U, (Exception) this.b, (byte) 18));
                return;
            case 18:
                String str5 = pmc.a;
                zc3 zc3Var2 = ((m94) ((hqc) ((sgc) this.c).c)).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1019, new yw2(U2, (String) this.b, (byte) 25));
                return;
            case 19:
                kqc kqcVar = (kqc) this.c;
                xf4.H(kqcVar.s);
                bm.f3(new flc(kqcVar, xf4.K((TLRPC.Document) this.b), (byte) 20));
                return;
            case 20:
                kqc kqcVar2 = (kqc) this.c;
                kqcVar2.e = (File) this.b;
                kqcVar2.a();
                return;
            case 21:
                oqc oqcVar = (oqc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (oqcVar.x != null) {
                        Bitmap bitmap2 = oqcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        oqcVar.w = oqcVar.x;
                    }
                    oqcVar.x = bitmap;
                    Bitmap bitmap3 = oqcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    oqcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(oqcVar.M);
                    oqcVar.K.setShader(oqcVar.H);
                    oqcVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = oqcVar.getLayoutParams();
                    if (oqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        oqcVar.setVisibility(0);
                        oqcVar.requestLayout();
                    }
                }
                oqcVar.f = null;
                return;
            case 22:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 23:
                cuc cucVar = (cuc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                cucVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                zuc zucVar = cucVar.w;
                if (zucVar != null) {
                    zucVar.d();
                    cucVar.w = null;
                }
                zwc zwcVar = cucVar.s;
                ywc ywcVar = zwcVar.d;
                ywcVar.a = null;
                int[] iArr = ywcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    ywcVar.b = null;
                }
                zwcVar.e = null;
                cucVar.J.release();
                if (cucVar.r != null) {
                    cucVar.c("eglBase detach and release.");
                    cucVar.r.detachCurrent();
                    cucVar.r.release();
                    cucVar.r = null;
                }
                cucVar.e.clear();
                countDownLatch.countDown();
                return;
            case 24:
                ((cuc) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 25:
                cuc cucVar2 = (cuc) this.c;
                a65 a65Var = (a65) this.b;
                zwc zwcVar2 = cucVar2.s;
                zuc zucVar2 = cucVar2.w;
                if (dt8.B(zucVar2) && zucVar2.g != null && (fArr = zucVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = zucVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = zucVar2.l;
                    int i6 = (int) (zucVar2.i[0] / f3);
                    int i7 = (int) (zucVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, zucVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, zucVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                    GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    wg5 wg5Var = (wg5) a65Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        bm.f3(new si4(wg5Var, createBitmap, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                yuc yucVar = (yuc) this.c;
                yucVar.V.a(new huc(yucVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 27:
                yuc yucVar2 = (yuc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                pvc.T = false;
                pvc.b();
                ViewPropertyAnimator duration = yucVar2.L.animate().setDuration(150L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                yucVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                yucVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                yucVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                yucVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                yucVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                yucVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                yucVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                yucVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                valueAnimator.addListener(new ouc(yucVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(f73Var);
                valueAnimator.start();
                return;
            case 28:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
        }
    }
}
