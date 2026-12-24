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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class ui4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ui4(gy4 gy4Var, TLObject tLObject, pk7 pk7Var) {
        this.a = (byte) 8;
        this.c = gy4Var;
        this.d = tLObject;
        this.b = pk7Var;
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
        icd icdVar;
        byte b = this.a;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        int i4 = 0;
        r8 = false;
        boolean z2 = false;
        r8 = false;
        r8 = false;
        boolean z3 = false;
        Object obj = this.d;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                yi4 yi4Var = (yi4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = yi4Var.n1;
                kj4.y0((TLRPC.TL_error) obj2, eVar, new j41(yi4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    pk7.e1().edit().putBoolean("n_0", true).apply();
                    yi4Var.dismiss();
                    eVar.getMessagesController().m3(true, null);
                    eVar.presentFragment(new hi4(yi4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                ej4 ej4Var = (ej4) obj3;
                dj4 dj4Var = (dj4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    j41.b0(ej4Var.a).t(wi6.M0(2131743356, null), null).j();
                    bm.r(dj4Var);
                    return;
                }
                return;
            case 2:
                oj4 oj4Var = (oj4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                rj4 rj4Var = oj4Var.K;
                int[] iArr3 = rj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!rj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, rj4Var.g(!oj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = oj4Var.V;
                if (i5 != 0 && (i2 = oj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, oj4Var.V, oj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(oj4Var.V, oj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                de deVar = (de) obj2;
                vj7 vj7Var = (vj7) obj;
                FiltersSetupActivity filtersSetupActivity = ((fl4) obj3).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().v4(vj7Var);
                en7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new uf7(messagesStorage, vj7Var, (byte) 29));
                return;
            case 4:
                mr4 mr4Var = (mr4) obj3;
                mr4Var.q2 = -1;
                b41 I = j41.b0((e) obj2).I(2131624054, wi6.a0(null, null, 2131750614, mr4Var.T1), wi6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                mr4Var.r2 = true;
                mr4Var.dismiss();
                mr4Var.n1.getMessagesController().k2(mr4Var.P1);
                return;
            case 5:
                mr4 mr4Var2 = (mr4) obj3;
                mr4Var2.q2 = mr4Var2.n1.getConnectionsManager().sendRequest((TLMethod) obj2, new oz3(mr4Var2, (Pair) obj, (byte) 7));
                return;
            case 6:
                dy4 dy4Var = (dy4) obj3;
                String str2 = (String) obj;
                float f = dy4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj2 instanceof xv6) {
                        xv6 xv6Var = (xv6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        dy4Var.c(xv6Var, options);
                        hkb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = dy4Var.c(xv6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (xv6Var.T == 0 && xv6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = sxe.b(c, true);
                                xv6Var.T = iArr2[0];
                                xv6Var.U = iArr2[1];
                            } else {
                                int i6 = xv6Var.T;
                                if (i6 != 0 && (i3 = xv6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof hkb) && (file = ((hkb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        hkb.B(options2, min);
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
                bm.g3(new ui4(dy4Var, str2, pair, (byte) 7));
                return;
            case 7:
                dy4 dy4Var2 = (dy4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        dy4.g0.put(str3, bitmap2);
                        HashMap hashMap = dy4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, dy4Var2.S)) {
                        dy4.d(str3);
                        return;
                    }
                    dy4Var2.a = bitmap2;
                    ?? r1 = dy4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        dy4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        dy4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    dy4Var2.h();
                    dy4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                gy4 gy4Var = (gy4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                pk7 pk7Var = (pk7) obj2;
                gy4Var.r = true;
                gy4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    pk7Var.m4(tL_contacts_resolvedPeer.users, false);
                    pk7Var.f4(tL_contacts_resolvedPeer.chats, false);
                    en7.a0(gy4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    gy4Var.E();
                    return;
                }
                return;
            case 9:
                ((fm1) obj2).l(((n05) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 10:
                e35 e35Var = (e35) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(e35Var.g2, (String) obj2)) {
                    e35Var.h2 = -1;
                    e35Var.b2.clear();
                    e35Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        pk7 u1 = pk7.u1(e35Var.a);
                        u1.m4(tL_contacts_found.users, false);
                        u1.f4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        e35Var.U0(tL_contacts_found.my_results, hashSet);
                        e35Var.U0(tL_contacts_found.results, hashSet);
                    }
                    e35Var.e2.O(true);
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                c95 c95Var = (c95) obj;
                if (cVar.R.get((String) obj2) == c95Var) {
                    c95Var.e = true;
                    ArrayList arrayList = c95Var.f;
                    cVar.F0(c95Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((cqc) obj4).a(c95Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                vpc vpcVar = (vpc) obj;
                if (importedWalletProof == null) {
                    StringBuilder sb = new StringBuilder("failed to prove: ");
                    String str4 = "PROOF_ERROR";
                    if (exc == null || exc.getMessage() == null) {
                        str = "PROOF_ERROR";
                    } else {
                        str = exc.getMessage();
                    }
                    sb.append(str);
                    c.p(sb.toString(), exc);
                    if (exc != null && exc.getMessage() != null) {
                        str4 = exc.getMessage();
                    }
                    vpcVar.a(null, str4);
                    return;
                }
                c.V("proof done");
                vpcVar.a(importedWalletProof, null);
                return;
            case 13:
                ((kb5) obj3).f = false;
                ((zh3) obj2).a((String) obj);
                return;
            case 14:
                pb5 pb5Var = (pb5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                pb5Var.getClass();
                b82 b82Var = new b82((cqc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!pb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        b82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(pb5Var, tonconnectsession, b82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        pb5Var.b.H0(new ui4(pb5Var, rdVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                b82Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((xg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                lb5 lb5Var = (lb5) obj2;
                l61 l61Var = (l61) obj;
                if (!((nl3) obj3).canScrollVertically(1)) {
                    lb5Var.p = true;
                }
                if (lb5Var.p && !lb5Var.m && !lb5Var.n) {
                    z3 = true;
                }
                l61Var.setEnabled(z3);
                return;
            case 17:
                pb5 pb5Var2 = (pb5) obj3;
                rd rdVar2 = (rd) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = pb5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                if (G != null) {
                    bArr = (byte[]) G.clone();
                }
                byte[] bArr2 = bArr;
                if (A != null && bArr2 != null) {
                    cVar2.H(true, false, false, new tn1(pb5Var2, rdVar2, tonconnectsession2, A, bArr2, (byte) 6));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                pb5 pb5Var3 = (pb5) obj3;
                kb5 kb5Var = (kb5) obj2;
                pb5Var3.getClass();
                zh3 zh3Var = new zh3((db5) obj, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = kb5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (kb5Var.f) {
                        zh3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    kb5Var.f = true;
                    pb5Var3.b.H0(new hp1(pb5Var3, kb5Var, zh3Var, tonconnectsession3, (byte) 26));
                    return;
                }
                zh3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                ac5 ac5Var = (ac5) obj;
                dc5.a.remove((pu) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    j41.c0(wi6.M0(2131742333, null));
                    ac5Var.a();
                    return;
                }
                return;
            case 20:
                cc5 cc5Var = (cc5) obj3;
                l61 l61Var2 = (l61) obj2;
                l61 l61Var3 = (l61) obj;
                boolean a = cc5Var.a();
                if (!a && !cc5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var2.setEnabled(z);
                if (!a && !cc5Var.d) {
                    z2 = true;
                }
                l61Var3.setEnabled(z2);
                return;
            case 21:
                gc5 gc5Var = (gc5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    gc5Var.a.b(false);
                    j41.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    gc5Var.a.b(false);
                    m0c.x(null, 2131743356, j41.b0(gc5Var), null);
                    return;
                } else {
                    gc5Var.finishFragment();
                    return;
                }
            case 22:
                ki5 ki5Var = (ki5) obj3;
                jh5 jh5Var = (jh5) obj2;
                jh5 jh5Var2 = (jh5) obj;
                ValueAnimator valueAnimator = ki5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                jh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ii5(ki5Var, jh5Var, (byte) 3)).setDuration(100L).start();
                if (jh5Var2 != null) {
                    jh5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new hh5(jh5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                nj5 nj5Var = (nj5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                pj5 pj5Var = nj5Var.J;
                m6a m6aVar = nj5Var.f;
                if (nj5Var.n) {
                    nj5Var.h = null;
                    nj5Var.d = arrayList2;
                    nj5Var.e = arrayList3;
                    m6aVar.f(arrayList2, null);
                    pj5Var.v0(nj5Var.I);
                    nj5Var.f();
                    if (nj5Var.n && !m6aVar.e() && nj5Var.b() == 0) {
                        pj5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                jn0 jn0Var = (jn0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    t11 t11Var = (t11) arrayList4.get(i7);
                    if (jn0.n(t11Var.c, str5) || ((icdVar = t11Var.d) != null && (jn0.n(icdVar.c, str5) || jn0.n(t11Var.d.d, str5)))) {
                        arrayList5.add(t11Var);
                    }
                }
                bm.g3(new ek5(jn0Var, arrayList5, (byte) 4));
                return;
            case 25:
                String str6 = (String) obj2;
                ef4 ef4Var = (ef4) obj;
                fu5 fu5Var = ((pt5) obj3).b;
                HashMap hashMap2 = fu5Var.h;
                ?? r2 = fu5Var.i;
                tt5 tt5Var = (tt5) hashMap2.remove(str6);
                if (tt5Var != null) {
                    ArrayList arrayList6 = tt5Var.v;
                    fu5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) tt5Var.x.get(i8);
                        String str8 = (String) tt5Var.y.get(i8);
                        int intValue = ((Integer) tt5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) tt5Var.w.get(i8)).intValue();
                        tt5 tt5Var2 = (tt5) r2.get(str7);
                        if (tt5Var2 == null) {
                            tt5Var2 = new tt5(fu5Var);
                            tt5Var2.a = tt5Var.a;
                            tt5Var2.h = tt5Var.h;
                            tt5Var2.o = tt5Var.o;
                            tt5Var2.p = ef4Var.e();
                            tt5Var2.j = tt5Var.j;
                            tt5Var2.c = tt5Var.c;
                            tt5Var2.d = str7;
                            tt5Var2.i = tt5Var.i;
                            tt5Var2.m = intValue;
                            tt5Var2.g = tt5Var.g;
                            tt5Var2.r = tt5Var.r;
                            tt5Var2.u = new ut5(fu5Var, tt5Var2);
                            tt5Var2.f = str8;
                            tt5Var2.l = tt5Var.l;
                            tt5Var2.n = tt5Var.n;
                            r2.put(str7, tt5Var2);
                            fu5Var.j.add(fu5.j(str7));
                            arrayList7.add(tt5Var2.u);
                        }
                        tt5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        ut5 ut5Var = (ut5) arrayList7.get(i9);
                        tt5 tt5Var3 = ut5Var.c;
                        if (tt5Var3.m == 1) {
                            fu5Var.q.b(ut5Var);
                        } else {
                            gz2 gz2Var = fu5Var.p;
                            boolean z4 = tt5Var3.a;
                            if (!z4) {
                                gz2Var.getClass();
                                ut5Var = new as3(z4 ? 1 : 0, ut5Var);
                            }
                            ((zr3) gz2Var.b).execute(ut5Var);
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((ut5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 27:
                wy5 wy5Var = (wy5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!wy5Var.N) {
                    wy5Var.f.setText(tL_langPackString.value);
                    pk7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 28:
                dz5 dz5Var = (dz5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (dz5Var.h) {
                    dz5Var.d = arrayList8;
                    dz5Var.e = arrayList9;
                    dz5Var.f();
                    dz5Var.n.r.e(false, true);
                    return;
                }
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((a06) obj3).b2 = true;
                return;
        }
    }

    public ui4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ui4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, vpc vpcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = vpcVar;
    }
}
