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
public final class qn4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qn4(h35 h35Var, TLObject tLObject, pq7 pq7Var) {
        this.a = (byte) 8;
        this.c = h35Var;
        this.d = tLObject;
        this.b = pq7Var;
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
        zld zldVar;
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
                un4 un4Var = (un4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = un4Var.q1;
                go4.F0((TLRPC.TL_error) obj2, eVar, new d61(un4Var.U1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    pq7.f1().edit().putBoolean("n_0", true).apply();
                    un4Var.dismiss();
                    eVar.getMessagesController().o3(true, null);
                    eVar.presentFragment(new dn4(un4Var.S1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                ao4 ao4Var = (ao4) obj3;
                zn4 zn4Var = (zn4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    d61.b0(ao4Var.a).t(xo6.M0(2131743325, null), null).j();
                    cn.r(zn4Var);
                    return;
                }
                return;
            case 2:
                ko4 ko4Var = (ko4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                po4 po4Var = ko4Var.N;
                int[] iArr3 = po4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!po4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, po4Var.g(!ko4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = ko4Var.Y;
                if (i5 != 0 && (i2 = ko4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, ko4Var.Y, ko4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(ko4Var.Y, ko4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                ef efVar = (ef) obj2;
                vp7 vp7Var = (vp7) obj;
                FiltersSetupActivity filtersSetupActivity = ((gq4) obj3).e;
                if (efVar != null) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().x4(vp7Var);
                et7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new ar7(messagesStorage, vp7Var, (byte) 8));
                return;
            case 4:
                nw4 nw4Var = (nw4) obj3;
                nw4Var.t2 = -1;
                w51 I = d61.b0((e) obj2).I(2131624068, xo6.a0(null, null, 2131750581, nw4Var.W1), xo6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                nw4Var.u2 = true;
                nw4Var.dismiss();
                nw4Var.q1.getMessagesController().l2(nw4Var.S1);
                return;
            case 5:
                nw4 nw4Var2 = (nw4) obj3;
                nw4Var2.t2 = nw4Var2.q1.getConnectionsManager().sendRequest((TLMethod) obj2, new q34(nw4Var2, (Pair) obj, (byte) 7));
                return;
            case 6:
                e35 e35Var = (e35) obj3;
                String str2 = (String) obj;
                float f = e35Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(cn.q.x / 3.0f, cn.M(330.0f));
                    if (obj2 instanceof a27) {
                        a27 a27Var = (a27) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        e35Var.c(a27Var, options);
                        bsb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = e35Var.c(a27Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (a27Var.T == 0 && a27Var.U == 0 && !c.isRecycled()) {
                                iArr2 = y7f.b(c, true);
                                a27Var.T = iArr2[0];
                                a27Var.U = iArr2[1];
                            } else {
                                int i6 = a27Var.T;
                                if (i6 != 0 && (i3 = a27Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof bsb) && (file = ((bsb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        bsb.B(options2, min);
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
                cn.g3(new qn4(e35Var, str2, pair, (byte) 7));
                return;
            case 7:
                e35 e35Var2 = (e35) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        e35.j0.put(str3, bitmap2);
                        HashMap hashMap = e35.i0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, e35Var2.V)) {
                        e35.d(str3);
                        return;
                    }
                    e35Var2.a = bitmap2;
                    ?? r1 = e35Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        e35Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        e35Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    e35Var2.h();
                    e35Var2.invalidate();
                    return;
                }
                return;
            case 8:
                h35 h35Var = (h35) obj3;
                TLObject tLObject2 = (TLObject) obj;
                pq7 pq7Var = (pq7) obj2;
                h35Var.r = true;
                h35Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    pq7Var.o4(tL_contacts_resolvedPeer.users, false);
                    pq7Var.h4(tL_contacts_resolvedPeer.chats, false);
                    et7.a0(h35Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    h35Var.E();
                    return;
                }
                return;
            case 9:
                ((co1) obj2).n(((o55) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 10:
                g85 g85Var = (g85) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(g85Var.j2, (String) obj2)) {
                    g85Var.k2 = -1;
                    g85Var.e2.clear();
                    g85Var.f2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        pq7 v1 = pq7.v1(g85Var.a);
                        v1.o4(tL_contacts_found.users, false);
                        v1.h4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        g85Var.U0(tL_contacts_found.my_results, hashSet);
                        g85Var.U0(tL_contacts_found.results, hashSet);
                    }
                    g85Var.h2.O(true);
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                re5 re5Var = (re5) obj;
                if (cVar.R.get((String) obj2) == re5Var) {
                    re5Var.e = true;
                    ArrayList arrayList = re5Var.f;
                    cVar.F0(re5Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((kyc) obj4).a(re5Var);
                    }
                    arrayList.clear();
                    cVar.Z();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                dyc dycVar = (dyc) obj;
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
                    dycVar.a(null, str4);
                    return;
                }
                c.V("proof done");
                dycVar.a(importedWalletProof, null);
                return;
            case 13:
                ((ah5) obj3).f = false;
                ((lq3) obj2).a((String) obj);
                return;
            case 14:
                fh5 fh5Var = (fh5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                fh5Var.getClass();
                ga2 ga2Var = new ga2((kyc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!fh5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        ga2Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    se seVar = new se(fh5Var, tonconnectsession, ga2Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        seVar.a(null);
                        return;
                    } else {
                        fh5Var.b.H0(new qn4(fh5Var, seVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                ga2Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((ej2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                bh5 bh5Var = (bh5) obj2;
                f81 f81Var = (f81) obj;
                if (!((gp3) obj3).canScrollVertically(1)) {
                    bh5Var.p = true;
                }
                if (bh5Var.p && !bh5Var.m && !bh5Var.n) {
                    z3 = true;
                }
                f81Var.setEnabled(z3);
                return;
            case 17:
                fh5 fh5Var2 = (fh5) obj3;
                se seVar2 = (se) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = fh5Var2.b;
                String A = cVar2.A();
                byte[] G = cVar2.G();
                if (G != null) {
                    bArr = (byte[]) G.clone();
                }
                byte[] bArr2 = bArr;
                if (A != null && bArr2 != null) {
                    cVar2.H(true, false, false, new qp1(fh5Var2, seVar2, tonconnectsession2, A, bArr2, (byte) 6));
                    return;
                } else {
                    seVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                fh5 fh5Var3 = (fh5) obj3;
                ah5 ah5Var = (ah5) obj2;
                fh5Var3.getClass();
                lq3 lq3Var = new lq3((tg5) obj, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = ah5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (ah5Var.f) {
                        lq3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ah5Var.f = true;
                    fh5Var3.b.H0(new dr1(fh5Var3, ah5Var, lq3Var, tonconnectsession3, (byte) 26));
                    return;
                }
                lq3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                qh5 qh5Var = (qh5) obj;
                th5.a.remove((rv) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    d61.c0(xo6.M0(2131742302, null));
                    qh5Var.a();
                    return;
                }
                return;
            case 20:
                sh5 sh5Var = (sh5) obj3;
                f81 f81Var2 = (f81) obj2;
                f81 f81Var3 = (f81) obj;
                boolean a = sh5Var.a();
                if (!a && !sh5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                f81Var2.setEnabled(z);
                if (!a && !sh5Var.d) {
                    z2 = true;
                }
                f81Var3.setEnabled(z2);
                return;
            case 21:
                xh5 xh5Var = (xh5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    xh5Var.a.b(false);
                    d61.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    xh5Var.a.b(false);
                    xyb.v(null, 2131743325, d61.b0(xh5Var), null);
                    return;
                } else {
                    xh5Var.finishFragment();
                    return;
                }
            case 22:
                zn5 zn5Var = (zn5) obj3;
                ym5 ym5Var = (ym5) obj2;
                ym5 ym5Var2 = (ym5) obj;
                ValueAnimator valueAnimator = zn5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ym5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new xn5(zn5Var, ym5Var, (byte) 3)).setDuration(100L).start();
                if (ym5Var2 != null) {
                    ym5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new wm5(ym5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                cp5 cp5Var = (cp5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ep5 ep5Var = cp5Var.M;
                wda wdaVar = cp5Var.f;
                if (cp5Var.n) {
                    cp5Var.h = null;
                    cp5Var.d = arrayList2;
                    cp5Var.e = arrayList3;
                    wdaVar.f(arrayList2, null);
                    ep5Var.C0(cp5Var.L);
                    cp5Var.f();
                    if (cp5Var.n && !wdaVar.e() && cp5Var.b() == 0) {
                        ep5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                cp0 cp0Var = (cp0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    n31 n31Var = (n31) arrayList4.get(i7);
                    if (cp0.n(n31Var.c, str5) || ((zldVar = n31Var.d) != null && (cp0.n(zldVar.c, str5) || cp0.n(n31Var.d.d, str5)))) {
                        arrayList5.add(n31Var);
                    }
                }
                cn.g3(new ef5(cp0Var, arrayList5, (byte) 12));
                return;
            case 25:
                ((ry5) obj3).a.a((Bitmap) obj2, (ix4) obj);
                return;
            case 26:
                String str6 = (String) obj2;
                yj4 yj4Var = (yj4) obj;
                wz5 wz5Var = ((gz5) obj3).b;
                HashMap hashMap2 = wz5Var.h;
                ?? r2 = wz5Var.i;
                kz5 kz5Var = (kz5) hashMap2.remove(str6);
                if (kz5Var != null) {
                    ArrayList arrayList6 = kz5Var.v;
                    wz5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) kz5Var.x.get(i8);
                        String str8 = (String) kz5Var.y.get(i8);
                        int intValue = ((Integer) kz5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) kz5Var.w.get(i8)).intValue();
                        kz5 kz5Var2 = (kz5) r2.get(str7);
                        if (kz5Var2 == null) {
                            kz5Var2 = new kz5(wz5Var);
                            kz5Var2.a = kz5Var.a;
                            kz5Var2.h = kz5Var.h;
                            kz5Var2.o = kz5Var.o;
                            kz5Var2.p = yj4Var.e();
                            kz5Var2.j = kz5Var.j;
                            kz5Var2.c = kz5Var.c;
                            kz5Var2.d = str7;
                            kz5Var2.i = kz5Var.i;
                            kz5Var2.m = intValue;
                            kz5Var2.g = kz5Var.g;
                            kz5Var2.r = kz5Var.r;
                            kz5Var2.u = new lz5(wz5Var, kz5Var2);
                            kz5Var2.f = str8;
                            kz5Var2.l = kz5Var.l;
                            kz5Var2.n = kz5Var.n;
                            r2.put(str7, kz5Var2);
                            wz5Var.j.add(wz5.j(str7));
                            arrayList7.add(kz5Var2.u);
                        }
                        kz5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        lz5 lz5Var = (lz5) arrayList7.get(i9);
                        kz5 kz5Var3 = lz5Var.c;
                        if (kz5Var3.m == 1) {
                            wz5Var.q.b(lz5Var);
                        } else {
                            q13 q13Var = wz5Var.p;
                            boolean z4 = kz5Var3.a;
                            if (!z4) {
                                q13Var.getClass();
                                lz5Var = new tv3(z4 ? 1 : 0, lz5Var);
                            }
                            ((sv3) q13Var.b).execute(lz5Var);
                        }
                    }
                    return;
                }
                return;
            case 27:
                ((lz5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 28:
                w46 w46Var = (w46) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!w46Var.Q) {
                    w46Var.f.setText(tL_langPackString.value);
                    pq7.f1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            default:
                d56 d56Var = (d56) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (d56Var.h) {
                    d56Var.d = arrayList8;
                    d56Var.e = arrayList9;
                    d56Var.f();
                    d56Var.n.r.e(false, true);
                    return;
                }
                return;
        }
    }

    public qn4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public qn4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, dyc dycVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = dycVar;
    }
}
