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
public final class ii4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ii4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, zkc zkcVar) {
        this.a = (byte) 11;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = zkcVar;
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
        e7d e7dVar;
        int i4;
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
                mi4 mi4Var = (mi4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = mi4Var.n1;
                zi4.x0((TLRPC.TL_error) obj2, eVar, new m41(mi4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    xi7.e1().edit().putBoolean("n_0", true).apply();
                    mi4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new vh4(mi4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                ti4 ti4Var = (ti4) obj3;
                ri4 ri4Var = (ri4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    m41.b0(ti4Var.a).t(kh6.M0(2131743467, null), null).j();
                    bm.r(ri4Var);
                    return;
                }
                return;
            case 2:
                dj4 dj4Var = (dj4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                gj4 gj4Var = dj4Var.K;
                int[] iArr3 = gj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!gj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, gj4Var.g(!dj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = dj4Var.V;
                if (i5 != 0 && (i2 = dj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, dj4Var.V, dj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(dj4Var.V, dj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                de deVar = (de) obj2;
                di7 di7Var = (di7) obj;
                FiltersSetupActivity filtersSetupActivity = ((uk4) obj3).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(di7Var);
                ml7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new le7(messagesStorage, di7Var, (byte) 27));
                return;
            case 4:
                zq4 zq4Var = (zq4) obj3;
                zq4Var.q2 = -1;
                e41 I = m41.b0((e) obj2).I(2131624053, kh6.a0(null, null, 2131750616, zq4Var.T1), kh6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                zq4Var.r2 = true;
                zq4Var.dismiss();
                zq4Var.n1.getMessagesController().i2(zq4Var.P1);
                return;
            case 5:
                zq4 zq4Var2 = (zq4) obj3;
                zq4Var2.q2 = zq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new zy3(zq4Var2, (Pair) obj2, (byte) 6));
                return;
            case 6:
                ix4 ix4Var = (ix4) obj3;
                String str2 = (String) obj;
                float f = ix4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj2 instanceof hu6) {
                        hu6 hu6Var = (hu6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ix4Var.c(hu6Var, options);
                        pgb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = ix4Var.c(hu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (hu6Var.T == 0 && hu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = mse.b(c, true);
                                hu6Var.T = iArr2[0];
                                hu6Var.U = iArr2[1];
                            } else {
                                int i6 = hu6Var.T;
                                if (i6 != 0 && (i3 = hu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof pgb) && (file = ((pgb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        pgb.B(options2, min);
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
                bm.f3(new ii4(ix4Var, str2, pair, (byte) 7));
                return;
            case 7:
                ix4 ix4Var2 = (ix4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        ix4.g0.put(str3, bitmap2);
                        HashMap hashMap = ix4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, ix4Var2.S)) {
                        ix4.d(str3);
                        return;
                    }
                    ix4Var2.a = bitmap2;
                    ?? r1 = ix4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        ix4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        ix4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    ix4Var2.h();
                    ix4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                lx4 lx4Var = (lx4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                xi7 xi7Var = (xi7) obj2;
                lx4Var.r = true;
                lx4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    xi7Var.k4(tL_contacts_resolvedPeer.users, false);
                    xi7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    ml7.a0(lx4Var.x.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    lx4Var.E();
                    return;
                }
                return;
            case 9:
                d25 d25Var = (d25) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(d25Var.g2, (String) obj2)) {
                    d25Var.h2 = -1;
                    d25Var.b2.clear();
                    d25Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        xi7 s1 = xi7.s1(d25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        d25Var.T0(tL_contacts_found.my_results, hashSet);
                        d25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    d25Var.e2.O(true);
                    return;
                }
                return;
            case 10:
                c cVar = (c) obj3;
                a85 a85Var = (a85) obj;
                if (cVar.Q.get((String) obj2) == a85Var) {
                    a85Var.e = true;
                    ArrayList arrayList = a85Var.f;
                    cVar.B0(a85Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj4 = arrayList.get(i7);
                        i7++;
                        ((glc) obj4).a(a85Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 11:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                zkc zkcVar = (zkc) obj;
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
                    zkcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                zkcVar.a(importedWalletProof, null);
                return;
            case 12:
                ((ha5) obj3).f = false;
                ((gm3) obj2).a((String) obj);
                return;
            case 13:
                ma5 ma5Var = (ma5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                ma5Var.getClass();
                j82 j82Var = new j82((glc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!ma5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        j82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(ma5Var, tonconnectsession, j82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        ma5Var.b.D0(new ii4(ma5Var, rdVar, tonconnectsession, (byte) 16));
                        return;
                    }
                }
                j82Var.a("Missing TON Connect session data");
                return;
            case 14:
                ((pg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 15:
                ia5 ia5Var = (ia5) obj2;
                l61 l61Var = (l61) obj;
                if (!((bl3) obj3).canScrollVertically(1)) {
                    ia5Var.p = true;
                }
                if (ia5Var.p && !ia5Var.m && !ia5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var.setEnabled(z);
                return;
            case 16:
                ma5 ma5Var2 = (ma5) obj3;
                rd rdVar2 = (rd) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = ma5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new bo1(ma5Var2, rdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 17:
                ma5 ma5Var3 = (ma5) obj3;
                ha5 ha5Var = (ha5) obj2;
                ma5Var3.getClass();
                gm3 gm3Var = new gm3((aa5) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = ha5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (ha5Var.f) {
                        gm3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ha5Var.f = true;
                    ma5Var3.b.D0(new np1(ma5Var3, ha5Var, gm3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                gm3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 18:
                boolean[] zArr = (boolean[]) obj2;
                xa5 xa5Var = (xa5) obj;
                ab5.a.remove((ou) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(kh6.M0(2131742450, null));
                    xa5Var.a();
                    return;
                }
                return;
            case 19:
                za5 za5Var = (za5) obj3;
                l61 l61Var2 = (l61) obj2;
                l61 l61Var3 = (l61) obj;
                boolean a = za5Var.a();
                if (!a && !za5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l61Var2.setEnabled(z2);
                if (!a && !za5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                l61Var3.setEnabled(z3);
                return;
            case 20:
                db5 db5Var = (db5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    db5Var.a.b(false);
                    m41.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    db5Var.a.b(false);
                    kwb.x(null, 2131743467, m41.b0(db5Var), null);
                    return;
                } else {
                    db5Var.finishFragment();
                    return;
                }
            case 21:
                zg5 zg5Var = (zg5) obj3;
                yf5 yf5Var = (yf5) obj2;
                yf5 yf5Var2 = (yf5) obj;
                ValueAnimator valueAnimator = zg5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                yf5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new xg5(zg5Var, yf5Var, (byte) 3)).setDuration(100L).start();
                if (yf5Var2 != null) {
                    yf5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new wf5(yf5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 22:
                ci5 ci5Var = (ci5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ei5 ei5Var = ci5Var.J;
                p3a p3aVar = ci5Var.f;
                if (ci5Var.n) {
                    ci5Var.h = null;
                    ci5Var.d = arrayList2;
                    ci5Var.e = arrayList3;
                    p3aVar.f(arrayList2, null);
                    ei5Var.u0(ci5Var.I);
                    ci5Var.f();
                    if (ci5Var.n && !p3aVar.e() && ci5Var.b() == 0) {
                        ei5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                kn0 kn0Var = (kn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    w11 w11Var = (w11) arrayList4.get(i8);
                    if (kn0.n(w11Var.c, str5) || ((e7dVar = w11Var.d) != null && (kn0.n(e7dVar.c, str5) || kn0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                bm.f3(new ui5(kn0Var, arrayList5, (byte) 4));
                return;
            case 24:
                String str6 = (String) obj2;
                re4 re4Var = (re4) obj;
                vs5 vs5Var = ((fs5) obj3).b;
                HashMap hashMap2 = vs5Var.h;
                ?? r2 = vs5Var.i;
                js5 js5Var = (js5) hashMap2.remove(str6);
                if (js5Var != null) {
                    ArrayList arrayList6 = js5Var.v;
                    vs5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) js5Var.x.get(i9);
                        String str8 = (String) js5Var.y.get(i9);
                        int intValue = ((Integer) js5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) js5Var.w.get(i9)).intValue();
                        js5 js5Var2 = (js5) r2.get(str7);
                        if (js5Var2 == null) {
                            js5Var2 = new js5(vs5Var);
                            js5Var2.a = js5Var.a;
                            js5Var2.h = js5Var.h;
                            js5Var2.o = js5Var.o;
                            js5Var2.p = re4Var.e();
                            js5Var2.j = js5Var.j;
                            js5Var2.c = js5Var.c;
                            js5Var2.d = str7;
                            js5Var2.i = js5Var.i;
                            js5Var2.m = intValue;
                            js5Var2.g = js5Var.g;
                            js5Var2.r = js5Var.r;
                            js5Var2.u = new ks5(vs5Var, js5Var2);
                            js5Var2.f = str8;
                            js5Var2.l = js5Var.l;
                            js5Var2.n = js5Var.n;
                            r2.put(str7, js5Var2);
                            vs5Var.j.add(vs5.j(str7));
                            arrayList7.add(js5Var2.u);
                        }
                        js5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        ks5 ks5Var = (ks5) arrayList7.get(i10);
                        js5 js5Var3 = ks5Var.c;
                        if (js5Var3.m == 1) {
                            vs5Var.q.b(ks5Var);
                        } else {
                            zy2 zy2Var = vs5Var.p;
                            boolean z4 = js5Var3.a;
                            if (!z4) {
                                zy2Var.getClass();
                                ks5Var = new hr3(z4 ? 1 : 0, ks5Var);
                            }
                            ((gr3) zy2Var.b).execute(ks5Var);
                        }
                    }
                    return;
                }
                return;
            case 25:
                ((ks5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 26:
                mx5 mx5Var = (mx5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!mx5Var.N) {
                    mx5Var.f.setText(tL_langPackString.value);
                    xi7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 27:
                tx5 tx5Var = (tx5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (tx5Var.h) {
                    tx5Var.d = arrayList8;
                    tx5Var.e = arrayList9;
                    tx5Var.f();
                    tx5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 28:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((py5) obj3).b2 = true;
                return;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject5 = (TLObject) obj;
                ky5 ky5Var = ((jy5) obj3).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject5 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    py5 py5Var = ky5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject5;
                        TLRPC.ChatFull chatFull = py5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (py5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = py5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        ml7.a0(py5Var.a).y1(py5Var.j1.invitesCount, py5Var.W1);
                    }
                    wg1 wg1Var = py5Var.Z1;
                    if (wg1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = py5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        hh1 hh1Var = wg1Var.a;
                        ArrayList arrayList10 = hh1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = njc.h(hh1Var.getAccountInstance().a).n;
                        i4 = ((e) hh1Var).currentAccount;
                        if (new pa7(i4, tL_channelAdminLogEvent, hh1Var.p0, hh1Var.o0, hh1Var.f, hh1Var.U, true).U >= 0) {
                            hh1Var.O0();
                            int size3 = arrayList10.size() - size2;
                            if (size3 > 0) {
                                hh1Var.E0.N = true;
                                eh1 eh1Var = hh1Var.F;
                                eh1Var.p(eh1Var.h, size3);
                                hh1Var.Y0();
                            }
                            hh1Var.A0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ii4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ii4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
