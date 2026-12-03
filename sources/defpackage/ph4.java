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
        o4d o4dVar;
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
                th4 th4Var = (th4) obj3;
                TLObject tLObject = (TLObject) obj;
                e eVar = th4Var.n1;
                hi4.x0((TLRPC.TL_error) obj2, eVar, new c41(th4Var.R1, null));
                if (tLObject instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    ah7.e1().edit().putBoolean("n_0", true).apply();
                    th4Var.dismiss();
                    eVar.getMessagesController().k3(true, null);
                    eVar.presentFragment(new dh4(th4Var.P1, ((TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject).invite));
                    return;
                }
                return;
            case 1:
                bi4 bi4Var = (bi4) obj3;
                zh4 zh4Var = (zh4) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    c41.b0(bi4Var.a).t(qf6.M0(2131743517, null), null).j();
                    pl.r(zh4Var);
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
                int i5 = mi4Var.V;
                if (i5 != 0 && (i2 = mi4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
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
                qd qdVar = (qd) obj2;
                gg7 gg7Var = (gg7) obj;
                FiltersSetupActivity filtersSetupActivity = ((dk4) obj3).e;
                if (qdVar != null) {
                    try {
                        qdVar.dismiss();
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(gg7Var);
                pj7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new hd7(messagesStorage, gg7Var, (byte) 21));
                return;
            case 4:
                jq4 jq4Var = (jq4) obj3;
                jq4Var.q2 = -1;
                u31 I = c41.b0((e) obj2).I(2131624052, qf6.a0(null, null, 2131750615, jq4Var.T1), qf6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                jq4Var.r2 = true;
                jq4Var.dismiss();
                jq4Var.n1.getMessagesController().i2(jq4Var.P1);
                return;
            case 5:
                jq4 jq4Var2 = (jq4) obj3;
                jq4Var2.q2 = jq4Var2.n1.getConnectionsManager().sendRequest((TLObject) obj, new qy3(jq4Var2, (Pair) obj2, (byte) 6));
                return;
            case 6:
                pw4 pw4Var = (pw4) obj3;
                String str2 = (String) obj;
                float f = pw4Var.L;
                if (obj2 != null) {
                    int min = (int) Math.min(pl.q.x / 3.0f, pl.M(330.0f));
                    if (obj2 instanceof ms6) {
                        ms6 ms6Var = (ms6) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        pw4Var.c(ms6Var, options);
                        wdb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = pw4Var.c(ms6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (ms6Var.T == 0 && ms6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = ype.b(c, true);
                                ms6Var.T = iArr2[0];
                                ms6Var.U = iArr2[1];
                            } else {
                                int i6 = ms6Var.T;
                                if (i6 != 0 && (i3 = ms6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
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
                pl.e3(new ph4(pw4Var, str2, pair, (byte) 7));
                return;
            case 7:
                pw4 pw4Var2 = (pw4) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        pw4.g0.put(str3, bitmap2);
                        HashMap hashMap = pw4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, pw4Var2.S)) {
                        pw4.d(str3);
                        return;
                    }
                    pw4Var2.a = bitmap2;
                    ?? r1 = pw4Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        pw4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        pw4Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    pw4Var2.h();
                    pw4Var2.invalidate();
                    return;
                }
                return;
            case 8:
                sw4 sw4Var = (sw4) obj3;
                TLObject tLObject2 = (TLObject) obj;
                ah7 ah7Var = (ah7) obj2;
                sw4Var.r = true;
                sw4Var.d = false;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ah7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ah7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    pj7.a0(sw4Var.x.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    sw4Var.E();
                    return;
                }
                return;
            case 9:
                l05 l05Var = (l05) obj3;
                TLObject tLObject3 = (TLObject) obj;
                if (TextUtils.equals(l05Var.g2, (String) obj2)) {
                    l05Var.h2 = -1;
                    l05Var.b2.clear();
                    l05Var.c2.clear();
                    if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                        ah7 s1 = ah7.s1(l05Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        l05Var.T0(tL_contacts_found.my_results, hashSet);
                        l05Var.T0(tL_contacts_found.results, hashSet);
                    }
                    l05Var.e2.O(true);
                    return;
                }
                return;
            case 10:
                i15 i15Var = (i15) obj3;
                bi9 bi9Var = (bi9) obj2;
                dy5 dy5Var = (dy5) obj;
                o25 o25Var = i15Var.z2;
                if (o25Var == null) {
                    i15Var.N();
                    o25Var = new o25(i15Var.X0, h0e.l(i15Var.H0), i15Var.H0, pl.M(6.0f));
                    i15Var.z2 = o25Var;
                }
                if (!o25Var.f(bi9Var, bi9Var.getContent(), false, i15Var.N(), dy5Var)) {
                    dy5Var.c0();
                    return;
                }
                return;
            case 11:
                c cVar = (c) obj3;
                g65 g65Var = (g65) obj;
                if (cVar.Q.get((String) obj2) == g65Var) {
                    g65Var.e = true;
                    ArrayList arrayList = g65Var.f;
                    cVar.B0(g65Var);
                    int size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        ((qic) obj4).a(g65Var);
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
                ((o85) obj3).f = false;
                ((xl3) obj2).a((String) obj);
                return;
            case 14:
                t85 t85Var = (t85) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                t85Var.getClass();
                b82 b82Var = new b82((qic) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!t85Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        b82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    tt ttVar = new tt(t85Var, tonconnectsession, b82Var, (byte) 21);
                    if (tonconnectsession.closed) {
                        ttVar.a(null);
                        return;
                    } else {
                        t85Var.b.D0(new ph4(t85Var, ttVar, tonconnectsession, (byte) 17));
                        return;
                    }
                }
                b82Var.a("Missing TON Connect session data");
                return;
            case 15:
                ((hg2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 16:
                p85 p85Var = (p85) obj2;
                b61 b61Var = (b61) obj;
                if (!((sk3) obj3).canScrollVertically(1)) {
                    p85Var.p = true;
                }
                if (p85Var.p && !p85Var.m && !p85Var.n) {
                    z3 = true;
                }
                b61Var.setEnabled(z3);
                return;
            case 17:
                t85 t85Var2 = (t85) obj3;
                tt ttVar2 = (tt) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = t85Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new rn1(t85Var2, ttVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    ttVar2.a("Wallet is not ready");
                    return;
                }
            case 18:
                t85 t85Var3 = (t85) obj3;
                o85 o85Var = (o85) obj2;
                t85Var3.getClass();
                xl3 xl3Var = new xl3((h85) obj, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = o85Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (o85Var.f) {
                        xl3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    o85Var.f = true;
                    t85Var3.b.D0(new ep1(t85Var3, o85Var, xl3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                xl3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 19:
                boolean[] zArr = (boolean[]) obj2;
                e95 e95Var = (e95) obj;
                h95.a.remove((eu) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    c41.c0(qf6.M0(2131742500, null));
                    e95Var.a();
                    return;
                }
                return;
            case 20:
                g95 g95Var = (g95) obj3;
                b61 b61Var2 = (b61) obj2;
                b61 b61Var3 = (b61) obj;
                boolean a = g95Var.a();
                if (!a && !g95Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                b61Var2.setEnabled(z);
                if (!a && !g95Var.d) {
                    z2 = true;
                }
                b61Var3.setEnabled(z2);
                return;
            case 21:
                k95 k95Var = (k95) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                if (tL_error != null) {
                    k95Var.a.b(false);
                    c41.e0(tL_error);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_boolFalse) {
                    k95Var.a.b(false);
                    zzb.x(null, 2131743517, c41.b0(k95Var), null);
                    return;
                } else {
                    k95Var.finishFragment();
                    return;
                }
            case 22:
                if5 if5Var = (if5) obj3;
                ge5 ge5Var = (ge5) obj2;
                ge5 ge5Var2 = (ge5) obj;
                ValueAnimator valueAnimator = if5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                ge5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new gf5(if5Var, ge5Var, (byte) 3)).setDuration(100L).start();
                if (ge5Var2 != null) {
                    ge5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new ee5(ge5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 23:
                lg5 lg5Var = (lg5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ng5 ng5Var = lg5Var.J;
                c1a c1aVar = lg5Var.f;
                if (lg5Var.n) {
                    lg5Var.h = null;
                    lg5Var.d = arrayList2;
                    lg5Var.e = arrayList3;
                    c1aVar.f(arrayList2, null);
                    ng5Var.u0(lg5Var.I);
                    lg5Var.f();
                    if (lg5Var.n && !c1aVar.e() && lg5Var.b() == 0) {
                        ng5Var.s.e(false, true);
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
                    if (an0.n(m11Var.c, str5) || ((o4dVar = m11Var.d) != null && (an0.n(o4dVar.c, str5) || an0.n(m11Var.d.d, str5)))) {
                        arrayList5.add(m11Var);
                    }
                }
                pl.e3(new ji4(an0Var, arrayList5, (byte) 29));
                return;
            case 25:
                String str6 = (String) obj2;
                ae4 ae4Var = (ae4) obj;
                dr5 dr5Var = ((nq5) obj3).b;
                HashMap hashMap2 = dr5Var.h;
                ?? r2 = dr5Var.i;
                rq5 rq5Var = (rq5) hashMap2.remove(str6);
                if (rq5Var != null) {
                    ArrayList arrayList6 = rq5Var.v;
                    dr5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        String str7 = (String) rq5Var.x.get(i8);
                        String str8 = (String) rq5Var.y.get(i8);
                        int intValue = ((Integer) rq5Var.z.get(i8)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i8);
                        int intValue2 = ((Integer) rq5Var.w.get(i8)).intValue();
                        rq5 rq5Var2 = (rq5) r2.get(str7);
                        if (rq5Var2 == null) {
                            rq5Var2 = new rq5(dr5Var);
                            rq5Var2.a = rq5Var.a;
                            rq5Var2.h = rq5Var.h;
                            rq5Var2.o = rq5Var.o;
                            rq5Var2.p = ae4Var.e();
                            rq5Var2.j = rq5Var.j;
                            rq5Var2.c = rq5Var.c;
                            rq5Var2.d = str7;
                            rq5Var2.i = rq5Var.i;
                            rq5Var2.m = intValue;
                            rq5Var2.g = rq5Var.g;
                            rq5Var2.r = rq5Var.r;
                            rq5Var2.u = new sq5(dr5Var, rq5Var2);
                            rq5Var2.f = str8;
                            rq5Var2.l = rq5Var.l;
                            rq5Var2.n = rq5Var.n;
                            r2.put(str7, rq5Var2);
                            dr5Var.j.add(dr5.j(str7));
                            arrayList7.add(rq5Var2.u);
                        }
                        rq5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                        sq5 sq5Var = (sq5) arrayList7.get(i9);
                        rq5 rq5Var3 = sq5Var.c;
                        if (rq5Var3.m == 1) {
                            dr5Var.q.b(sq5Var);
                        } else {
                            qy2 qy2Var = dr5Var.p;
                            boolean z4 = rq5Var3.a;
                            if (!z4) {
                                qy2Var.getClass();
                                sq5Var = new zq3(z4 ? 1 : 0, sq5Var);
                            }
                            ((yq3) qy2Var.b).execute(sq5Var);
                        }
                    }
                    return;
                }
                return;
            case 26:
                ((sq5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 27:
                uv5 uv5Var = (uv5) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!uv5Var.N) {
                    uv5Var.f.setText(tL_langPackString.value);
                    ah7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 28:
                bw5 bw5Var = (bw5) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (bw5Var.h) {
                    bw5Var.d = arrayList8;
                    bw5Var.e = arrayList9;
                    bw5Var.f();
                    bw5Var.n.r.e(false, true);
                    return;
                }
                return;
            default:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((yw5) obj3).b2 = true;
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
