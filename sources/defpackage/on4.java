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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class on4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public on4(f35 f35Var, TLObject tLObject, cq7 cq7Var) {
        this.a = (byte) 8;
        this.c = f35Var;
        this.d = tLObject;
        this.b = cq7Var;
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
        qkd qkdVar;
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
                sn4 sn4Var = (sn4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = sn4Var.q1;
                eo4.F0((TLRPC.TL_error) obj2, eVar, new b61(sn4Var.U1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    cq7.g1().edit().putBoolean("n_0", true).apply();
                    sn4Var.dismiss();
                    eVar.getMessagesController().p3(true, null);
                    eVar.presentFragment(new bn4(sn4Var.S1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                yn4 yn4Var = (yn4) obj3;
                xn4 xn4Var = (xn4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    b61.b0(yn4Var.a).t(uo6.M0(2131743328, null), null).j();
                    cn.r(xn4Var);
                    return;
                }
                return;
            case 2:
                io4 io4Var = (io4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                no4 no4Var = io4Var.N;
                int[] iArr3 = no4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!no4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, no4Var.g(!io4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = io4Var.Y;
                if (i5 != 0 && (i2 = io4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, io4Var.Y, io4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(io4Var.Y, io4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                ef efVar = (ef) obj2;
                ip7 ip7Var = (ip7) obj;
                FiltersSetupActivity filtersSetupActivity = ((eq4) obj3).e;
                if (efVar != null) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().y4(ip7Var);
                qs7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new wq7(messagesStorage, ip7Var, (byte) 7));
                return;
            case 4:
                lw4 lw4Var = (lw4) obj3;
                lw4Var.t2 = -1;
                u51 I = b61.b0((e) obj2).I(2131624068, uo6.a0(null, null, 2131750581, lw4Var.W1), uo6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                lw4Var.u2 = true;
                lw4Var.dismiss();
                lw4Var.q1.getMessagesController().m2(lw4Var.S1);
                return;
            case 5:
                lw4 lw4Var2 = (lw4) obj3;
                lw4Var2.t2 = lw4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new o34(lw4Var2, (Pair) obj, (byte) 7));
                return;
            case 6:
                c35 c35Var = (c35) obj3;
                String str2 = (String) obj;
                float f = c35Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(cn.q.x / 3.0f, cn.M(330.0f));
                    if (obj2 instanceof l17) {
                        l17 l17Var = (l17) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        c35Var.c(l17Var, options);
                        crb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = c35Var.c(l17Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (l17Var.T == 0 && l17Var.U == 0 && !c.isRecycled()) {
                                iArr2 = t6f.b(c, true);
                                l17Var.T = iArr2[0];
                                l17Var.U = iArr2[1];
                            } else {
                                int i6 = l17Var.T;
                                if (i6 != 0 && (i3 = l17Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof crb) && (file = ((crb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        crb.B(options2, min);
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
                cn.g3(new on4(c35Var, str2, pair, (byte) 7));
                return;
            case 7:
                c35 c35Var2 = (c35) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        c35.j0.put(str3, bitmap2);
                        HashMap hashMap = c35.i0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, c35Var2.V)) {
                        c35.d(str3);
                        return;
                    }
                    c35Var2.a = bitmap2;
                    ?? r1 = c35Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        c35Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        c35Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    c35Var2.h();
                    c35Var2.invalidate();
                    return;
                }
                return;
            case 8:
                f35 f35Var = (f35) obj3;
                TLObject tLObject2 = (TLObject) obj;
                cq7 cq7Var = (cq7) obj2;
                f35Var.r = true;
                f35Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    cq7Var.p4(tL_contacts_resolvedPeer.users, false);
                    cq7Var.i4(tL_contacts_resolvedPeer.chats, false);
                    qs7.a0(f35Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    f35Var.E();
                    return;
                }
                return;
            case 9:
                ((ao1) obj2).n(((m55) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 10:
                e85 e85Var = (e85) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(e85Var.j2, (String) obj2)) {
                    e85Var.k2 = -1;
                    e85Var.e2.clear();
                    e85Var.f2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        cq7 w1 = cq7.w1(e85Var.a);
                        w1.p4(tL_contacts_found.users, false);
                        w1.i4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        e85Var.U0(tL_contacts_found.my_results, hashSet);
                        e85Var.U0(tL_contacts_found.results, hashSet);
                    }
                    e85Var.h2.O(true);
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                ne5 ne5Var = (ne5) obj;
                if (cVar.R.get((String) obj2) == ne5Var) {
                    ne5Var.e = true;
                    ArrayList arrayList = ne5Var.f;
                    cVar.F0(ne5Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((cxc) obj4).a(ne5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                vwc vwcVar = (vwc) obj;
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
                    vwcVar.a(null, str4);
                    return;
                }
                c.V("proof done");
                vwcVar.a(importedWalletProof, null);
                return;
            case 13:
                ((wg5) obj3).f = false;
                ((jq3) obj2).a((String) obj);
                return;
            case 14:
                bh5 bh5Var = (bh5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                bh5Var.getClass();
                ea2 ea2Var = new ea2((cxc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!bh5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        ea2Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    se seVar = new se(bh5Var, tonconnectsession, ea2Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        seVar.a(null);
                        return;
                    } else {
                        bh5Var.b.H0(new on4(bh5Var, seVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                ea2Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((cj2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                xg5 xg5Var = (xg5) obj2;
                d81 d81Var = (d81) obj;
                if (!((ep3) obj3).canScrollVertically(1)) {
                    xg5Var.p = true;
                }
                if (xg5Var.p && !xg5Var.m && !xg5Var.n) {
                    z3 = true;
                }
                d81Var.setEnabled(z3);
                return;
            case 17:
                bh5 bh5Var2 = (bh5) obj3;
                se seVar2 = (se) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = bh5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                if (G != null) {
                    bArr = (byte[]) G.clone();
                }
                byte[] bArr2 = bArr;
                if (A != null && bArr2 != null) {
                    cVar2.H(true, false, false, new op1(bh5Var2, seVar2, tonconnectsession2, A, bArr2, (byte) 6));
                    return;
                } else {
                    seVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                bh5 bh5Var3 = (bh5) obj3;
                wg5 wg5Var = (wg5) obj2;
                bh5Var3.getClass();
                jq3 jq3Var = new jq3((pg5) obj, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = wg5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (wg5Var.f) {
                        jq3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    wg5Var.f = true;
                    bh5Var3.b.H0(new br1(bh5Var3, wg5Var, jq3Var, tonconnectsession3, (byte) 26));
                    return;
                }
                jq3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                mh5 mh5Var = (mh5) obj;
                ph5.a.remove((rv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    b61.c0(uo6.M0(2131742305, null));
                    mh5Var.a();
                    return;
                }
                return;
            case 20:
                oh5 oh5Var = (oh5) obj3;
                d81 d81Var2 = (d81) obj2;
                d81 d81Var3 = (d81) obj;
                boolean a = oh5Var.a();
                if (!a && !oh5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                d81Var2.setEnabled(z);
                if (!a && !oh5Var.d) {
                    z2 = true;
                }
                d81Var3.setEnabled(z2);
                return;
            case 21:
                th5 th5Var = (th5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    th5Var.a.b(false);
                    b61.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    th5Var.a.b(false);
                    bxb.v(null, 2131743328, b61.b0(th5Var), null);
                    return;
                } else {
                    th5Var.finishFragment();
                    return;
                }
            case 22:
                vn5 vn5Var = (vn5) obj3;
                um5 um5Var = (um5) obj2;
                um5 um5Var2 = (um5) obj;
                ValueAnimator valueAnimator = vn5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                um5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new tn5(vn5Var, um5Var, (byte) 3)).setDuration(100L).start();
                if (um5Var2 != null) {
                    um5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new sm5(um5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                yo5 yo5Var = (yo5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ap5 ap5Var = yo5Var.M;
                wca wcaVar = yo5Var.f;
                if (yo5Var.n) {
                    yo5Var.h = null;
                    yo5Var.d = arrayList2;
                    yo5Var.e = arrayList3;
                    wcaVar.f(arrayList2, null);
                    ap5Var.C0(yo5Var.L);
                    yo5Var.f();
                    if (yo5Var.n && !wcaVar.e() && yo5Var.b() == 0) {
                        ap5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                bp0 bp0Var = (bp0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    l31 l31Var = (l31) arrayList4.get(i7);
                    if (bp0.n(l31Var.c, str5) || ((qkdVar = l31Var.d) != null && (bp0.n(qkdVar.c, str5) || bp0.n(l31Var.d.d, str5)))) {
                        arrayList5.add(l31Var);
                    }
                }
                cn.g3(new af5(bp0Var, arrayList5, (byte) 12));
                return;
            case 25:
                ((ny5) obj3).a.a((Bitmap) obj2, (gx4) obj);
                return;
            case 26:
                String str6 = (String) obj2;
                wj4 wj4Var = (wj4) obj;
                sz5 sz5Var = ((cz5) obj3).b;
                HashMap hashMap2 = sz5Var.h;
                ?? r2 = sz5Var.i;
                gz5 gz5Var = (gz5) hashMap2.remove(str6);
                if (gz5Var != null) {
                    ArrayList arrayList6 = gz5Var.v;
                    sz5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) gz5Var.x.get(i8);
                        String str8 = (String) gz5Var.y.get(i8);
                        int intValue = ((Integer) gz5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) gz5Var.w.get(i8)).intValue();
                        gz5 gz5Var2 = (gz5) r2.get(str7);
                        if (gz5Var2 == null) {
                            gz5Var2 = new gz5(sz5Var);
                            gz5Var2.a = gz5Var.a;
                            gz5Var2.h = gz5Var.h;
                            gz5Var2.o = gz5Var.o;
                            gz5Var2.p = wj4Var.e();
                            gz5Var2.j = gz5Var.j;
                            gz5Var2.c = gz5Var.c;
                            gz5Var2.d = str7;
                            gz5Var2.i = gz5Var.i;
                            gz5Var2.m = intValue;
                            gz5Var2.g = gz5Var.g;
                            gz5Var2.r = gz5Var.r;
                            gz5Var2.u = new hz5(sz5Var, gz5Var2);
                            gz5Var2.f = str8;
                            gz5Var2.l = gz5Var.l;
                            gz5Var2.n = gz5Var.n;
                            r2.put(str7, gz5Var2);
                            sz5Var.j.add(sz5.j(str7));
                            arrayList7.add(gz5Var2.u);
                        }
                        gz5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        hz5 hz5Var = (hz5) arrayList7.get(i9);
                        gz5 gz5Var3 = hz5Var.c;
                        if (gz5Var3.m == 1) {
                            sz5Var.q.b(hz5Var);
                        } else {
                            o13 o13Var = sz5Var.p;
                            boolean z4 = gz5Var3.a;
                            if (!z4) {
                                o13Var.getClass();
                                hz5Var = new rv3(z4 ? 1 : 0, hz5Var);
                            }
                            ((qv3) o13Var.b).execute(hz5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((hz5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                t46 t46Var = (t46) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!t46Var.Q) {
                    t46Var.f.setText(tL_langPackString.value);
                    cq7.g1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                a56 a56Var = (a56) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (a56Var.h) {
                    a56Var.d = arrayList8;
                    a56Var.e = arrayList9;
                    a56Var.f();
                    a56Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public on4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public on4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, vwc vwcVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = vwcVar;
    }
}
