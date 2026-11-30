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
import org.webrtc.VideoSource;
public final class sac implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public sac(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        nbb nbbVar;
        cn3 cn3Var;
        int i;
        ArrayList arrayList = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.b).q0((byte[]) this.c);
                return;
            case 1:
                ((TwoStepVerificationActivity) this.b).p0((TLRPC.TL_error) this.c);
                return;
            case 2:
                ((TwoStepVerificationActivity) this.b).i0((TL_account.updatePasswordSettings) this.c);
                return;
            case 3:
                ((nbc) this.b).s0((String) this.c);
                return;
            case 4:
                Runnable runnable = (Runnable) this.c;
                yk2[] yk2VarArr = ((nbc) this.b).x.f;
                int length = yk2VarArr.length;
                while (i2 < length) {
                    yk2VarArr[i2].D(0.0f);
                    i2++;
                }
                runnable.run();
                return;
            case 5:
                UndoView undoView = (UndoView) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i3 = UndoView.j0;
                if (tLObject instanceof TLRPC.PaymentReceipt) {
                    undoView.s.presentFragment(new p((TLRPC.PaymentReceipt) tLObject));
                    return;
                }
                return;
            case 6:
                ((acc) this.b).E.onClick((sob) this.c);
                return;
            case 7:
                wec wecVar = (wec) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                wecVar.getClass();
                if (tLObject2 != null) {
                    wecVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    wecVar.getNotificationCenter().k(325, new Object[0]);
                    wecVar.r0 = false;
                    wecVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 8:
                afc afcVar = (afc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = afcVar.e;
                ArrayList arrayList3 = afcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                ef7.s1(afcVar.a).c4(arrayList3, false);
                afcVar.c = false;
                afcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 9:
                qfc qfcVar = (qfc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = qfcVar.e2;
                arrayList4.clear();
                qfcVar.q2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    ef7 s1 = ef7.s1(qfcVar.a);
                    s1.j4(tL_contacts_found.users, false);
                    s1.c4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i4);
                        i4++;
                        long n = ig3.n(peer);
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
                        long n2 = ig3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                qfcVar.h1(true, true);
                return;
            case 10:
                da6 da6Var = (da6) this.c;
                if (((zea) this.b).a instanceof i2) {
                    da6Var.cancel(false);
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$showPremium$19((io8) this.c);
                return;
            case 12:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$16((ngc) this.c);
                return;
            case 14:
                zf5.a1((Context) this.b, null, (i63) this.c, null);
                return;
            case 15:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 16:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 17:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 18:
                jjc jjcVar = (jjc) this.b;
                p64 p64Var = (p64) this.c;
                Throwable cause = p64Var.getCause();
                if ((cause instanceof to6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    ed4.g(p64Var, true);
                    ed4.d("av1 codec failed, we think this codec is not supported");
                    ef7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = jjc.m0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = jjcVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            gjc gjcVar = (gjc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = gjcVar.d;
                                if (i6 < arrayList8.size()) {
                                    ijc ijcVar = (ijc) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(ijcVar.m) && !jjc.C0(ijcVar.m)) {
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
                    jjcVar.O = arrayList;
                    if (arrayList != null) {
                        jjcVar.j0(arrayList, jjcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = jjcVar.n;
                if (textureView != null && ((!jjcVar.F && (cause instanceof vo6)) || (cause instanceof tjb))) {
                    jjcVar.F = true;
                    if (jjcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(jjcVar.n);
                            viewGroup.removeView(jjcVar.n);
                            viewGroup.addView(jjcVar.n, indexOfChild);
                        }
                        hp3 hp3Var = jjcVar.b;
                        if (hp3Var != null) {
                            hp3Var.postRunnable(new y1c(jjcVar, (byte) 19));
                            return;
                        }
                        d74 d74Var = jjcVar.d;
                        TextureView textureView2 = jjcVar.n;
                        d74Var.y1();
                        if (textureView2 != null && textureView2 == d74Var.X) {
                            d74Var.y1();
                            d74Var.i1();
                            d74Var.q1(null);
                            d74Var.f1(0, 0);
                        }
                        jjcVar.d.s1(jjcVar.n);
                        ArrayList arrayList9 = jjcVar.O;
                        if (arrayList9 != null) {
                            jjcVar.j0(arrayList9, jjcVar.P);
                        } else {
                            boolean z = jjcVar.V;
                            Uri uri = jjcVar.R;
                            String str = jjcVar.T;
                            if (z) {
                                jjcVar.k0(uri, str, jjcVar.S, jjcVar.U);
                            } else {
                                jjcVar.i0(uri, str);
                            }
                        }
                        jjcVar.g0();
                        return;
                    }
                    return;
                }
                jjcVar.K.onError(jjcVar, p64Var);
                return;
            case 19:
                ((jjc) ((bq9) this.b).f).L.y(true, (float[]) this.c);
                return;
            case 20:
                kjc kjcVar = (kjc) this.b;
                if (kjcVar.b == ((nbb[]) this.c)[0]) {
                    if (ef7.e1().getBoolean("asr_video_captions", false) && (cn3Var = (nbbVar = kjcVar.b).f) != null && (DictationAsr.B((an3) cn3Var.b) || DictationAsr.z((an3) nbbVar.f.b))) {
                        kjcVar.b();
                    }
                    kjcVar.a.a();
                    return;
                }
                return;
            case 21:
                kjc kjcVar2 = (kjc) this.b;
                if (kjcVar2.b == ((nbb) this.c) && kjcVar2.d) {
                    kjcVar2.d();
                    return;
                }
                return;
            case 22:
                String str2 = egc.a;
                ((y64) ((ujc) ((gbb) this.b).c)).a.G.S((zk2) this.c);
                return;
            case 23:
                fkc fkcVar = (fkc) this.c;
                String str3 = egc.a;
                d74 d74Var2 = ((y64) ((ujc) ((gbb) this.b).c)).a;
                d74Var2.k0 = fkcVar;
                d74Var2.m.e(25, new oa3(fkcVar));
                return;
            case 24:
                String str4 = egc.a;
                qa3 qa3Var = ((y64) ((ujc) ((gbb) this.b).c)).a.s;
                uj U = qa3Var.U();
                qa3Var.V(U, 1030, new ru2(U, (Exception) this.c, (byte) 18));
                return;
            case 25:
                String str5 = egc.a;
                qa3 qa3Var2 = ((y64) ((ujc) ((gbb) this.b).c)).a.s;
                uj U2 = qa3Var2.U();
                qa3Var2.V(U2, 1019, new ru2(U2, (String) this.c, (byte) 25));
                return;
            case 26:
                xjc xjcVar = (xjc) this.b;
                zc4.H(xjcVar.s);
                hl.d3(new sac(xjcVar, zc4.J((TLRPC.Document) this.c), (byte) 27));
                return;
            case 27:
                xjc xjcVar2 = (xjc) this.b;
                xjcVar2.e = (File) this.c;
                xjcVar2.a();
                return;
            case 28:
                bkc bkcVar = (bkc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (bkcVar.x != null) {
                        Bitmap bitmap2 = bkcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        bkcVar.w = bkcVar.x;
                    }
                    bkcVar.x = bitmap;
                    Bitmap bitmap3 = bkcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    bkcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(bkcVar.M);
                    bkcVar.K.setShader(bkcVar.H);
                    bkcVar.invalidate();
                    int M = hl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = bkcVar.getLayoutParams();
                    if (bkcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        bkcVar.setVisibility(0);
                        bkcVar.requestLayout();
                    }
                }
                bkcVar.f = null;
                return;
            default:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
        }
    }
}
