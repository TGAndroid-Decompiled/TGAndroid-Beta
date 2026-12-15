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
public final class alc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public alc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        lhb lhbVar;
        jp3 jp3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                blc blcVar = (blc) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList2 = blcVar.e;
                ArrayList arrayList3 = blcVar.d;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject).chats);
                }
                ij7.s1(blcVar.a).d4(arrayList3, false);
                blcVar.c = false;
                blcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 1:
                rlc rlcVar = (rlc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList4 = rlcVar.a2;
                arrayList4.clear();
                rlcVar.m2 = -1;
                if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                    ij7 s1 = ij7.s1(rlcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i3);
                        i3++;
                        long n = ri3.n(peer);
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
                        long n2 = ri3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                rlcVar.b1(true, true);
                return;
            case 2:
                le6 le6Var = (le6) this.b;
                if (((jka) this.c).a instanceof i2) {
                    le6Var.cancel(false);
                    return;
                }
                return;
            case 3:
                ((VideoAds) this.c).lambda$showPremium$19((ot8) this.b);
                return;
            case 4:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$show$16((qmc) this.b);
                return;
            case 6:
                ek5.U0((Context) this.c, null, (r83) this.b, null);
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
                mpc mpcVar = (mpc) this.c;
                a94 a94Var = (a94) this.b;
                Throwable cause = a94Var.getCause();
                if ((cause instanceof ct6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    zf4.g(a94Var, true);
                    zf4.d("av1 codec failed, we think this codec is not supported");
                    ij7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = mpc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = mpcVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            jpc jpcVar = (jpc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = jpcVar.d;
                                if (i5 < arrayList8.size()) {
                                    lpc lpcVar = (lpc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(lpcVar.m) && !mpc.C0(lpcVar.m)) {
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
                    mpcVar.O = arrayList;
                    if (arrayList != null) {
                        mpcVar.j0(arrayList, mpcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = mpcVar.n;
                if (textureView != null && ((!mpcVar.F && (cause instanceof ft6)) || (cause instanceof qpb))) {
                    mpcVar.F = true;
                    if (mpcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(mpcVar.n);
                            viewGroup.removeView(mpcVar.n);
                            viewGroup.addView(mpcVar.n, indexOfChild);
                        }
                        rr3 rr3Var = mpcVar.b;
                        if (rr3Var != null) {
                            rr3Var.postRunnable(new koc(mpcVar, (byte) 4));
                            return;
                        }
                        o94 o94Var = mpcVar.d;
                        TextureView textureView2 = mpcVar.n;
                        o94Var.y1();
                        if (textureView2 != null && textureView2 == o94Var.X) {
                            o94Var.y1();
                            o94Var.i1();
                            o94Var.q1(null);
                            o94Var.f1(0, 0);
                        }
                        mpcVar.d.s1(mpcVar.n);
                        ArrayList arrayList9 = mpcVar.O;
                        if (arrayList9 != null) {
                            mpcVar.j0(arrayList9, mpcVar.P);
                        } else {
                            boolean z = mpcVar.W;
                            Uri uri = mpcVar.S;
                            String str = mpcVar.U;
                            if (z) {
                                mpcVar.k0(uri, str, mpcVar.T, mpcVar.V);
                            } else {
                                mpcVar.i0(uri, str);
                            }
                        }
                        mpcVar.g0();
                        return;
                    }
                    return;
                }
                mpcVar.K.onError(mpcVar, a94Var);
                return;
            case 11:
                ((mpc) ((dv9) this.c).f).L.v(true, (float[]) this.b);
                return;
            case 12:
                npc npcVar = (npc) this.c;
                if (npcVar.b == ((lhb[]) this.b)[0]) {
                    if (ij7.e1().getBoolean("asr_video_captions", false) && (jp3Var = (lhbVar = npcVar.b).f) != null && (DictationAsr.G((hp3) jp3Var.b) || DictationAsr.B((hp3) lhbVar.f.b))) {
                        npcVar.b();
                    }
                    npcVar.a.a();
                    return;
                }
                return;
            case 13:
                npc npcVar2 = (npc) this.c;
                if (npcVar2.b == ((lhb) this.b) && npcVar2.d) {
                    npcVar2.d();
                    return;
                }
                return;
            case 14:
                String str2 = gmc.a;
                ((j94) ((xpc) ((jgc) this.c).c)).a.G.J((bn2) this.b);
                return;
            case 15:
                iqc iqcVar = (iqc) this.b;
                String str3 = gmc.a;
                o94 o94Var2 = ((j94) ((xpc) ((jgc) this.c).c)).a;
                o94Var2.k0 = iqcVar;
                o94Var2.m.e(25, new xc3(iqcVar));
                return;
            case 16:
                String str4 = gmc.a;
                zc3 zc3Var = ((j94) ((xpc) ((jgc) this.c).c)).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1030, new yw2(U, (Exception) this.b, (byte) 18));
                return;
            case 17:
                String str5 = gmc.a;
                zc3 zc3Var2 = ((j94) ((xpc) ((jgc) this.c).c)).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1019, new yw2(U2, (String) this.b, (byte) 25));
                return;
            case 18:
                aqc aqcVar = (aqc) this.c;
                uf4.H(aqcVar.s);
                bm.f3(new alc(aqcVar, uf4.K((TLRPC.Document) this.b), (byte) 19));
                return;
            case 19:
                aqc aqcVar2 = (aqc) this.c;
                aqcVar2.e = (File) this.b;
                aqcVar2.a();
                return;
            case 20:
                eqc eqcVar = (eqc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (eqcVar.x != null) {
                        Bitmap bitmap2 = eqcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        eqcVar.w = eqcVar.x;
                    }
                    eqcVar.x = bitmap;
                    Bitmap bitmap3 = eqcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    eqcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(eqcVar.M);
                    eqcVar.K.setShader(eqcVar.H);
                    eqcVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = eqcVar.getLayoutParams();
                    if (eqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        eqcVar.setVisibility(0);
                        eqcVar.requestLayout();
                    }
                }
                eqcVar.f = null;
                return;
            case 21:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 22:
                stc stcVar = (stc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                stcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                puc pucVar = stcVar.w;
                if (pucVar != null) {
                    pucVar.d();
                    stcVar.w = null;
                }
                owc owcVar = stcVar.s;
                nwc nwcVar = owcVar.d;
                nwcVar.a = null;
                int[] iArr = nwcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    nwcVar.b = null;
                }
                owcVar.e = null;
                stcVar.J.release();
                if (stcVar.r != null) {
                    stcVar.c("eglBase detach and release.");
                    stcVar.r.detachCurrent();
                    stcVar.r.release();
                    stcVar.r = null;
                }
                stcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 23:
                ((stc) this.c).c("Quitting render thread.");
                ((Looper) this.b).quit();
                return;
            case 24:
                stc stcVar2 = (stc) this.c;
                x55 x55Var = (x55) this.b;
                owc owcVar2 = stcVar2.s;
                puc pucVar2 = stcVar2.w;
                if (zs8.B(pucVar2) && pucVar2.g != null && (fArr = pucVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = pucVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = pucVar2.l;
                    int i6 = (int) (pucVar2.i[0] / f3);
                    int i7 = (int) (pucVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, pucVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, pucVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                    GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    tg5 tg5Var = (tg5) x55Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        bm.f3(new pi4(tg5Var, createBitmap, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ouc oucVar = (ouc) this.c;
                oucVar.V.a(new xtc(oucVar, (VoIPService) this.b, (byte) 1), true);
                return;
            case 26:
                ouc oucVar2 = (ouc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                fvc.T = false;
                fvc.b();
                ViewPropertyAnimator duration = oucVar2.L.animate().setDuration(150L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                oucVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                oucVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                oucVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                oucVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                oucVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                oucVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                oucVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                oucVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                valueAnimator.addListener(new euc(oucVar2, (byte) 2));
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
