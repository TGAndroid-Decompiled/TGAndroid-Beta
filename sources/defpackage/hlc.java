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
public final class hlc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public hlc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        shb shbVar;
        lp3 lp3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ilc ilcVar = (ilc) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList2 = ilcVar.e;
                ArrayList arrayList3 = ilcVar.d;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject).chats);
                }
                lj7.s1(ilcVar.a).d4(arrayList3, false);
                ilcVar.c = false;
                ilcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 1:
                ylc ylcVar = (ylc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList4 = ylcVar.a2;
                arrayList4.clear();
                ylcVar.m2 = -1;
                if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                    lj7 s1 = lj7.s1(ylcVar.a);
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
                ylcVar.b1(true, true);
                return;
            case 2:
                ne6 ne6Var = (ne6) this.b;
                if (((mka) this.c).a instanceof i2) {
                    ne6Var.cancel(false);
                    return;
                }
                return;
            case 3:
                ((VideoAds) this.c).lambda$showPremium$19((rt8) this.b);
                return;
            case 4:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$show$16((xmc) this.b);
                return;
            case 6:
                gk5.U0((Context) this.c, null, (r83) this.b, null);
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
                tpc tpcVar = (tpc) this.c;
                c94 c94Var = (c94) this.b;
                Throwable cause = c94Var.getCause();
                if ((cause instanceof et6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    bg4.g(c94Var, true);
                    bg4.d("av1 codec failed, we think this codec is not supported");
                    lj7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = tpc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = tpcVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            qpc qpcVar = (qpc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = qpcVar.d;
                                if (i5 < arrayList8.size()) {
                                    spc spcVar = (spc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(spcVar.m) && !tpc.C0(spcVar.m)) {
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
                    tpcVar.O = arrayList;
                    if (arrayList != null) {
                        tpcVar.j0(arrayList, tpcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = tpcVar.n;
                if (textureView != null && ((!tpcVar.F && (cause instanceof ht6)) || (cause instanceof xpb))) {
                    tpcVar.F = true;
                    if (tpcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(tpcVar.n);
                            viewGroup.removeView(tpcVar.n);
                            viewGroup.addView(tpcVar.n, indexOfChild);
                        }
                        tr3 tr3Var = tpcVar.b;
                        if (tr3Var != null) {
                            tr3Var.postRunnable(new roc(tpcVar, (byte) 4));
                            return;
                        }
                        q94 q94Var = tpcVar.d;
                        TextureView textureView2 = tpcVar.n;
                        q94Var.y1();
                        if (textureView2 != null && textureView2 == q94Var.X) {
                            q94Var.y1();
                            q94Var.i1();
                            q94Var.q1(null);
                            q94Var.f1(0, 0);
                        }
                        tpcVar.d.s1(tpcVar.n);
                        ArrayList arrayList9 = tpcVar.O;
                        if (arrayList9 != null) {
                            tpcVar.j0(arrayList9, tpcVar.P);
                        } else {
                            boolean z = tpcVar.W;
                            Uri uri = tpcVar.S;
                            String str = tpcVar.U;
                            if (z) {
                                tpcVar.k0(uri, str, tpcVar.T, tpcVar.V);
                            } else {
                                tpcVar.i0(uri, str);
                            }
                        }
                        tpcVar.g0();
                        return;
                    }
                    return;
                }
                tpcVar.K.onError(tpcVar, c94Var);
                return;
            case 11:
                ((tpc) ((gv9) this.c).f).L.v(true, (float[]) this.b);
                return;
            case 12:
                vpc vpcVar = (vpc) this.c;
                if (vpcVar.b == ((shb[]) this.b)[0]) {
                    if (lj7.e1().getBoolean("asr_video_captions", false) && (lp3Var = (shbVar = vpcVar.b).f) != null && (DictationAsr.H((jp3) lp3Var.b) || DictationAsr.C((jp3) shbVar.f.b))) {
                        vpcVar.c();
                    }
                    vpcVar.a.a();
                    return;
                }
                return;
            case 13:
                vpc vpcVar2 = (vpc) this.c;
                if (vpcVar2.b == ((shb) this.b) && vpcVar2.d) {
                    vpcVar2.e();
                    return;
                }
                return;
            case 14:
                String str2 = nmc.a;
                ((l94) ((fqc) ((qgc) this.c).c)).a.G.J((bn2) this.b);
                return;
            case 15:
                qqc qqcVar = (qqc) this.b;
                String str3 = nmc.a;
                q94 q94Var2 = ((l94) ((fqc) ((qgc) this.c).c)).a;
                q94Var2.k0 = qqcVar;
                q94Var2.m.e(25, new xc3(qqcVar));
                return;
            case 16:
                String str4 = nmc.a;
                zc3 zc3Var = ((l94) ((fqc) ((qgc) this.c).c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1030, new yw2(U, (Exception) this.b, (byte) 18));
                return;
            case 17:
                String str5 = nmc.a;
                zc3 zc3Var2 = ((l94) ((fqc) ((qgc) this.c).c)).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1019, new yw2(U2, (String) this.b, (byte) 25));
                return;
            case 18:
                iqc iqcVar = (iqc) this.c;
                wf4.H(iqcVar.s);
                bm.f3(new hlc(iqcVar, wf4.K((TLRPC.Document) this.b), (byte) 19));
                return;
            case 19:
                iqc iqcVar2 = (iqc) this.c;
                iqcVar2.e = (File) this.b;
                iqcVar2.a();
                return;
            case 20:
                mqc mqcVar = (mqc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (mqcVar.x != null) {
                        Bitmap bitmap2 = mqcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        mqcVar.w = mqcVar.x;
                    }
                    mqcVar.x = bitmap;
                    Bitmap bitmap3 = mqcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    mqcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(mqcVar.M);
                    mqcVar.K.setShader(mqcVar.H);
                    mqcVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = mqcVar.getLayoutParams();
                    if (mqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        mqcVar.setVisibility(0);
                        mqcVar.requestLayout();
                    }
                }
                mqcVar.f = null;
                return;
            case 21:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 22:
                auc aucVar = (auc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                aucVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                xuc xucVar = aucVar.w;
                if (xucVar != null) {
                    xucVar.d();
                    aucVar.w = null;
                }
                wwc wwcVar = aucVar.s;
                vwc vwcVar = wwcVar.d;
                vwcVar.a = null;
                int[] iArr = vwcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    vwcVar.b = null;
                }
                wwcVar.e = null;
                aucVar.J.release();
                if (aucVar.r != null) {
                    aucVar.c("eglBase detach and release.");
                    aucVar.r.detachCurrent();
                    aucVar.r.release();
                    aucVar.r = null;
                }
                aucVar.e.clear();
                countDownLatch.countDown();
                return;
            case 23:
                ((auc) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 24:
                auc aucVar2 = (auc) this.c;
                z55 z55Var = (z55) this.b;
                wwc wwcVar2 = aucVar2.s;
                xuc xucVar2 = aucVar2.w;
                if (ct8.B(xucVar2) && xucVar2.g != null && (fArr = xucVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = xucVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = xucVar2.l;
                    int i6 = (int) (xucVar2.i[0] / f3);
                    int i7 = (int) (xucVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, xucVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, xucVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                    GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    vg5 vg5Var = (vg5) z55Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        bm.f3(new ri4(vg5Var, createBitmap, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                wuc wucVar = (wuc) this.c;
                wucVar.V.a(new fuc(wucVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 26:
                wuc wucVar2 = (wuc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                nvc.T = false;
                nvc.b();
                ViewPropertyAnimator duration = wucVar2.L.animate().setDuration(150L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                wucVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                wucVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                wucVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                wucVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                wucVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                wucVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                wucVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                wucVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                valueAnimator.addListener(new muc(wucVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(f73Var);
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
