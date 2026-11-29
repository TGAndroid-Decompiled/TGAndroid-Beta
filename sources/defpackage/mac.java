package defpackage;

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
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.p;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class mac implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mac(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject c2;
        TLObject c22;
        oab oabVar;
        wn3 wn3Var;
        int i;
        float[] fArr;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((rac) this.b).t0((String) this.c);
                return;
            case 1:
                Runnable runnable = (Runnable) this.c;
                vl2[] vl2VarArr = ((rac) this.b).x.f;
                int length = vl2VarArr.length;
                while (i2 < length) {
                    vl2VarArr[i2].D(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 2:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    return;
                }
                return;
            case 3:
                ((ebc) this.b).E.onClick((wnb) this.c);
                return;
            case 4:
                aec aecVar = (aec) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                aecVar.getClass();
                if (tLObject2 != null) {
                    aecVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    aecVar.getNotificationCenter().k(325, new Object[0]);
                    aecVar.r0 = false;
                    aecVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 5:
                eec eecVar = (eec) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = eecVar.e;
                ArrayList arrayList3 = eecVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                ye7.t1(eecVar.a).d4(arrayList3, false);
                eecVar.c = false;
                eecVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 6:
                uec uecVar = (uec) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = uecVar.e2;
                arrayList4.clear();
                uecVar.q2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    ye7 t1 = ye7.t1(uecVar.a);
                    t1.k4(tL_contacts_found.users, false);
                    t1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = fh3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (c22 = t1.c2(n)) != null) {
                            arrayList4.add(c22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size3 = arrayList6.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = fh3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (c2 = t1.c2(n2)) != null) {
                            arrayList4.add(c2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                uecVar.h1(true, true);
                return;
            case 7:
                v96 v96Var = (v96) this.c;
                if (((zda) this.b).a instanceof i2) {
                    v96Var.cancel(false);
                    return;
                }
                return;
            case 8:
                ((VideoAds) this.b).lambda$showPremium$19((jn8) this.c);
                return;
            case 9:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 10:
                ((VideoAds) this.b).lambda$show$16((rfc) this.c);
                return;
            case 11:
                kh9.Z0((Context) this.b, null, false, (e73) this.c, null);
                return;
            case 12:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 13:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 14:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 15:
                mic micVar = (mic) this.b;
                i74 i74Var = (i74) this.c;
                Throwable cause = i74Var.getCause();
                if ((cause instanceof ko6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    fd4.g(i74Var, true);
                    fd4.d("av1 codec failed, we think this codec is not supported");
                    ye7.f1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = mic.m0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = micVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            jic jicVar = (jic) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = jicVar.d;
                                if (i6 < arrayList8.size()) {
                                    lic licVar = (lic) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(licVar.m) && !mic.C0(licVar.m)) {
                                        arrayList8.remove(i6);
                                        i6--;
                                    }
                                    i6++;
                                } else {
                                    if (arrayList8.isEmpty()) {
                                        arrayList7.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                            }
                        }
                        arrayList = arrayList7;
                    }
                    micVar.O = arrayList;
                    if (arrayList != null) {
                        micVar.j0(arrayList, micVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = micVar.n;
                if (textureView != null && ((!micVar.F && (cause instanceof no6)) || (cause instanceof wib))) {
                    micVar.F = true;
                    if (micVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(micVar.n);
                            viewGroup.removeView(micVar.n);
                            viewGroup.addView(micVar.n, indexOfChild);
                        }
                        bq3 bq3Var = micVar.b;
                        if (bq3Var != null) {
                            bq3Var.postRunnable(new l0c(micVar, (byte) 19));
                            return;
                        }
                        v74 v74Var = micVar.d;
                        TextureView textureView2 = micVar.n;
                        v74Var.y1();
                        if (textureView2 != null && textureView2 == v74Var.X) {
                            v74Var.y1();
                            v74Var.i1();
                            v74Var.q1(null);
                            v74Var.f1(0, 0);
                        }
                        micVar.d.s1(micVar.n);
                        ArrayList arrayList9 = micVar.O;
                        if (arrayList9 != null) {
                            micVar.j0(arrayList9, micVar.P);
                        } else {
                            boolean z = micVar.V;
                            Uri uri = micVar.R;
                            String str = micVar.T;
                            if (z) {
                                micVar.k0(uri, str, micVar.S, micVar.U);
                            } else {
                                micVar.i0(uri, str);
                            }
                        }
                        micVar.g0();
                        return;
                    }
                    return;
                }
                micVar.K.onError(micVar, i74Var);
                return;
            case 16:
                ((mic) ((dp9) this.b).f).L.s(true, (float[]) this.c);
                return;
            case 17:
                nic nicVar = (nic) this.b;
                if (nicVar.b == ((oab[]) this.c)[0]) {
                    if (ye7.f1().getBoolean("asr_video_captions", false) && (wn3Var = (oabVar = nicVar.b).f) != null && (DictationAsr.B((un3) wn3Var.b) || DictationAsr.z((un3) oabVar.f.b))) {
                        nicVar.b();
                    }
                    nicVar.a.a();
                    return;
                }
                return;
            case 18:
                nic nicVar2 = (nic) this.b;
                if (nicVar2.b == ((oab) this.c) && nicVar2.d) {
                    nicVar2.d();
                    return;
                }
                return;
            case 19:
                String str2 = ifc.a;
                ((q74) ((xic) ((ufb) this.b).c)).a.G.w((wl2) this.c);
                return;
            case 20:
                ijc ijcVar = (ijc) this.c;
                String str3 = ifc.a;
                v74 v74Var2 = ((q74) ((xic) ((ufb) this.b).c)).a;
                v74Var2.k0 = ijcVar;
                v74Var2.m.e(25, new kb3(ijcVar));
                return;
            case 21:
                String str4 = ifc.a;
                mb3 mb3Var = ((q74) ((xic) ((ufb) this.b).c)).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1030, new mv2(U, (Exception) this.c, (byte) 18));
                return;
            case 22:
                String str5 = ifc.a;
                mb3 mb3Var2 = ((q74) ((xic) ((ufb) this.b).c)).a.s;
                uk U2 = mb3Var2.U();
                mb3Var2.V(U2, 1019, new mv2(U2, (String) this.c, (byte) 25));
                return;
            case 23:
                ajc ajcVar = (ajc) this.b;
                ad4.G(ajcVar.s);
                hm.c3(new mac(ajcVar, ad4.I((TLRPC.Document) this.c), (byte) 24));
                return;
            case 24:
                ajc ajcVar2 = (ajc) this.b;
                ajcVar2.e = (File) this.c;
                ajcVar2.a();
                return;
            case 25:
                ejc ejcVar = (ejc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (ejcVar.x != null) {
                        Bitmap bitmap2 = ejcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ejcVar.w = ejcVar.x;
                    }
                    ejcVar.x = bitmap;
                    Bitmap bitmap3 = ejcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    ejcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(ejcVar.M);
                    ejcVar.K.setShader(ejcVar.H);
                    ejcVar.invalidate();
                    int L = hm.L(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (L / width);
                    } else {
                        L = (int) (L * width);
                        i = L;
                    }
                    ViewGroup.LayoutParams layoutParams = ejcVar.getLayoutParams();
                    if (ejcVar.getVisibility() != 0 || layoutParams.width != L || layoutParams.height != i) {
                        layoutParams.width = L;
                        layoutParams.height = i;
                        ejcVar.setVisibility(0);
                        ejcVar.requestLayout();
                    }
                }
                ejcVar.f = null;
                return;
            case 26:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 27:
                tmc tmcVar = (tmc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                tmcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                qnc qncVar = tmcVar.w;
                if (qncVar != null) {
                    qncVar.d();
                    tmcVar.w = null;
                }
                qpc qpcVar = tmcVar.s;
                ppc ppcVar = qpcVar.d;
                ppcVar.a = null;
                int[] iArr = ppcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    ppcVar.b = null;
                }
                qpcVar.e = null;
                tmcVar.J.release();
                if (tmcVar.r != null) {
                    tmcVar.c("eglBase detach and release.");
                    tmcVar.r.detachCurrent();
                    tmcVar.r.release();
                    tmcVar.r = null;
                }
                tmcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 28:
                ((tmc) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            default:
                tmc tmcVar2 = (tmc) this.b;
                ux4 ux4Var = (ux4) this.c;
                qpc qpcVar2 = tmcVar2.s;
                qnc qncVar2 = tmcVar2.w;
                if (um8.A(qncVar2) && qncVar2.g != null && (fArr = qncVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = qncVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = qncVar2.l;
                    int i7 = (int) (qncVar2.i[0] / f3);
                    int i8 = (int) (qncVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, qncVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, qncVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i7 * i8) << 2);
                    GLES20.glReadPixels(0, 0, i7, i8, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    ec5 ec5Var = (ec5) ux4Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        hm.c3(new vf4(ec5Var, createBitmap, (byte) 24));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
