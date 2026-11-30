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
public final class uf4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public uf4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, ggc ggcVar) {
        this.a = (byte) 13;
        this.d = importedWalletProof;
        this.b = exc;
        this.c = ggcVar;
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
        l2d l2dVar;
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
                ?? r0 = (qg4) obj3;
                TLObject tLObject = (TLObject) obj;
                r0.getClass();
                qg4.w0((TLRPC.TL_error) obj2, r0, e31.b0(r0));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ef7.e1().edit().putBoolean("n_0", true).apply();
                    r0.getMessagesController().k3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject;
                    mf4 mf4Var = new mf4(r0.r, tL_chatlists_exportedChatlistInvite.invite);
                    mf4Var.y = new qf4(r0, (byte) 3);
                    mf4Var.x = new qf4(r0, (byte) 4);
                    r0.presentFragment(mf4Var);
                    hl.e3(new vf4(r0, tL_chatlists_exportedChatlistInvite, (byte) 0), 200L);
                    return;
                }
                return;
            case 1:
                dg4 dg4Var = (dg4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                e eVar = dg4Var.r1;
                qg4.w0((TLRPC.TL_error) obj2, eVar, new e31(dg4Var.V1, null));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ef7.e1().edit().putBoolean("n_0", true).apply();
                    dg4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new mf4(dg4Var.T1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2).invite));
                    return;
                }
                return;
            case 2:
                kg4 kg4Var = (kg4) obj3;
                ig4 ig4Var = (ig4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    e31.b0(kg4Var.a).t(xd6.M0(2131743526, null), null).j();
                    hl.r(ig4Var);
                    return;
                }
                return;
            case 3:
                ug4 ug4Var = (ug4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                xg4 xg4Var = ug4Var.K;
                int[] iArr3 = xg4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!xg4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, xg4Var.g(!ug4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = ug4Var.V;
                if (i5 != 0 && (i2 = ug4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, ug4Var.V, ug4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(ug4Var.V, ug4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 4:
                id idVar = (id) obj2;
                ke7 ke7Var = (ke7) obj;
                FiltersSetupActivity filtersSetupActivity = ((mi4) obj3).e;
                if (idVar != null) {
                    try {
                        idVar.dismiss();
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().s4(ke7Var);
                uh7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new ya7(messagesStorage, ke7Var, (byte) 21));
                return;
            case 5:
                so4 so4Var = (so4) obj3;
                so4Var.u2 = -1;
                w21 I = e31.b0((e) obj2).I(2131624052, xd6.a0(null, null, 2131750615, so4Var.X1), xd6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                so4Var.v2 = true;
                so4Var.dismiss();
                so4Var.r1.getMessagesController().i2(so4Var.T1);
                return;
            case 6:
                so4 so4Var2 = (so4) obj3;
                so4Var2.u2 = so4Var2.r1.getConnectionsManager().sendRequest((TLObject) obj, new yw3(so4Var2, (Pair) obj2, (byte) 6));
                return;
            case 7:
                yu4 yu4Var = (yu4) obj3;
                String str2 = (String) obj;
                float f = yu4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(hl.q.x / 3.0f, hl.M(330.0f));
                    if (obj2 instanceof uq6) {
                        uq6 uq6Var = (uq6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        yu4Var.c(uq6Var, options);
                        zbb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = yu4Var.c(uq6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (uq6Var.T == 0 && uq6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = wne.b(c, true);
                                uq6Var.T = iArr2[0];
                                uq6Var.U = iArr2[1];
                            } else {
                                int i6 = uq6Var.T;
                                if (i6 != 0 && (i3 = uq6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof zbb) && (file = ((zbb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        zbb.B(options2, min);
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
                hl.d3(new uf4(yu4Var, str2, pair, (byte) 8));
                return;
            case 8:
                yu4 yu4Var2 = (yu4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        yu4.g0.put(str3, bitmap2);
                        HashMap hashMap = yu4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, yu4Var2.S)) {
                        yu4.d(str3);
                        return;
                    }
                    yu4Var2.a = bitmap2;
                    ?? r1 = yu4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        yu4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        yu4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    yu4Var2.h();
                    yu4Var2.invalidate();
                    return;
                }
                return;
            case 9:
                bv4 bv4Var = (bv4) obj3;
                TLObject tLObject3 = (TLObject) obj;
                ef7 ef7Var = (ef7) obj2;
                bv4Var.r = true;
                bv4Var.d = false;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ef7Var.j4(tL_contacts_resolvedPeer.users, false);
                    ef7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    uh7.a0(bv4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    bv4Var.E();
                    return;
                }
                return;
            case 10:
                ty4 ty4Var = (ty4) obj3;
                TLObject tLObject4 = (TLObject) obj;
                if (TextUtils.equals(ty4Var.k2, (String) obj2)) {
                    ty4Var.l2 = -1;
                    ty4Var.f2.clear();
                    ty4Var.g2.clear();
                    if (tLObject4 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject4;
                        ef7 s1 = ef7.s1(ty4Var.a);
                        s1.j4(tL_contacts_found.users, false);
                        s1.c4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        ty4Var.Z0(tL_contacts_found.my_results, hashSet);
                        ty4Var.Z0(tL_contacts_found.results, hashSet);
                    }
                    ty4Var.i2.O(true);
                    return;
                }
                return;
            case 11:
                qz4 qz4Var = (qz4) obj3;
                hg9 hg9Var = (hg9) obj2;
                jw5 jw5Var = (jw5) obj;
                w05 w05Var = qz4Var.D2;
                if (w05Var == null) {
                    qz4Var.R();
                    w05Var = new w05(qz4Var.Z0, cyd.l(qz4Var.J0), qz4Var.J0, hl.M(6.0f));
                    qz4Var.D2 = w05Var;
                }
                if (!w05Var.e(hg9Var, hg9Var.getContent(), false, qz4Var.R(), jw5Var)) {
                    jw5Var.c0();
                    return;
                }
                return;
            case 12:
                c cVar = (c) obj3;
                n45 n45Var = (n45) obj;
                if (cVar.Q.get((String) obj2) == n45Var) {
                    n45Var.e = true;
                    ArrayList arrayList = n45Var.f;
                    cVar.B0(n45Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((ngc) obj4).a(n45Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 13:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                ggc ggcVar = (ggc) obj;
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
                    ggcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                ggcVar.a(importedWalletProof, null);
                return;
            case 14:
                ((v65) obj3).f = false;
                ((lk3) obj2).a((String) obj);
                return;
            case 15:
                a75 a75Var = (a75) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                a75Var.getClass();
                t62 t62Var = new t62((ngc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!a75Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        t62Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ft ftVar = new ft(a75Var, tonconnectsession, t62Var, (byte) 21);
                    if (tonconnectsession.closed) {
                        ftVar.a(null);
                        return;
                    } else {
                        a75Var.b.D0(new uf4(a75Var, ftVar, tonconnectsession, (byte) 18));
                        return;
                    }
                }
                t62Var.a("Missing TON Connect session data");
                return;
            case 16:
                ((af2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 17:
                w65 w65Var = (w65) obj2;
                d51 d51Var = (d51) obj;
                if (!((fj3) obj3).canScrollVertically(1)) {
                    w65Var.p = true;
                }
                if (w65Var.p && !w65Var.m && !w65Var.n) {
                    z3 = true;
                }
                d51Var.setEnabled(z3);
                return;
            case 18:
                a75 a75Var2 = (a75) obj3;
                ft ftVar2 = (ft) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = a75Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new rm1(a75Var2, ftVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    ftVar2.a("Wallet is not ready");
                    return;
                }
            case 19:
                a75 a75Var3 = (a75) obj3;
                v65 v65Var = (v65) obj2;
                a75Var3.getClass();
                lk3 lk3Var = new lk3((o65) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = v65Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (v65Var.f) {
                        lk3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    v65Var.f = true;
                    a75Var3.b.D0(new co1(a75Var3, v65Var, lk3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                lk3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 20:
                boolean[] zArr = (boolean[]) obj2;
                l75 l75Var = (l75) obj;
                o75.a.remove((rt) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    e31.c0(xd6.M0(2131742509, null));
                    l75Var.a();
                    return;
                }
                return;
            case 21:
                n75 n75Var = (n75) obj3;
                d51 d51Var2 = (d51) obj2;
                d51 d51Var3 = (d51) obj;
                boolean a = n75Var.a();
                if (!a && !n75Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                d51Var2.setEnabled(z);
                if (!a && !n75Var.d) {
                    z2 = true;
                }
                d51Var3.setEnabled(z2);
                return;
            case 22:
                r75 r75Var = (r75) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                if (tL_error != null) {
                    r75Var.a.b(false);
                    e31.e0(tL_error);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_boolFalse) {
                    r75Var.a.b(false);
                    irb.y(null, 2131743526, e31.b0(r75Var), null);
                    return;
                } else {
                    r75Var.finishFragment();
                    return;
                }
            case 23:
                od5 od5Var = (od5) obj3;
                mc5 mc5Var = (mc5) obj2;
                mc5 mc5Var2 = (mc5) obj;
                ValueAnimator valueAnimator = od5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                mc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new md5(od5Var, mc5Var, (byte) 3)).setDuration(100L).start();
                if (mc5Var2 != null) {
                    mc5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new kc5(mc5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 24:
                re5 re5Var = (re5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                te5 te5Var = re5Var.J;
                jz9 jz9Var = re5Var.f;
                if (re5Var.n) {
                    re5Var.h = null;
                    re5Var.d = arrayList2;
                    re5Var.e = arrayList3;
                    jz9Var.f(arrayList2, null);
                    te5Var.t0(re5Var.I);
                    re5Var.f();
                    if (re5Var.n && !jz9Var.e() && re5Var.b() == 0) {
                        te5Var.s.e(false, true);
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
                    if (cm0.n(o01Var.c, str5) || ((l2dVar = o01Var.d) != null && (cm0.n(l2dVar.c, str5) || cm0.n(o01Var.d.d, str5)))) {
                        arrayList5.add(o01Var);
                    }
                }
                hl.d3(new qi5(cm0Var, arrayList5, (byte) 0));
                return;
            case 26:
                String str6 = (String) obj2;
                jc4 jc4Var = (jc4) obj;
                lp5 lp5Var = ((vo5) obj3).b;
                HashMap hashMap2 = lp5Var.h;
                ?? r2 = lp5Var.i;
                zo5 zo5Var = (zo5) hashMap2.remove(str6);
                if (zo5Var != null) {
                    ArrayList arrayList6 = zo5Var.v;
                    lp5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) zo5Var.x.get(i8);
                        String str8 = (String) zo5Var.y.get(i8);
                        int intValue = ((Integer) zo5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) zo5Var.w.get(i8)).intValue();
                        zo5 zo5Var2 = (zo5) r2.get(str7);
                        if (zo5Var2 == null) {
                            zo5Var2 = new zo5(lp5Var);
                            zo5Var2.a = zo5Var.a;
                            zo5Var2.h = zo5Var.h;
                            zo5Var2.o = zo5Var.o;
                            zo5Var2.p = jc4Var.e();
                            zo5Var2.j = zo5Var.j;
                            zo5Var2.c = zo5Var.c;
                            zo5Var2.d = str7;
                            zo5Var2.i = zo5Var.i;
                            zo5Var2.m = intValue;
                            zo5Var2.g = zo5Var.g;
                            zo5Var2.r = zo5Var.r;
                            zo5Var2.u = new ap5(lp5Var, zo5Var2);
                            zo5Var2.f = str8;
                            zo5Var2.l = zo5Var.l;
                            zo5Var2.n = zo5Var.n;
                            r2.put(str7, zo5Var2);
                            lp5Var.j.add(lp5.j(str7));
                            arrayList7.add(zo5Var2.u);
                        }
                        zo5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        ap5 ap5Var = (ap5) arrayList7.get(i9);
                        zo5 zo5Var3 = ap5Var.c;
                        if (zo5Var3.m == 1) {
                            lp5Var.q.c(ap5Var);
                        } else {
                            dx2 dx2Var = lp5Var.p;
                            boolean z4 = zo5Var3.a;
                            if (!z4) {
                                dx2Var.getClass();
                                ap5Var = new kp3(z4 ? 1 : 0, ap5Var);
                            }
                            ((jp3) dx2Var.b).execute(ap5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((ap5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                bu5 bu5Var = (bu5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!bu5Var.N) {
                    bu5Var.f.setText(tL_langPackString.value);
                    ef7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                hu5 hu5Var = (hu5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (hu5Var.h) {
                    hu5Var.d = arrayList8;
                    hu5Var.e = arrayList9;
                    hu5Var.f();
                    hu5Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public uf4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public uf4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.d = obj;
        this.c = tLObject;
        this.b = obj2;
    }
}
