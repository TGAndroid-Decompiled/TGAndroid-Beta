package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class of4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public of4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, zec zecVar) {
        this.a = (byte) 13;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = zecVar;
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
        t0d t0dVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r9 = null;
        r9 = null;
        r9 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r10 = false;
        boolean z2 = false;
        r10 = false;
        r10 = false;
        boolean z3 = false;
        Object obj = this.c;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                ?? r0 = (kg4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                kg4.w0((TLRPC.TL_error) obj2, r0, e31.b0(r0));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ce7.e1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject;
                    gf4 gf4Var = new gf4(r0.r, tL_chatlists_exportedChatlistInvite.invite);
                    gf4Var.y = new kf4(r0, (byte) 3);
                    gf4Var.x = new kf4(r0, (byte) 4);
                    r0.presentFragment(gf4Var);
                    gl.e3(new pf4(r0, tL_chatlists_exportedChatlistInvite, (byte) 0), 200L);
                    return;
                }
                return;
            case 1:
                xf4 xf4Var = (xf4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = xf4Var.r1;
                kg4.w0((TLRPC.TL_error) obj2, eVar, new e31(xf4Var.V1, null));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ce7.e1().edit().putBoolean("n_0", true).apply();
                    xf4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new gf4(xf4Var.T1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2).invite));
                    return;
                }
                return;
            case 2:
                eg4 eg4Var = (eg4) obj3;
                cg4 cg4Var = (cg4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    e31.b0(eg4Var.a).t(sc6.M0(2131743526, null), null).j();
                    gl.r(cg4Var);
                    return;
                }
                return;
            case 3:
                og4 og4Var = (og4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                rg4 rg4Var = og4Var.K;
                int[] iArr3 = rg4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!rg4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, rg4Var.g(!og4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = og4Var.V;
                if (i5 != 0 && (i2 = og4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, og4Var.V, og4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(og4Var.V, og4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 4:
                hd hdVar = (hd) obj2;
                id7 id7Var = (id7) obj;
                FiltersSetupActivity filtersSetupActivity = ((fi4) obj3).e;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().s4(id7Var);
                rg7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new aa7(messagesStorage, id7Var, (byte) 20));
                return;
            case 5:
                no4 no4Var = (no4) obj3;
                no4Var.u2 = -1;
                w21 I = e31.b0((e) obj2).I(2131624052, sc6.a0(null, null, 2131750615, no4Var.X1), sc6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                no4Var.v2 = true;
                no4Var.dismiss();
                no4Var.r1.getMessagesController().i2(no4Var.T1);
                return;
            case 6:
                no4 no4Var2 = (no4) obj3;
                no4Var2.u2 = no4Var2.r1.getConnectionsManager().sendRequest((TLObject) obj, new vw3(no4Var2, (Pair) obj2, (byte) 6));
                return;
            case 7:
                pu4 pu4Var = (pu4) obj3;
                String str2 = (String) obj;
                float f = pu4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(gl.q.x / 3.0f, gl.M(330.0f));
                    if (obj2 instanceof rp6) {
                        rp6 rp6Var = (rp6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        pu4Var.c(rp6Var, options);
                        rab.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = pu4Var.c(rp6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (rp6Var.T == 0 && rp6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = yle.b(c, true);
                                rp6Var.T = iArr2[0];
                                rp6Var.U = iArr2[1];
                            } else {
                                int i6 = rp6Var.T;
                                if (i6 != 0 && (i3 = rp6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof rab) && (file = ((rab) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        rab.B(options2, min);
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
                gl.d3(new of4(pu4Var, str2, pair, (byte) 8));
                return;
            case 8:
                pu4 pu4Var2 = (pu4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        pu4.g0.put(str3, bitmap2);
                        HashMap hashMap = pu4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, pu4Var2.S)) {
                        pu4.d(str3);
                        return;
                    }
                    pu4Var2.a = bitmap2;
                    ?? r1 = pu4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        pu4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        pu4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    pu4Var2.h();
                    pu4Var2.invalidate();
                    return;
                }
                return;
            case 9:
                su4 su4Var = (su4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                ce7 ce7Var = (ce7) obj2;
                su4Var.r = true;
                su4Var.d = false;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ce7Var.j4(tL_contacts_resolvedPeer.users, false);
                    ce7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    rg7.a0(su4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    su4Var.E();
                    return;
                }
                return;
            case 10:
                yx4 yx4Var = (yx4) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(yx4Var.k2, (String) obj2)) {
                    yx4Var.l2 = -1;
                    yx4Var.f2.clear();
                    yx4Var.g2.clear();
                    if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                        ce7 s1 = ce7.s1(yx4Var.a);
                        s1.j4(tL_contacts_found.users, false);
                        s1.c4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        yx4Var.Z0(tL_contacts_found.my_results, hashSet);
                        yx4Var.Z0(tL_contacts_found.results, hashSet);
                    }
                    yx4Var.i2.O(true);
                    return;
                }
                return;
            case 11:
                vy4 vy4Var = (vy4) obj3;
                af9 af9Var = (af9) obj2;
                gv5 gv5Var = (gv5) obj;
                b05 b05Var = vy4Var.D2;
                if (b05Var == null) {
                    vy4Var.R();
                    b05Var = new b05(vy4Var.Z0, awd.l(vy4Var.J0), vy4Var.J0, gl.M(6.0f));
                    vy4Var.D2 = b05Var;
                }
                if (!b05Var.e(af9Var, af9Var.getContent(), false, vy4Var.R(), gv5Var)) {
                    gv5Var.c0();
                    return;
                }
                return;
            case 12:
                c cVar = (c) obj3;
                s35 s35Var = (s35) obj;
                if (cVar.Q.get((String) obj2) == s35Var) {
                    s35Var.e = true;
                    ArrayList arrayList = s35Var.f;
                    cVar.y0(s35Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((gfc) obj4).a(s35Var);
                    }
                    arrayList.clear();
                    cVar.T();
                    return;
                }
                return;
            case 13:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                zec zecVar = (zec) obj;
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
                    zecVar.a(null, str4);
                    return;
                }
                c.P("proof done");
                zecVar.a(importedWalletProof, null);
                return;
            case 14:
                ((s55) obj3).f = false;
                ((ik3) obj2).a((String) obj);
                return;
            case 15:
                x55 x55Var = (x55) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                x55Var.getClass();
                s62 s62Var = new s62((gfc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!x55Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        s62Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ft ftVar = new ft(x55Var, tonconnectsession, s62Var, (byte) 20);
                    if (tonconnectsession.closed) {
                        ftVar.a(null);
                        return;
                    } else {
                        x55Var.b.A0(new of4(x55Var, ftVar, tonconnectsession, (byte) 18));
                        return;
                    }
                }
                s62Var.a("Missing TON Connect session data");
                return;
            case 16:
                ((ze2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 17:
                t55 t55Var = (t55) obj2;
                d51 d51Var = (d51) obj;
                if (!((cj3) obj3).canScrollVertically(1)) {
                    t55Var.p = true;
                }
                if (t55Var.p && !t55Var.m && !t55Var.n) {
                    z3 = true;
                }
                d51Var.setEnabled(z3);
                return;
            case 18:
                x55 x55Var2 = (x55) obj3;
                ft ftVar2 = (ft) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = x55Var2.b;
                String x = cVar2.x();
                byte[] D = cVar2.D();
                if (D != null) {
                    bArr = (byte[]) D.clone();
                }
                byte[] bArr2 = bArr;
                if (x != null && bArr2 != null) {
                    cVar2.E(true, false, false, new rm1(x55Var2, ftVar2, tonconnectsession2, x, bArr2, (byte) 5));
                    return;
                } else {
                    ftVar2.a("Wallet is not ready");
                    return;
                }
            case 19:
                x55 x55Var3 = (x55) obj3;
                s55 s55Var = (s55) obj2;
                x55Var3.getClass();
                ik3 ik3Var = new ik3((l55) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = s55Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (s55Var.f) {
                        ik3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    s55Var.f = true;
                    x55Var3.b.A0(new co1(x55Var3, s55Var, ik3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                ik3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                i65 i65Var = (i65) obj;
                l65.a.remove((rt) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    e31.c0(sc6.M0(2131742582, null));
                    i65Var.a();
                    return;
                }
                return;
            case 21:
                k65 k65Var = (k65) obj3;
                d51 d51Var2 = (d51) obj2;
                d51 d51Var3 = (d51) obj;
                boolean a = k65Var.a();
                if (!a && !k65Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                d51Var2.setEnabled(z);
                if (!a && !k65Var.d) {
                    z2 = true;
                }
                d51Var3.setEnabled(z2);
                return;
            case 22:
                o65 o65Var = (o65) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tL_error != null) {
                    o65Var.a.b(false);
                    e31.e0(tL_error);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                    o65Var.a.b(false);
                    mqb.x(null, 2131743526, e31.b0(o65Var), null);
                    return;
                } else {
                    o65Var.finishFragment();
                    return;
                }
            case 23:
                kc5 kc5Var = (kc5) obj3;
                hb5 hb5Var = (hb5) obj2;
                hb5 hb5Var2 = (hb5) obj;
                ValueAnimator valueAnimator = kc5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                hb5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ic5(kc5Var, hb5Var, (byte) 3)).setDuration(100L).start();
                if (hb5Var2 != null) {
                    hb5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new fb5(hb5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 24:
                nd5 nd5Var = (nd5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                pd5 pd5Var = nd5Var.J;
                cy9 cy9Var = nd5Var.f;
                if (nd5Var.n) {
                    nd5Var.h = null;
                    nd5Var.d = arrayList2;
                    nd5Var.e = arrayList3;
                    cy9Var.f(arrayList2, null);
                    pd5Var.s0(nd5Var.I);
                    nd5Var.f();
                    if (nd5Var.n && !cy9Var.e() && nd5Var.b() == 0) {
                        pd5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                cm0 cm0Var = (cm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    o01 o01Var = (o01) arrayList4.get(i7);
                    if (cm0.n(o01Var.c, str5) || ((t0dVar = o01Var.d) != null && (cm0.n(t0dVar.c, str5) || cm0.n(o01Var.d.d, str5)))) {
                        arrayList5.add(o01Var);
                    }
                }
                gl.d3(new pf4(cm0Var, arrayList5, (byte) 29));
                return;
            case 26:
                String str6 = (String) obj2;
                dc4 dc4Var = (dc4) obj;
                ho5 ho5Var = ((rn5) obj3).b;
                HashMap hashMap2 = ho5Var.h;
                ?? r2 = ho5Var.i;
                vn5 vn5Var = (vn5) hashMap2.remove(str6);
                if (vn5Var != null) {
                    ArrayList arrayList6 = vn5Var.v;
                    ho5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) vn5Var.x.get(i8);
                        String str8 = (String) vn5Var.y.get(i8);
                        int intValue = ((Integer) vn5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) vn5Var.w.get(i8)).intValue();
                        vn5 vn5Var2 = (vn5) r2.get(str7);
                        if (vn5Var2 == null) {
                            vn5Var2 = new vn5(ho5Var);
                            vn5Var2.a = vn5Var.a;
                            vn5Var2.h = vn5Var.h;
                            vn5Var2.o = vn5Var.o;
                            vn5Var2.p = dc4Var.e();
                            vn5Var2.j = vn5Var.j;
                            vn5Var2.c = vn5Var.c;
                            vn5Var2.d = str7;
                            vn5Var2.i = vn5Var.i;
                            vn5Var2.m = intValue;
                            vn5Var2.g = vn5Var.g;
                            vn5Var2.r = vn5Var.r;
                            vn5Var2.u = new wn5(ho5Var, vn5Var2);
                            vn5Var2.f = str8;
                            vn5Var2.l = vn5Var.l;
                            vn5Var2.n = vn5Var.n;
                            r2.put(str7, vn5Var2);
                            ho5Var.j.add(ho5.j(str7));
                            arrayList7.add(vn5Var2.u);
                        }
                        vn5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        wn5 wn5Var = (wn5) arrayList7.get(i9);
                        vn5 vn5Var3 = wn5Var.c;
                        if (vn5Var3.m == 1) {
                            ho5Var.q.c(wn5Var);
                        } else {
                            bx2 bx2Var = ho5Var.p;
                            boolean z4 = vn5Var3.a;
                            if (!z4) {
                                bx2Var.getClass();
                                wn5Var = new hp3(z4 ? 1 : 0, wn5Var);
                            }
                            ((gp3) bx2Var.b).execute(wn5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((wn5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                ys5 ys5Var = (ys5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!ys5Var.N) {
                    ys5Var.f.setText(tL_langPackString.value);
                    ce7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                et5 et5Var = (et5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (et5Var.h) {
                    et5Var.d = arrayList8;
                    et5Var.e = arrayList9;
                    et5Var.f();
                    et5Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public of4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public of4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.d = obj;
        this.c = tLObject;
        this.b = obj2;
    }
}
