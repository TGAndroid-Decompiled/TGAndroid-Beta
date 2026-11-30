package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.opengl.GLES20;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class n9c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public n9c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        gab gabVar;
        zm3 zm3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.b).o0((TLRPC.TL_error) this.c);
                return;
            case 1:
                ((TwoStepVerificationActivity) this.b).h0((TL_account.updatePasswordSettings) this.c);
                return;
            case 2:
                ((gac) this.b).r0((String) this.c);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                xk2[] xk2VarArr = ((gac) this.b).x.f;
                int length = xk2VarArr.length;
                while (i2 < length) {
                    xk2VarArr[i2].D(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 4:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    return;
                }
                return;
            case 5:
                ((tac) this.b).E.onClick((knb) this.c);
                return;
            case 6:
                pdc pdcVar = (pdc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                pdcVar.getClass();
                if (tLObject2 != null) {
                    pdcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    pdcVar.getNotificationCenter().k(325, new Object[0]);
                    pdcVar.r0 = false;
                    pdcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 7:
                tdc tdcVar = (tdc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = tdcVar.e;
                ArrayList arrayList3 = tdcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                ce7.s1(tdcVar.a).c4(arrayList3, false);
                tdcVar.c = false;
                tdcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 8:
                jec jecVar = (jec) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = jecVar.e2;
                arrayList4.clear();
                jecVar.q2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    ce7 s1 = ce7.s1(jecVar.a);
                    s1.j4(tL_contacts_found.users, false);
                    s1.c4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = fg3.n(peer);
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
                        long n2 = fg3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                jecVar.h1(true, true);
                return;
            case 9:
                a96 a96Var = (a96) this.c;
                if (((tda) this.b).a instanceof i2) {
                    a96Var.cancel(false);
                    return;
                }
                return;
            case 10:
                ((VideoAds) this.b).lambda$showPremium$19((an8) this.c);
                return;
            case 11:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 12:
                ((VideoAds) this.b).lambda$show$16((gfc) this.c);
                return;
            case 13:
                ve5.a1((Context) this.b, null, (f63) this.c, null);
                return;
            case 14:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 15:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 16:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 17:
                bic bicVar = (bic) this.b;
                n64 n64Var = (n64) this.c;
                Throwable cause = n64Var.getCause();
                if ((cause instanceof rn6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    yc4.g(n64Var, true);
                    yc4.d("av1 codec failed, we think this codec is not supported");
                    ce7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = bic.m0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = bicVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            yhc yhcVar = (yhc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = yhcVar.d;
                                if (i6 < arrayList8.size()) {
                                    aic aicVar = (aic) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(aicVar.m) && !bic.C0(aicVar.m)) {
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
                    bicVar.O = arrayList;
                    if (arrayList != null) {
                        bicVar.j0(arrayList, bicVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = bicVar.n;
                if (textureView != null && ((!bicVar.F && (cause instanceof tn6)) || (cause instanceof mib))) {
                    bicVar.F = true;
                    if (bicVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(bicVar.n);
                            viewGroup.removeView(bicVar.n);
                            viewGroup.addView(bicVar.n, indexOfChild);
                        }
                        ep3 ep3Var = bicVar.b;
                        if (ep3Var != null) {
                            ep3Var.postRunnable(new l1c(bicVar, (byte) 17));
                            return;
                        }
                        b74 b74Var = bicVar.d;
                        TextureView textureView2 = bicVar.n;
                        b74Var.y1();
                        if (textureView2 != null && textureView2 == b74Var.X) {
                            b74Var.y1();
                            b74Var.i1();
                            b74Var.q1(null);
                            b74Var.f1(0, 0);
                        }
                        bicVar.d.s1(bicVar.n);
                        ArrayList arrayList9 = bicVar.O;
                        if (arrayList9 != null) {
                            bicVar.j0(arrayList9, bicVar.P);
                        } else {
                            boolean z = bicVar.V;
                            Uri uri = bicVar.R;
                            String str = bicVar.T;
                            if (z) {
                                bicVar.k0(uri, str, bicVar.S, bicVar.U);
                            } else {
                                bicVar.i0(uri, str);
                            }
                        }
                        bicVar.g0();
                        return;
                    }
                    return;
                }
                bicVar.K.onError(bicVar, n64Var);
                return;
            case 18:
                ((bic) ((to9) this.b).f).L.t(true, (float[]) this.c);
                return;
            case 19:
                cic cicVar = (cic) this.b;
                if (cicVar.b == ((gab[]) this.c)[0]) {
                    if (ce7.e1().getBoolean("asr_video_captions", false) && (zm3Var = (gabVar = cicVar.b).f) != null && (DictationAsr.B((xm3) zm3Var.b) || DictationAsr.z((xm3) gabVar.f.b))) {
                        cicVar.b();
                    }
                    cicVar.a.a();
                    return;
                }
                return;
            case 20:
                cic cicVar2 = (cic) this.b;
                if (cicVar2.b == ((gab) this.c) && cicVar2.d) {
                    cicVar2.d();
                    return;
                }
                return;
            case 21:
                String str2 = xec.a;
                ((w64) ((mic) ((z9b) this.b).c)).a.G.H((yk2) this.c);
                return;
            case 22:
                xic xicVar = (xic) this.c;
                String str3 = xec.a;
                b74 b74Var2 = ((w64) ((mic) ((z9b) this.b).c)).a;
                b74Var2.k0 = xicVar;
                b74Var2.m.e(25, new la3(xicVar));
                return;
            case 23:
                String str4 = xec.a;
                na3 na3Var = ((w64) ((mic) ((z9b) this.b).c)).a.s;
                tj U = na3Var.U();
                na3Var.V(U, 1030, new dz2(U, (Exception) this.c, (byte) 16));
                return;
            case 24:
                String str5 = xec.a;
                na3 na3Var2 = ((w64) ((mic) ((z9b) this.b).c)).a.s;
                tj U2 = na3Var2.U();
                na3Var2.V(U2, 1019, new dz2(U2, (String) this.c, (byte) 23));
                return;
            case 25:
                pic picVar = (pic) this.b;
                tc4.H(picVar.s);
                gl.d3(new n9c(picVar, tc4.J((TLRPC.Document) this.c), (byte) 26));
                return;
            case 26:
                pic picVar2 = (pic) this.b;
                picVar2.e = (File) this.c;
                picVar2.a();
                return;
            case 27:
                tic ticVar = (tic) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (ticVar.x != null) {
                        Bitmap bitmap2 = ticVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ticVar.w = ticVar.x;
                    }
                    ticVar.x = bitmap;
                    Bitmap bitmap3 = ticVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    ticVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(ticVar.M);
                    ticVar.K.setShader(ticVar.H);
                    ticVar.invalidate();
                    int M = gl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = ticVar.getLayoutParams();
                    if (ticVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        ticVar.setVisibility(0);
                        ticVar.requestLayout();
                    }
                }
                ticVar.f = null;
                return;
            case 28:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            default:
                jmc jmcVar = (jmc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                jmcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                fnc fncVar = jmcVar.w;
                if (fncVar != null) {
                    fncVar.d();
                    jmcVar.w = null;
                }
                gpc gpcVar = jmcVar.s;
                fpc fpcVar = gpcVar.d;
                fpcVar.a = null;
                int[] iArr = fpcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    fpcVar.b = null;
                }
                gpcVar.e = null;
                jmcVar.J.release();
                if (jmcVar.r != null) {
                    jmcVar.c("eglBase detach and release.");
                    jmcVar.r.detachCurrent();
                    jmcVar.r.release();
                    jmcVar.r = null;
                }
                jmcVar.e.clear();
                countDownLatch.countDown();
                return;
        }
    }
}
