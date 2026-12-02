package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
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
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
public final class cac implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public cac(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        ldb ldbVar;
        no3 no3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((zac) this.c).J(((at1) this.b).b, false, false);
                return;
            case 1:
                ((TwoStepVerificationActivity) this.b).r0((byte[]) this.c);
                return;
            case 2:
                ((TwoStepVerificationActivity) this.b).q0((TLRPC.TL_error) this.c);
                return;
            case 3:
                ((TwoStepVerificationActivity) this.b).j0((TL_account.updatePasswordSettings) this.c);
                return;
            case 4:
                ((pdc) this.b).t0((String) this.c);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                em2[] em2VarArr = ((pdc) this.b).x.f;
                int length = em2VarArr.length;
                while (i2 < length) {
                    em2VarArr[i2].E(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 6:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    return;
                }
                return;
            case 7:
                ((cec) this.b).E.onClick((tqb) this.c);
                return;
            case 8:
                ygc ygcVar = (ygc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ygcVar.getClass();
                if (tLObject2 != null) {
                    ygcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    ygcVar.getNotificationCenter().k(325, new Object[0]);
                    ygcVar.r0 = false;
                    ygcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 9:
                chc chcVar = (chc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = chcVar.e;
                ArrayList arrayList3 = chcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                zg7.s1(chcVar.a).b4(arrayList3, false);
                chcVar.c = false;
                chcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 10:
                thc thcVar = (thc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = thcVar.a2;
                arrayList4.clear();
                thcVar.m2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    zg7 s1 = zg7.s1(thcVar.a);
                    s1.i4(tL_contacts_found.users, false);
                    s1.b4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = uh3.n(peer);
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
                        long n2 = uh3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                thcVar.b1(true, true);
                return;
            case 11:
                vb6 vb6Var = (vb6) this.c;
                if (((tga) this.b).a instanceof i2) {
                    vb6Var.cancel(false);
                    return;
                }
                return;
            case 12:
                ((VideoAds) this.b).lambda$showPremium$19((dq8) this.c);
                return;
            case 13:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$16((qic) this.c);
                return;
            case 15:
                rh5.U0((Context) this.b, null, (v73) this.c, null);
                return;
            case 16:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 17:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 18:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 19:
                mlc mlcVar = (mlc) this.b;
                f84 f84Var = (f84) this.c;
                Throwable cause = f84Var.getCause();
                if ((cause instanceof lq6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    ve4.g(f84Var, true);
                    ve4.d("av1 codec failed, we think this codec is not supported");
                    zg7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = mlc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = mlcVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            jlc jlcVar = (jlc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = jlcVar.d;
                                if (i6 < arrayList8.size()) {
                                    llc llcVar = (llc) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(llcVar.m) && !mlc.C0(llcVar.m)) {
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
                    mlcVar.O = arrayList;
                    if (arrayList != null) {
                        mlcVar.j0(arrayList, mlcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = mlcVar.n;
                if (textureView != null && ((!mlcVar.F && (cause instanceof nq6)) || (cause instanceof slb))) {
                    mlcVar.F = true;
                    if (mlcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(mlcVar.n);
                            viewGroup.removeView(mlcVar.n);
                            viewGroup.addView(mlcVar.n, indexOfChild);
                        }
                        vq3 vq3Var = mlcVar.b;
                        if (vq3Var != null) {
                            vq3Var.postRunnable(new dyb(mlcVar, (byte) 21));
                            return;
                        }
                        t84 t84Var = mlcVar.d;
                        TextureView textureView2 = mlcVar.n;
                        t84Var.y1();
                        if (textureView2 != null && textureView2 == t84Var.X) {
                            t84Var.y1();
                            t84Var.i1();
                            t84Var.q1(null);
                            t84Var.f1(0, 0);
                        }
                        mlcVar.d.s1(mlcVar.n);
                        ArrayList arrayList9 = mlcVar.O;
                        if (arrayList9 != null) {
                            mlcVar.j0(arrayList9, mlcVar.P);
                        } else {
                            boolean z = mlcVar.W;
                            Uri uri = mlcVar.S;
                            String str = mlcVar.U;
                            if (z) {
                                mlcVar.k0(uri, str, mlcVar.T, mlcVar.V);
                            } else {
                                mlcVar.i0(uri, str);
                            }
                        }
                        mlcVar.g0();
                        return;
                    }
                    return;
                }
                mlcVar.K.onError(mlcVar, f84Var);
                return;
            case 20:
                ((mlc) ((vr9) this.b).f).L.t(true, (float[]) this.c);
                return;
            case 21:
                nlc nlcVar = (nlc) this.b;
                if (nlcVar.b == ((ldb[]) this.c)[0]) {
                    if (zg7.e1().getBoolean("asr_video_captions", false) && (no3Var = (ldbVar = nlcVar.b).f) != null && (DictationAsr.D((lo3) no3Var.b) || DictationAsr.z((lo3) ldbVar.f.b))) {
                        nlcVar.b();
                    }
                    nlcVar.a.a();
                    return;
                }
                return;
            case 22:
                nlc nlcVar2 = (nlc) this.b;
                if (nlcVar2.b == ((ldb) this.c) && nlcVar2.d) {
                    nlcVar2.d();
                    return;
                }
                return;
            case 23:
                String str2 = hic.a;
                ((o84) ((xlc) ((qib) this.b).c)).a.G.K((gm2) this.c);
                return;
            case 24:
                imc imcVar = (imc) this.c;
                String str3 = hic.a;
                t84 t84Var2 = ((o84) ((xlc) ((qib) this.b).c)).a;
                t84Var2.k0 = imcVar;
                t84Var2.m.e(25, new bc3(imcVar));
                return;
            case 25:
                String str4 = hic.a;
                dc3 dc3Var = ((o84) ((xlc) ((qib) this.b).c)).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1030, new dw2(U, (Exception) this.c, (byte) 18));
                return;
            case 26:
                String str5 = hic.a;
                dc3 dc3Var2 = ((o84) ((xlc) ((qib) this.b).c)).a.s;
                bk U2 = dc3Var2.U();
                dc3Var2.V(U2, 1019, new dw2(U2, (String) this.c, (byte) 25));
                return;
            case 27:
                amc amcVar = (amc) this.b;
                qe4.H(amcVar.s);
                ol.d3(new cac(amcVar, qe4.J((TLRPC.Document) this.c), (byte) 28));
                return;
            case 28:
                amc amcVar2 = (amc) this.b;
                amcVar2.e = (File) this.c;
                amcVar2.a();
                return;
            default:
                emc emcVar = (emc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (emcVar.x != null) {
                        Bitmap bitmap2 = emcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        emcVar.w = emcVar.x;
                    }
                    emcVar.x = bitmap;
                    Bitmap bitmap3 = emcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    emcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(emcVar.M);
                    emcVar.K.setShader(emcVar.H);
                    emcVar.invalidate();
                    int M = ol.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = emcVar.getLayoutParams();
                    if (emcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        emcVar.setVisibility(0);
                        emcVar.requestLayout();
                    }
                }
                emcVar.f = null;
                return;
        }
    }
}
