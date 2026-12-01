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
public final class j9c implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public j9c(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        scb scbVar;
        un3 un3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((gac) this.c).J(((ns1) this.b).b, false, false);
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
                ((ucc) this.b).t0((String) this.c);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                rl2[] rl2VarArr = ((ucc) this.b).x.f;
                int length = rl2VarArr.length;
                while (i2 < length) {
                    rl2VarArr[i2].D(0.0f);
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
                ((hdc) this.b).E.onClick((aqb) this.c);
                return;
            case 8:
                dgc dgcVar = (dgc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                dgcVar.getClass();
                if (tLObject2 != null) {
                    dgcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    dgcVar.getNotificationCenter().k(325, new Object[0]);
                    dgcVar.r0 = false;
                    dgcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 9:
                hgc hgcVar = (hgc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = hgcVar.e;
                ArrayList arrayList3 = hgcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                fg7.s1(hgcVar.a).c4(arrayList3, false);
                hgcVar.c = false;
                hgcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 10:
                ygc ygcVar = (ygc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = ygcVar.a2;
                arrayList4.clear();
                ygcVar.m2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    fg7 s1 = fg7.s1(ygcVar.a);
                    s1.j4(tL_contacts_found.users, false);
                    s1.c4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = bh3.n(peer);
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
                        long n2 = bh3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                ygcVar.b1(true, true);
                return;
            case 11:
                bb6 bb6Var = (bb6) this.c;
                if (((ega) this.b).a instanceof i2) {
                    bb6Var.cancel(false);
                    return;
                }
                return;
            case 12:
                ((VideoAds) this.b).lambda$showPremium$19((op8) this.c);
                return;
            case 13:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 14:
                ((VideoAds) this.b).lambda$show$16((vhc) this.c);
                return;
            case 15:
                wg5.U0((Context) this.b, null, (c73) this.c, null);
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
                rkc rkcVar = (rkc) this.b;
                k74 k74Var = (k74) this.c;
                Throwable cause = k74Var.getCause();
                if ((cause instanceof rp6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    zd4.g(k74Var, true);
                    zd4.d("av1 codec failed, we think this codec is not supported");
                    fg7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = rkc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = rkcVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            okc okcVar = (okc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = okcVar.d;
                                if (i6 < arrayList8.size()) {
                                    qkc qkcVar = (qkc) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(qkcVar.m) && !rkc.C0(qkcVar.m)) {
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
                    rkcVar.O = arrayList;
                    if (arrayList != null) {
                        rkcVar.j0(arrayList, rkcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = rkcVar.n;
                if (textureView != null && ((!rkcVar.F && (cause instanceof tp6)) || (cause instanceof zkb))) {
                    rkcVar.F = true;
                    if (rkcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(rkcVar.n);
                            viewGroup.removeView(rkcVar.n);
                            viewGroup.addView(rkcVar.n, indexOfChild);
                        }
                        aq3 aq3Var = rkcVar.b;
                        if (aq3Var != null) {
                            aq3Var.postRunnable(new hxb(rkcVar, (byte) 23));
                            return;
                        }
                        y74 y74Var = rkcVar.d;
                        TextureView textureView2 = rkcVar.n;
                        y74Var.y1();
                        if (textureView2 != null && textureView2 == y74Var.X) {
                            y74Var.y1();
                            y74Var.i1();
                            y74Var.q1(null);
                            y74Var.f1(0, 0);
                        }
                        rkcVar.d.s1(rkcVar.n);
                        ArrayList arrayList9 = rkcVar.O;
                        if (arrayList9 != null) {
                            rkcVar.j0(arrayList9, rkcVar.P);
                        } else {
                            boolean z = rkcVar.W;
                            Uri uri = rkcVar.S;
                            String str = rkcVar.U;
                            if (z) {
                                rkcVar.k0(uri, str, rkcVar.T, rkcVar.V);
                            } else {
                                rkcVar.i0(uri, str);
                            }
                        }
                        rkcVar.g0();
                        return;
                    }
                    return;
                }
                rkcVar.K.onError(rkcVar, k74Var);
                return;
            case 20:
                ((rkc) ((fr9) this.b).f).L.s(true, (float[]) this.c);
                return;
            case 21:
                skc skcVar = (skc) this.b;
                if (skcVar.b == ((scb[]) this.c)[0]) {
                    if (fg7.e1().getBoolean("asr_video_captions", false) && (un3Var = (scbVar = skcVar.b).f) != null && (DictationAsr.B((sn3) un3Var.b) || DictationAsr.z((sn3) scbVar.f.b))) {
                        skcVar.b();
                    }
                    skcVar.a.a();
                    return;
                }
                return;
            case 22:
                skc skcVar2 = (skc) this.b;
                if (skcVar2.b == ((scb) this.c) && skcVar2.d) {
                    skcVar2.d();
                    return;
                }
                return;
            case 23:
                String str2 = mhc.a;
                ((t74) ((clc) ((xhb) this.b).c)).a.G.M((sl2) this.c);
                return;
            case 24:
                nlc nlcVar = (nlc) this.c;
                String str3 = mhc.a;
                y74 y74Var2 = ((t74) ((clc) ((xhb) this.b).c)).a;
                y74Var2.k0 = nlcVar;
                y74Var2.m.e(25, new ib3(nlcVar));
                return;
            case 25:
                String str4 = mhc.a;
                kb3 kb3Var = ((t74) ((clc) ((xhb) this.b).c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1030, new kv2(U, (Exception) this.c, (byte) 18));
                return;
            case 26:
                String str5 = mhc.a;
                kb3 kb3Var2 = ((t74) ((clc) ((xhb) this.b).c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1019, new kv2(U2, (String) this.c, (byte) 25));
                return;
            case 27:
                flc flcVar = (flc) this.b;
                ud4.H(flcVar.s);
                gl.d3(new j9c(flcVar, ud4.J((TLRPC.Document) this.c), (byte) 28));
                return;
            case 28:
                flc flcVar2 = (flc) this.b;
                flcVar2.e = (File) this.c;
                flcVar2.a();
                return;
            default:
                jlc jlcVar = (jlc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (jlcVar.x != null) {
                        Bitmap bitmap2 = jlcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        jlcVar.w = jlcVar.x;
                    }
                    jlcVar.x = bitmap;
                    Bitmap bitmap3 = jlcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    jlcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(jlcVar.M);
                    jlcVar.K.setShader(jlcVar.H);
                    jlcVar.invalidate();
                    int M = gl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = jlcVar.getLayoutParams();
                    if (jlcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        jlcVar.setVisibility(0);
                        jlcVar.requestLayout();
                    }
                }
                jlcVar.f = null;
                return;
        }
    }
}
