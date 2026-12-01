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
public final class tg4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tg4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, ohc ohcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = ohcVar;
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
        p3d p3dVar;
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
                xg4 xg4Var = (xg4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = xg4Var.n1;
                lh4.x0((TLRPC.TL_error) obj2, eVar, new p31(xg4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    fg7.e1().edit().putBoolean("n_0", true).apply();
                    xg4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new hg4(xg4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                fh4 fh4Var = (fh4) obj3;
                dh4 dh4Var = (dh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    p31.b0(fh4Var.a).t(ue6.M0(2131743524, null), null).j();
                    gl.r(dh4Var);
                    return;
                }
                return;
            case 2:
                qh4 qh4Var = (qh4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                uh4 uh4Var = qh4Var.K;
                int[] iArr3 = uh4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!uh4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, uh4Var.g(!qh4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = qh4Var.V;
                if (i4 != 0 && (i2 = qh4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i2) << 2);
                    GLES20.glReadPixels(0, 0, qh4Var.V, qh4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(qh4Var.V, qh4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                hd hdVar = (hd) obj2;
                lf7 lf7Var = (lf7) obj;
                FiltersSetupActivity filtersSetupActivity = ((ij4) obj3).e;
                if (hdVar != null) {
                    try {
                        hdVar.dismiss();
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().s4(lf7Var);
                vi7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new dc7(messagesStorage, lf7Var, (byte) 20));
                return;
            case 4:
                op4 op4Var = (op4) obj3;
                op4Var.q2 = -1;
                h31 I = p31.b0((e) obj2).I(2131624052, ue6.a0(null, null, 2131750615, op4Var.T1), ue6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                op4Var.r2 = true;
                op4Var.dismiss();
                op4Var.n1.getMessagesController().i2(op4Var.P1);
                return;
            case 5:
                op4 op4Var2 = (op4) obj3;
                op4Var2.q2 = op4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new vx3(op4Var2, (Pair) obj2, (byte) 6));
                return;
            case 6:
                uv4 uv4Var = (uv4) obj3;
                String str2 = (String) obj;
                float f = uv4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(gl.q.x / 3.0f, gl.M(330.0f));
                    if (obj2 instanceof rr6) {
                        rr6 rr6Var = (rr6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        uv4Var.c(rr6Var, options);
                        ddb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = uv4Var.c(rr6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (rr6Var.T == 0 && rr6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = ape.b(c, true);
                                rr6Var.T = iArr2[0];
                                rr6Var.U = iArr2[1];
                            } else {
                                int i5 = rr6Var.T;
                                if (i5 != 0 && (i3 = rr6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof ddb) && (file = ((ddb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        ddb.B(options2, min);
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
                gl.d3(new tg4(uv4Var, str2, pair, (byte) 7));
                return;
            case 7:
                uv4 uv4Var2 = (uv4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        uv4.g0.put(str3, bitmap2);
                        HashMap hashMap = uv4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, uv4Var2.S)) {
                        uv4.d(str3);
                        return;
                    }
                    uv4Var2.a = bitmap2;
                    ?? r1 = uv4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        uv4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        uv4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    uv4Var2.h();
                    uv4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                xv4 xv4Var = (xv4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                fg7 fg7Var = (fg7) obj2;
                xv4Var.r = true;
                xv4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fg7Var.j4(tL_contacts_resolvedPeer.users, false);
                    fg7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    vi7.a0(xv4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    xv4Var.E();
                    return;
                }
                return;
            case 9:
                pz4 pz4Var = (pz4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(pz4Var.g2, (String) obj2)) {
                    pz4Var.h2 = -1;
                    pz4Var.b2.clear();
                    pz4Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        fg7 s1 = fg7.s1(pz4Var.a);
                        s1.j4(tL_contacts_found.users, false);
                        s1.c4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        pz4Var.T0(tL_contacts_found.my_results, hashSet);
                        pz4Var.T0(tL_contacts_found.results, hashSet);
                    }
                    pz4Var.e2.O(true);
                    return;
                }
                return;
            case 10:
                m05 m05Var = (m05) obj3;
                lh9 lh9Var = (lh9) obj2;
                hx5 hx5Var = (hx5) obj;
                s15 s15Var = m05Var.z2;
                if (s15Var == null) {
                    m05Var.N();
                    s15Var = new s15(m05Var.X0, izd.l(m05Var.H0), m05Var.H0, gl.M(6.0f));
                    m05Var.z2 = s15Var;
                }
                if (!s15Var.f(lh9Var, lh9Var.getContent(), false, m05Var.N(), hx5Var)) {
                    hx5Var.c0();
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                k55 k55Var = (k55) obj;
                if (cVar.Q.get((String) obj2) == k55Var) {
                    k55Var.e = true;
                    ArrayList arrayList = k55Var.f;
                    cVar.B0(k55Var);
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj4 = arrayList.get(i6);
                        i6++;
                        ((vhc) obj4).a(k55Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                ohc ohcVar = (ohc) obj;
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
                    ohcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                ohcVar.a(importedWalletProof, null);
                return;
            case 13:
                ((s75) obj3).f = false;
                ((dl3) obj2).a((String) obj);
                return;
            case 14:
                x75 x75Var = (x75) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                x75Var.getClass();
                n72 n72Var = new n72((vhc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!x75Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        n72Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    et etVar = new et(x75Var, tonconnectsession, n72Var, (byte) 21);
                    if (tonconnectsession.closed) {
                        etVar.a(null);
                        return;
                    } else {
                        x75Var.b.D0(new tg4(x75Var, etVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                n72Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((tf2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                t75 t75Var = (t75) obj2;
                o51 o51Var = (o51) obj;
                if (!((yj3) obj3).canScrollVertically(1)) {
                    t75Var.p = true;
                }
                if (t75Var.p && !t75Var.m && !t75Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                o51Var.setEnabled(z);
                return;
            case 17:
                x75 x75Var2 = (x75) obj3;
                et etVar2 = (et) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = x75Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new dn1(x75Var2, etVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    etVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                x75 x75Var3 = (x75) obj3;
                s75 s75Var = (s75) obj2;
                x75Var3.getClass();
                dl3 dl3Var = new dl3((l75) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = s75Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (s75Var.f) {
                        dl3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    s75Var.f = true;
                    x75Var3.b.D0(new po1(x75Var3, s75Var, dl3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                dl3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                i85 i85Var = (i85) obj;
                l85.a.remove((qt) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    p31.c0(ue6.M0(2131742507, null));
                    i85Var.a();
                    return;
                }
                return;
            case 20:
                k85 k85Var = (k85) obj3;
                o51 o51Var2 = (o51) obj2;
                o51 o51Var3 = (o51) obj;
                boolean a = k85Var.a();
                if (!a && !k85Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o51Var2.setEnabled(z2);
                if (!a && !k85Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o51Var3.setEnabled(z3);
                return;
            case 21:
                o85 o85Var = (o85) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    o85Var.a.b(false);
                    p31.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    o85Var.a.b(false);
                    psb.y(null, 2131743524, p31.b0(o85Var), null);
                    return;
                } else {
                    o85Var.finishFragment();
                    return;
                }
            case 22:
                me5 me5Var = (me5) obj3;
                kd5 kd5Var = (kd5) obj2;
                kd5 kd5Var2 = (kd5) obj;
                ValueAnimator valueAnimator = me5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                kd5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ke5(me5Var, kd5Var, (byte) 3)).setDuration(100L).start();
                if (kd5Var2 != null) {
                    kd5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new id5(kd5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                pf5 pf5Var = (pf5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                rf5 rf5Var = pf5Var.J;
                m0a m0aVar = pf5Var.f;
                if (pf5Var.n) {
                    pf5Var.h = null;
                    pf5Var.d = arrayList2;
                    pf5Var.e = arrayList3;
                    m0aVar.f(arrayList2, null);
                    rf5Var.u0(pf5Var.I);
                    pf5Var.f();
                    if (pf5Var.n && !m0aVar.e() && pf5Var.b() == 0) {
                        rf5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                nm0 nm0Var = (nm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    z01 z01Var = (z01) arrayList4.get(i7);
                    if (nm0.n(z01Var.c, str5) || ((p3dVar = z01Var.d) != null && (nm0.n(p3dVar.c, str5) || nm0.n(z01Var.d.d, str5)))) {
                        arrayList5.add(z01Var);
                    }
                }
                gl.d3(new nh4(nm0Var, arrayList5, (byte) 29));
                return;
            case 25:
                String str6 = (String) obj2;
                ed4 ed4Var = (ed4) obj;
                hq5 hq5Var = ((rp5) obj3).b;
                HashMap hashMap2 = hq5Var.h;
                ?? r2 = hq5Var.i;
                vp5 vp5Var = (vp5) hashMap2.remove(str6);
                if (vp5Var != null) {
                    ArrayList arrayList6 = vp5Var.v;
                    hq5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) vp5Var.x.get(i8);
                        String str8 = (String) vp5Var.y.get(i8);
                        int intValue = ((Integer) vp5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) vp5Var.w.get(i8)).intValue();
                        vp5 vp5Var2 = (vp5) r2.get(str7);
                        if (vp5Var2 == null) {
                            vp5Var2 = new vp5(hq5Var);
                            vp5Var2.a = vp5Var.a;
                            vp5Var2.h = vp5Var.h;
                            vp5Var2.o = vp5Var.o;
                            vp5Var2.p = ed4Var.e();
                            vp5Var2.j = vp5Var.j;
                            vp5Var2.c = vp5Var.c;
                            vp5Var2.d = str7;
                            vp5Var2.i = vp5Var.i;
                            vp5Var2.m = intValue;
                            vp5Var2.g = vp5Var.g;
                            vp5Var2.r = vp5Var.r;
                            vp5Var2.u = new wp5(hq5Var, vp5Var2);
                            vp5Var2.f = str8;
                            vp5Var2.l = vp5Var.l;
                            vp5Var2.n = vp5Var.n;
                            r2.put(str7, vp5Var2);
                            hq5Var.j.add(hq5.j(str7));
                            arrayList7.add(vp5Var2.u);
                        }
                        vp5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        wp5 wp5Var = (wp5) arrayList7.get(i9);
                        vp5 vp5Var3 = wp5Var.c;
                        if (vp5Var3.m == 1) {
                            hq5Var.q.c(wp5Var);
                        } else {
                            wx2 wx2Var = hq5Var.p;
                            boolean z4 = vp5Var3.a;
                            if (!z4) {
                                wx2Var.getClass();
                                wp5Var = new dq3(z4 ? 1 : 0, wp5Var);
                            }
                            ((cq3) wx2Var.b).execute(wp5Var);
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((wp5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 27:
                yu5 yu5Var = (yu5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!yu5Var.N) {
                    yu5Var.f.setText(tL_langPackString.value);
                    fg7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 28:
                fv5 fv5Var = (fv5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (fv5Var.h) {
                    fv5Var.d = arrayList8;
                    fv5Var.e = arrayList9;
                    fv5Var.f();
                    fv5Var.n.r.e(false, true);
                    return;
                }
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((cw5) obj3).b2 = true;
                return;
        }
    }

    public tg4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public tg4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
