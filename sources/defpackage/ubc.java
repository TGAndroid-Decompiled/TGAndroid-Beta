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
public final class ubc implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ubc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        TLObject b2;
        TLObject b22;
        ocb ocbVar;
        un3 un3Var;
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
                ((pcc) this.b).s0((String) this.c);
                return;
            case 4:
                Runnable runnable = (Runnable) this.c;
                rl2[] rl2VarArr = ((pcc) this.b).x.f;
                int length = rl2VarArr.length;
                while (i2 < length) {
                    rl2VarArr[i2].D(0.0f);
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
                ((cdc) this.b).E.onClick((vpb) this.c);
                return;
            case 7:
                yfc yfcVar = (yfc) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yfcVar.getClass();
                if (tLObject2 != null) {
                    yfcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject2).period / 60;
                    yfcVar.getNotificationCenter().k(325, new Object[0]);
                    yfcVar.r0 = false;
                    yfcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 8:
                cgc cgcVar = (cgc) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ArrayList arrayList2 = cgcVar.e;
                ArrayList arrayList3 = cgcVar.d;
                if (tLObject3 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject3).chats);
                }
                fg7.s1(cgcVar.a).c4(arrayList3, false);
                cgcVar.c = false;
                cgcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 9:
                sgc sgcVar = (sgc) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = sgcVar.a2;
                arrayList4.clear();
                sgcVar.m2 = -1;
                if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                    fg7 s1 = fg7.s1(sgcVar.a);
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
                sgcVar.b1(true, true);
                return;
            case 10:
                bb6 bb6Var = (bb6) this.c;
                if (((aga) this.b).a instanceof i2) {
                    bb6Var.cancel(false);
                    return;
                }
                return;
            case 11:
                ((VideoAds) this.b).lambda$showPremium$19((kp8) this.c);
                return;
            case 12:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 13:
                ((VideoAds) this.b).lambda$show$16((phc) this.c);
                return;
            case 14:
                wg5.U0((Context) this.b, null, (c73) this.c, null);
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
                lkc lkcVar = (lkc) this.b;
                k74 k74Var = (k74) this.c;
                Throwable cause = k74Var.getCause();
                if ((cause instanceof rp6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    zd4.g(k74Var, true);
                    zd4.d("av1 codec failed, we think this codec is not supported");
                    fg7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = lkc.m0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = lkcVar.O;
                    if (arrayList7 != null) {
                        int i5 = 0;
                        while (i5 < arrayList7.size()) {
                            ikc ikcVar = (ikc) arrayList7.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList8 = ikcVar.d;
                                if (i6 < arrayList8.size()) {
                                    kkc kkcVar = (kkc) arrayList8.get(i6);
                                    if (!TextUtils.isEmpty(kkcVar.m) && !lkc.C0(kkcVar.m)) {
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
                    lkcVar.O = arrayList;
                    if (arrayList != null) {
                        lkcVar.j0(arrayList, lkcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = lkcVar.n;
                if (textureView != null && ((!lkcVar.F && (cause instanceof tp6)) || (cause instanceof vkb))) {
                    lkcVar.F = true;
                    if (lkcVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(lkcVar.n);
                            viewGroup.removeView(lkcVar.n);
                            viewGroup.addView(lkcVar.n, indexOfChild);
                        }
                        aq3 aq3Var = lkcVar.b;
                        if (aq3Var != null) {
                            aq3Var.postRunnable(new cxb(lkcVar, (byte) 23));
                            return;
                        }
                        y74 y74Var = lkcVar.d;
                        TextureView textureView2 = lkcVar.n;
                        y74Var.y1();
                        if (textureView2 != null && textureView2 == y74Var.X) {
                            y74Var.y1();
                            y74Var.i1();
                            y74Var.q1(null);
                            y74Var.f1(0, 0);
                        }
                        lkcVar.d.s1(lkcVar.n);
                        ArrayList arrayList9 = lkcVar.O;
                        if (arrayList9 != null) {
                            lkcVar.j0(arrayList9, lkcVar.P);
                        } else {
                            boolean z = lkcVar.V;
                            Uri uri = lkcVar.R;
                            String str = lkcVar.T;
                            if (z) {
                                lkcVar.k0(uri, str, lkcVar.S, lkcVar.U);
                            } else {
                                lkcVar.i0(uri, str);
                            }
                        }
                        lkcVar.g0();
                        return;
                    }
                    return;
                }
                lkcVar.K.onError(lkcVar, k74Var);
                return;
            case 19:
                ((lkc) ((br9) this.b).f).L.s(true, (float[]) this.c);
                return;
            case 20:
                mkc mkcVar = (mkc) this.b;
                if (mkcVar.b == ((ocb[]) this.c)[0]) {
                    if (fg7.e1().getBoolean("asr_video_captions", false) && (un3Var = (ocbVar = mkcVar.b).f) != null && (DictationAsr.B((sn3) un3Var.b) || DictationAsr.z((sn3) ocbVar.f.b))) {
                        mkcVar.b();
                    }
                    mkcVar.a.a();
                    return;
                }
                return;
            case 21:
                mkc mkcVar2 = (mkc) this.b;
                if (mkcVar2.b == ((ocb) this.c) && mkcVar2.d) {
                    mkcVar2.d();
                    return;
                }
                return;
            case 22:
                String str2 = ghc.a;
                ((t74) ((wkc) ((thb) this.b).c)).a.G.M((sl2) this.c);
                return;
            case 23:
                hlc hlcVar = (hlc) this.c;
                String str3 = ghc.a;
                y74 y74Var2 = ((t74) ((wkc) ((thb) this.b).c)).a;
                y74Var2.k0 = hlcVar;
                y74Var2.m.e(25, new ib3(hlcVar));
                return;
            case 24:
                String str4 = ghc.a;
                kb3 kb3Var = ((t74) ((wkc) ((thb) this.b).c)).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1030, new kv2(U, (Exception) this.c, (byte) 18));
                return;
            case 25:
                String str5 = ghc.a;
                kb3 kb3Var2 = ((t74) ((wkc) ((thb) this.b).c)).a.s;
                tj U2 = kb3Var2.U();
                kb3Var2.V(U2, 1019, new kv2(U2, (String) this.c, (byte) 25));
                return;
            case 26:
                zkc zkcVar = (zkc) this.b;
                ud4.H(zkcVar.s);
                gl.d3(new ubc(zkcVar, ud4.J((TLRPC.Document) this.c), (byte) 27));
                return;
            case 27:
                zkc zkcVar2 = (zkc) this.b;
                zkcVar2.e = (File) this.c;
                zkcVar2.a();
                return;
            case 28:
                dlc dlcVar = (dlc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (dlcVar.x != null) {
                        Bitmap bitmap2 = dlcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        dlcVar.w = dlcVar.x;
                    }
                    dlcVar.x = bitmap;
                    Bitmap bitmap3 = dlcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    dlcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(dlcVar.M);
                    dlcVar.K.setShader(dlcVar.H);
                    dlcVar.invalidate();
                    int M = gl.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = dlcVar.getLayoutParams();
                    if (dlcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        dlcVar.setVisibility(0);
                        dlcVar.requestLayout();
                    }
                }
                dlcVar.f = null;
                return;
            default:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
        }
    }
}
