package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ai4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ai4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, yjc yjcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = yjcVar;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int[] iArr;
        File file;
        int i3;
        String str;
        boolean z;
        boolean z2;
        boolean z3;
        d6d d6dVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r6 = null;
        r6 = null;
        r6 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ei4 ei4Var = (ei4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = ei4Var.n1;
                ri4.x0((TLRPC.TL_error) obj2, eVar, new c41(ei4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    kh7.e1().edit().putBoolean("n_0", true).apply();
                    ei4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new nh4(ei4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                li4 li4Var = (li4) obj3;
                ji4 ji4Var = (ji4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    c41.b0(li4Var.a).t(ag6.M0(2131743475, null), null).j();
                    pl.r(ji4Var);
                    return;
                }
                return;
            case 2:
                vi4 vi4Var = (vi4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                zi4 zi4Var = vi4Var.K;
                int[] iArr3 = zi4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!zi4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, zi4Var.g(!vi4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = vi4Var.V;
                if (i4 != 0 && (i2 = vi4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i2) << 2);
                    GLES20.glReadPixels(0, 0, vi4Var.V, vi4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(vi4Var.V, vi4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                qd qdVar = (qd) obj2;
                qg7 qg7Var = (qg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((nk4) obj3).e;
                if (qdVar != null) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(qg7Var);
                ak7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new fd7(messagesStorage, qg7Var, (byte) 24));
                return;
            case 4:
                rq4 rq4Var = (rq4) obj3;
                rq4Var.q2 = -1;
                u31 I = c41.b0((e) obj2).I(2131624052, ag6.a0(null, null, 2131750615, rq4Var.T1), ag6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                rq4Var.r2 = true;
                rq4Var.dismiss();
                rq4Var.n1.getMessagesController().i2(rq4Var.P1);
                return;
            case 5:
                rq4 rq4Var2 = (rq4) obj3;
                rq4Var2.q2 = rq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new ry3(rq4Var2, (Pair) obj2, (byte) 6));
                return;
            case 6:
                yw4 yw4Var = (yw4) obj3;
                String str2 = (String) obj;
                float f = yw4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(pl.q.x / 3.0f, pl.M(330.0f));
                    if (obj2 instanceof ws6) {
                        ws6 ws6Var = (ws6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        yw4Var.c(ws6Var, options);
                        lfb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = yw4Var.c(ws6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ws6Var.T == 0 && ws6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = ore.b(c, true);
                                ws6Var.T = iArr2[0];
                                ws6Var.U = iArr2[1];
                            } else {
                                int i5 = ws6Var.T;
                                if (i5 != 0 && (i3 = ws6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof lfb) && (file = ((lfb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        lfb.B(options2, min);
                        options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options2.inDither = true;
                        options2.inJustDecodeBounds = false;
                        decodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
                        iArr = null;
                    } else {
                        iArr = null;
                    }
                    pair = new Pair(decodeFile, iArr);
                }
                pl.e3(new ai4(yw4Var, str2, pair, (byte) 7));
                return;
            case 7:
                yw4 yw4Var2 = (yw4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        yw4.g0.put(str3, bitmap2);
                        HashMap hashMap = yw4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, yw4Var2.S)) {
                        yw4.d(str3);
                        return;
                    }
                    yw4Var2.a = bitmap2;
                    ?? r1 = yw4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        yw4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        yw4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    yw4Var2.h();
                    yw4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                bx4 bx4Var = (bx4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                kh7 kh7Var = (kh7) obj2;
                bx4Var.r = true;
                bx4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    kh7Var.k4(tL_contacts_resolvedPeer.users, false);
                    kh7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    ak7.a0(bx4Var.x.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    bx4Var.E();
                    return;
                }
                return;
            case 9:
                t05 t05Var = (t05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(t05Var.g2, (String) obj2)) {
                    t05Var.h2 = -1;
                    t05Var.b2.clear();
                    t05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        kh7 s1 = kh7.s1(t05Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        t05Var.T0(tL_contacts_found.my_results, hashSet);
                        t05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    t05Var.e2.O(true);
                    return;
                }
                return;
            case 10:
                q15 q15Var = (q15) obj3;
                hj9 hj9Var = (hj9) obj2;
                ny5 ny5Var = (ny5) obj;
                w25 w25Var = q15Var.z2;
                if (w25Var == null) {
                    q15Var.N();
                    w25Var = new w25(q15Var.X0, x1e.l(q15Var.H0), q15Var.H0, pl.M(6.0f));
                    q15Var.z2 = w25Var;
                }
                if (!w25Var.f(hj9Var, hj9Var.getContent(), false, q15Var.N(), ny5Var)) {
                    ny5Var.c0();
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                o65 o65Var = (o65) obj;
                if (cVar.Q.get((String) obj2) == o65Var) {
                    o65Var.e = true;
                    ArrayList arrayList = o65Var.f;
                    cVar.B0(o65Var);
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj4 = arrayList.get(i6);
                        i6++;
                        ((fkc) obj4).a(o65Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                yjc yjcVar = (yjc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str4 = "PROOF_ERROR";
                    if (exc == null || exc.getMessage() == null) {
                        str = "PROOF_ERROR";
                    } else {
                        str = exc.getMessage();
                    }
                    sb.append(str);
                    c.n(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str4 = exc.getMessage();
                    }
                    yjcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                yjcVar.a(importedWalletProof, null);
                return;
            case 13:
                ((w85) obj3).f = false;
                ((wl3) obj2).a((String) obj);
                return;
            case 14:
                b95 b95Var = (b95) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                b95Var.getClass();
                a82 a82Var = new a82((fkc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!b95Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        a82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    tt ttVar = new tt(b95Var, tonconnectsession, a82Var, (byte) 21);
                    if (tonconnectsession.closed) {
                        ttVar.a(null);
                        return;
                    } else {
                        b95Var.b.D0(new ai4(b95Var, ttVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                a82Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((gg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                x85 x85Var = (x85) obj2;
                b61 b61Var = (b61) obj;
                if (!((rk3) obj3).canScrollVertically(1)) {
                    x85Var.p = true;
                }
                if (x85Var.p && !x85Var.m && !x85Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                b61Var.setEnabled(z);
                return;
            case 17:
                b95 b95Var2 = (b95) obj3;
                tt ttVar2 = (tt) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = b95Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new qn1(b95Var2, ttVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    ttVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                b95 b95Var3 = (b95) obj3;
                w85 w85Var = (w85) obj2;
                b95Var3.getClass();
                wl3 wl3Var = new wl3((p85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = w85Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (w85Var.f) {
                        wl3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    w85Var.f = true;
                    b95Var3.b.D0(new dp1(b95Var3, w85Var, wl3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                wl3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                m95 m95Var = (m95) obj;
                p95.a.remove((eu) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    c41.c0(ag6.M0(2131742458, null));
                    m95Var.a();
                    return;
                }
                return;
            case 20:
                o95 o95Var = (o95) obj3;
                b61 b61Var2 = (b61) obj2;
                b61 b61Var3 = (b61) obj;
                boolean a = o95Var.a();
                if (!a && !o95Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b61Var2.setEnabled(z2);
                if (!a && !o95Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                b61Var3.setEnabled(z3);
                return;
            case 21:
                s95 s95Var = (s95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    s95Var.a.b(false);
                    c41.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    s95Var.a.b(false);
                    wub.y(null, 2131743475, c41.b0(s95Var), null);
                    return;
                } else {
                    s95Var.finishFragment();
                    return;
                }
            case 22:
                pf5 pf5Var = (pf5) obj3;
                ne5 ne5Var = (ne5) obj2;
                ne5 ne5Var2 = (ne5) obj;
                ValueAnimator valueAnimator = pf5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ne5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nf5(pf5Var, ne5Var, (byte) 3)).setDuration(100L).start();
                if (ne5Var2 != null) {
                    ne5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new le5(ne5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                sg5 sg5Var = (sg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ug5 ug5Var = sg5Var.J;
                j2a j2aVar = sg5Var.f;
                if (sg5Var.n) {
                    sg5Var.h = null;
                    sg5Var.d = arrayList2;
                    sg5Var.e = arrayList3;
                    j2aVar.f(arrayList2, null);
                    ug5Var.u0(sg5Var.I);
                    sg5Var.f();
                    if (sg5Var.n && !j2aVar.e() && sg5Var.b() == 0) {
                        ug5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                an0 an0Var = (an0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    m11 m11Var = (m11) arrayList4.get(i7);
                    if (an0.n(m11Var.c, str5) || ((d6dVar = m11Var.d) != null && (an0.n(d6dVar.c, str5) || an0.n(m11Var.d.d, str5)))) {
                        arrayList5.add(m11Var);
                    }
                }
                pl.e3(new oh5(an0Var, arrayList5, (byte) 1));
                return;
            case 25:
                String str6 = (String) obj2;
                je4 je4Var = (je4) obj;
                kr5 kr5Var = ((uq5) obj3).b;
                HashMap hashMap2 = kr5Var.h;
                ?? r2 = kr5Var.i;
                yq5 yq5Var = (yq5) hashMap2.remove(str6);
                if (yq5Var != null) {
                    ArrayList arrayList6 = yq5Var.v;
                    kr5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) yq5Var.x.get(i8);
                        String str8 = (String) yq5Var.y.get(i8);
                        int intValue = ((Integer) yq5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) yq5Var.w.get(i8)).intValue();
                        yq5 yq5Var2 = (yq5) r2.get(str7);
                        if (yq5Var2 == null) {
                            yq5Var2 = new yq5(kr5Var);
                            yq5Var2.a = yq5Var.a;
                            yq5Var2.h = yq5Var.h;
                            yq5Var2.o = yq5Var.o;
                            yq5Var2.p = je4Var.e();
                            yq5Var2.j = yq5Var.j;
                            yq5Var2.c = yq5Var.c;
                            yq5Var2.d = str7;
                            yq5Var2.i = yq5Var.i;
                            yq5Var2.m = intValue;
                            yq5Var2.g = yq5Var.g;
                            yq5Var2.r = yq5Var.r;
                            yq5Var2.u = new zq5(kr5Var, yq5Var2);
                            yq5Var2.f = str8;
                            yq5Var2.l = yq5Var.l;
                            yq5Var2.n = yq5Var.n;
                            r2.put(str7, yq5Var2);
                            kr5Var.j.add(kr5.j(str7));
                            arrayList7.add(yq5Var2.u);
                        }
                        yq5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        zq5 zq5Var = (zq5) arrayList7.get(i9);
                        yq5 yq5Var3 = zq5Var.c;
                        if (yq5Var3.m == 1) {
                            kr5Var.q.b(zq5Var);
                        } else {
                            py2 py2Var = kr5Var.p;
                            boolean z4 = yq5Var3.a;
                            if (!z4) {
                                py2Var.getClass();
                                zq5Var = new zq3(z4 ? 1 : 0, zq5Var);
                            }
                            ((yq3) py2Var.b).execute(zq5Var);
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((zq5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 27:
                cw5 cw5Var = (cw5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!cw5Var.N) {
                    cw5Var.f.setText(tL_langPackString.value);
                    kh7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 28:
                jw5 jw5Var = (jw5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (jw5Var.h) {
                    jw5Var.d = arrayList8;
                    jw5Var.e = arrayList9;
                    jw5Var.f();
                    jw5Var.n.r.e(false, true);
                    return;
                }
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((gx5) obj3).b2 = true;
                return;
        }
    }

    public ai4(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public ai4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
