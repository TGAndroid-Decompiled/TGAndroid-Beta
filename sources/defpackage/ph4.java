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
public final class ph4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ph4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, jic jicVar) {
        this.a = (byte) 12;
        this.c = importedWalletProof;
        this.b = exc;
        this.d = jicVar;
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
        o4d o4dVar;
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
                th4 th4Var = (th4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = th4Var.n1;
                hi4.x0((TLRPC.TL_error) obj2, eVar, new b41(th4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    zg7.e1().edit().putBoolean("n_0", true).apply();
                    th4Var.dismiss();
                    eVar.getMessagesController().j3(true, null);
                    eVar.presentFragment(new dh4(th4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                bi4 bi4Var = (bi4) obj3;
                zh4 zh4Var = (zh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    b41.b0(bi4Var.a).t(pf6.M0(2131743520, null), null).j();
                    ol.r(zh4Var);
                    return;
                }
                return;
            case 2:
                mi4 mi4Var = (mi4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                pi4 pi4Var = mi4Var.K;
                int[] iArr3 = pi4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!pi4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, pi4Var.g(!mi4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i4 = mi4Var.V;
                if (i4 != 0 && (i2 = mi4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i2) << 2);
                    GLES20.glReadPixels(0, 0, mi4Var.V, mi4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(mi4Var.V, mi4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 3:
                pd pdVar = (pd) obj2;
                fg7 fg7Var = (fg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((dk4) obj3).e;
                if (pdVar != null) {
                    try {
                        pdVar.dismiss();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().r4(fg7Var);
                pj7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.c(new wc7(messagesStorage, fg7Var, (byte) 20));
                return;
            case 4:
                iq4 iq4Var = (iq4) obj3;
                iq4Var.q2 = -1;
                t31 I = b41.b0((e) obj2).I(2131624052, pf6.a0(null, null, 2131750615, iq4Var.T1), pf6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                iq4Var.r2 = true;
                iq4Var.dismiss();
                iq4Var.n1.getMessagesController().i2(iq4Var.P1);
                return;
            case 5:
                iq4 iq4Var2 = (iq4) obj3;
                iq4Var2.q2 = iq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new py3(iq4Var2, (Pair) obj2, (byte) 6));
                return;
            case 6:
                ow4 ow4Var = (ow4) obj3;
                String str2 = (String) obj;
                float f = ow4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(ol.q.x / 3.0f, ol.M(330.0f));
                    if (obj2 instanceof ls6) {
                        ls6 ls6Var = (ls6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ow4Var.c(ls6Var, options);
                        wdb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = ow4Var.c(ls6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ls6Var.T == 0 && ls6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = zpe.b(c, true);
                                ls6Var.T = iArr2[0];
                                ls6Var.U = iArr2[1];
                            } else {
                                int i5 = ls6Var.T;
                                if (i5 != 0 && (i3 = ls6Var.U) != 0) {
                                    iArr2 = new int[]{i5, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof wdb) && (file = ((wdb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        wdb.B(options2, min);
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
                ol.d3(new ph4(ow4Var, str2, pair, (byte) 7));
                return;
            case 7:
                ow4 ow4Var2 = (ow4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        ow4.g0.put(str3, bitmap2);
                        HashMap hashMap = ow4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, ow4Var2.S)) {
                        ow4.d(str3);
                        return;
                    }
                    ow4Var2.a = bitmap2;
                    ?? r1 = ow4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        ow4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        ow4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    ow4Var2.h();
                    ow4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                rw4 rw4Var = (rw4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                zg7 zg7Var = (zg7) obj2;
                rw4Var.r = true;
                rw4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    zg7Var.i4(tL_contacts_resolvedPeer.users, false);
                    zg7Var.b4(tL_contacts_resolvedPeer.chats, false);
                    pj7.a0(rw4Var.x.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    rw4Var.E();
                    return;
                }
                return;
            case 9:
                k05 k05Var = (k05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(k05Var.g2, (String) obj2)) {
                    k05Var.h2 = -1;
                    k05Var.b2.clear();
                    k05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        zg7 s1 = zg7.s1(k05Var.a);
                        s1.i4(tL_contacts_found.users, false);
                        s1.b4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        k05Var.T0(tL_contacts_found.my_results, hashSet);
                        k05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    k05Var.e2.O(true);
                    return;
                }
                return;
            case 10:
                h15 h15Var = (h15) obj3;
                bi9 bi9Var = (bi9) obj2;
                cy5 cy5Var = (cy5) obj;
                n25 n25Var = h15Var.z2;
                if (n25Var == null) {
                    h15Var.N();
                    n25Var = new n25(h15Var.X0, i0e.l(h15Var.H0), h15Var.H0, ol.M(6.0f));
                    h15Var.z2 = n25Var;
                }
                if (!n25Var.f(bi9Var, bi9Var.getContent(), false, h15Var.N(), cy5Var)) {
                    cy5Var.c0();
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                f65 f65Var = (f65) obj;
                if (cVar.Q.get((String) obj2) == f65Var) {
                    f65Var.e = true;
                    ArrayList arrayList = f65Var.f;
                    cVar.B0(f65Var);
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj4 = arrayList.get(i6);
                        i6++;
                        ((qic) obj4).a(f65Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 12:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                jic jicVar = (jic) obj;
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
                    jicVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                jicVar.a(importedWalletProof, null);
                return;
            case 13:
                ((n85) obj3).f = false;
                ((wl3) obj2).a((String) obj);
                return;
            case 14:
                s85 s85Var = (s85) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                s85Var.getClass();
                a82 a82Var = new a82((qic) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!s85Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        a82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    st stVar = new st(s85Var, tonconnectsession, a82Var, (byte) 21);
                    if (tonconnectsession.closed) {
                        stVar.a(null);
                        return;
                    } else {
                        s85Var.b.D0(new ph4(s85Var, stVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                a82Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((gg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                o85 o85Var = (o85) obj2;
                a61 a61Var = (a61) obj;
                if (!((rk3) obj3).canScrollVertically(1)) {
                    o85Var.p = true;
                }
                if (o85Var.p && !o85Var.m && !o85Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                a61Var.setEnabled(z);
                return;
            case 17:
                s85 s85Var2 = (s85) obj3;
                st stVar2 = (st) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = s85Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new qn1(s85Var2, stVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    stVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                s85 s85Var3 = (s85) obj3;
                n85 n85Var = (n85) obj2;
                s85Var3.getClass();
                wl3 wl3Var = new wl3((g85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = n85Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (n85Var.f) {
                        wl3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    n85Var.f = true;
                    s85Var3.b.D0(new cp1(s85Var3, n85Var, wl3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                wl3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                d95 d95Var = (d95) obj;
                g95.a.remove((du) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    b41.c0(pf6.M0(2131742503, null));
                    d95Var.a();
                    return;
                }
                return;
            case 20:
                f95 f95Var = (f95) obj3;
                a61 a61Var2 = (a61) obj2;
                a61 a61Var3 = (a61) obj;
                boolean a = f95Var.a();
                if (!a && !f95Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a61Var2.setEnabled(z2);
                if (!a && !f95Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a61Var3.setEnabled(z3);
                return;
            case 21:
                j95 j95Var = (j95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    j95Var.a.b(false);
                    b41.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    j95Var.a.b(false);
                    utb.x(null, 2131743520, b41.b0(j95Var), null);
                    return;
                } else {
                    j95Var.finishFragment();
                    return;
                }
            case 22:
                hf5 hf5Var = (hf5) obj3;
                fe5 fe5Var = (fe5) obj2;
                fe5 fe5Var2 = (fe5) obj;
                ValueAnimator valueAnimator = hf5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                fe5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ff5(hf5Var, fe5Var, (byte) 3)).setDuration(100L).start();
                if (fe5Var2 != null) {
                    fe5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new de5(fe5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                kg5 kg5Var = (kg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                mg5 mg5Var = kg5Var.J;
                c1a c1aVar = kg5Var.f;
                if (kg5Var.n) {
                    kg5Var.h = null;
                    kg5Var.d = arrayList2;
                    kg5Var.e = arrayList3;
                    c1aVar.f(arrayList2, null);
                    mg5Var.u0(kg5Var.I);
                    kg5Var.f();
                    if (kg5Var.n && !c1aVar.e() && kg5Var.b() == 0) {
                        mg5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                zm0 zm0Var = (zm0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    l11 l11Var = (l11) arrayList4.get(i7);
                    if (zm0.n(l11Var.c, str5) || ((o4dVar = l11Var.d) != null && (zm0.n(o4dVar.c, str5) || zm0.n(l11Var.d.d, str5)))) {
                        arrayList5.add(l11Var);
                    }
                }
                ol.d3(new ji4(zm0Var, arrayList5, (byte) 29));
                return;
            case 25:
                String str6 = (String) obj2;
                ae4 ae4Var = (ae4) obj;
                cr5 cr5Var = ((mq5) obj3).b;
                HashMap hashMap2 = cr5Var.h;
                ?? r2 = cr5Var.i;
                qq5 qq5Var = (qq5) hashMap2.remove(str6);
                if (qq5Var != null) {
                    ArrayList arrayList6 = qq5Var.v;
                    cr5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) qq5Var.x.get(i8);
                        String str8 = (String) qq5Var.y.get(i8);
                        int intValue = ((Integer) qq5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) qq5Var.w.get(i8)).intValue();
                        qq5 qq5Var2 = (qq5) r2.get(str7);
                        if (qq5Var2 == null) {
                            qq5Var2 = new qq5(cr5Var);
                            qq5Var2.a = qq5Var.a;
                            qq5Var2.h = qq5Var.h;
                            qq5Var2.o = qq5Var.o;
                            qq5Var2.p = ae4Var.e();
                            qq5Var2.j = qq5Var.j;
                            qq5Var2.c = qq5Var.c;
                            qq5Var2.d = str7;
                            qq5Var2.i = qq5Var.i;
                            qq5Var2.m = intValue;
                            qq5Var2.g = qq5Var.g;
                            qq5Var2.r = qq5Var.r;
                            qq5Var2.u = new rq5(cr5Var, qq5Var2);
                            qq5Var2.f = str8;
                            qq5Var2.l = qq5Var.l;
                            qq5Var2.n = qq5Var.n;
                            r2.put(str7, qq5Var2);
                            cr5Var.j.add(cr5.j(str7));
                            arrayList7.add(qq5Var2.u);
                        }
                        qq5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        rq5 rq5Var = (rq5) arrayList7.get(i9);
                        qq5 qq5Var3 = rq5Var.c;
                        if (qq5Var3.m == 1) {
                            cr5Var.q.c(rq5Var);
                        } else {
                            py2 py2Var = cr5Var.p;
                            boolean z4 = qq5Var3.a;
                            if (!z4) {
                                py2Var.getClass();
                                rq5Var = new yq3(z4 ? 1 : 0, rq5Var);
                            }
                            ((xq3) py2Var.b).execute(rq5Var);
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((rq5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 27:
                tv5 tv5Var = (tv5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!tv5Var.N) {
                    tv5Var.f.setText(tL_langPackString.value);
                    zg7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 28:
                aw5 aw5Var = (aw5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (aw5Var.h) {
                    aw5Var.d = arrayList8;
                    aw5Var.e = arrayList9;
                    aw5Var.f();
                    aw5Var.n.r.e(false, true);
                    return;
                }
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((xw5) obj3).b2 = true;
                return;
        }
    }

    public ph4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ph4(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }
}
