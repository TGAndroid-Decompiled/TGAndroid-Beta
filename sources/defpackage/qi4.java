package defpackage;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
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
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class qi4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qi4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, qkc qkcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = qkcVar;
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
        v6d v6dVar;
        int i4;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r7 = null;
        r7 = null;
        r7 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        switch (this.a) {
            case 0:
                si4 si4Var = (si4) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                pi4 pi4Var = (pi4) this.d;
                if (tL_error != null) {
                    m41.b0(si4Var.a).t(jh6.M0(2131743453, null), null).j();
                    am.r(pi4Var);
                    return;
                }
                return;
            case 1:
                cj4 cj4Var = (cj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                gj4 gj4Var = cj4Var.K;
                int[] iArr3 = gj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!gj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, gj4Var.g(!cj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = cj4Var.V;
                if (i5 != 0 && (i2 = cj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, cj4Var.V, cj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(cj4Var.V, cj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 2:
                ce ceVar = (ce) this.c;
                qh7 qh7Var = (qh7) this.d;
                FiltersSetupActivity filtersSetupActivity = ((tk4) this.b).e;
                if (ceVar != null) {
                    try {
                        ceVar.dismiss();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(qh7Var);
                zk7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new zd7(messagesStorage, qh7Var, (byte) 27));
                return;
            case 3:
                xq4 xq4Var = (xq4) this.b;
                xq4Var.q2 = -1;
                e41 I = m41.b0((e) this.c).I(2131624053, jh6.a0(null, null, 2131750617, xq4Var.T1), jh6.G(((ArrayList) this.d).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                xq4Var.r2 = true;
                xq4Var.dismiss();
                xq4Var.n1.getMessagesController().i2(xq4Var.P1);
                return;
            case 4:
                xq4 xq4Var2 = (xq4) this.b;
                xq4Var2.q2 = xq4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new xy3(xq4Var2, (Pair) this.d, (byte) 6));
                return;
            case 5:
                gx4 gx4Var = (gx4) this.b;
                Object obj = this.c;
                String str2 = (String) this.d;
                float f = gx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(am.q.x / 3.0f, am.M(330.0f));
                    if (obj instanceof vt6) {
                        vt6 vt6Var = (vt6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        gx4Var.c(vt6Var, options);
                        kgb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = gx4Var.c(vt6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (vt6Var.T == 0 && vt6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = ese.b(c, true);
                                vt6Var.T = iArr2[0];
                                vt6Var.U = iArr2[1];
                            } else {
                                int i6 = vt6Var.T;
                                if (i6 != 0 && (i3 = vt6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj instanceof kgb) && (file = ((kgb) obj).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        kgb.B(options2, min);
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
                am.f3(new qi4(gx4Var, str2, pair, (byte) 6));
                return;
            case 6:
                gx4 gx4Var2 = (gx4) this.b;
                String str3 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        gx4.g0.put(str3, bitmap2);
                        HashMap hashMap = gx4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, gx4Var2.S)) {
                        gx4.d(str3);
                        return;
                    }
                    gx4Var2.a = bitmap2;
                    ?? r0 = gx4Var2.d;
                    if (iArr4 == null) {
                        r0.setShader(null);
                        gx4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        gx4Var2.e = linearGradient;
                        r0.setShader(linearGradient);
                    }
                    gx4Var2.h();
                    gx4Var2.invalidate();
                    return;
                }
                return;
            case 7:
                jx4 jx4Var = (jx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                li7 li7Var = (li7) this.d;
                jx4Var.r = true;
                jx4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    li7Var.k4(tL_contacts_resolvedPeer.users, false);
                    li7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    zk7.a0(jx4Var.x.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    jx4Var.E();
                    return;
                }
                return;
            case 8:
                d25 d25Var = (d25) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(d25Var.g2, (String) this.c)) {
                    d25Var.h2 = -1;
                    d25Var.b2.clear();
                    d25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        li7 s1 = li7.s1(d25Var.a);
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
            case 9:
                c cVar = (c) this.b;
                z75 z75Var = (z75) this.d;
                if (cVar.Q.get((String) this.c) == z75Var) {
                    z75Var.e = true;
                    ArrayList arrayList = z75Var.f;
                    cVar.B0(z75Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((xkc) obj2).a(z75Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                qkc qkcVar = (qkc) this.d;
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
                    qkcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                qkcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((ga5) this.b).f = false;
                ((fm3) this.c).a((String) this.d);
                return;
            case 12:
                la5 la5Var = (la5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                la5Var.getClass();
                g82 g82Var = new g82((xkc) this.d, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!la5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        g82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    qd qdVar = new qd(la5Var, tonconnectsession, g82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        qdVar.a(null);
                        return;
                    } else {
                        la5Var.b.D0(new qi4(la5Var, qdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                g82Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((og2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                return;
            case 14:
                ha5 ha5Var = (ha5) this.c;
                l61 l61Var = (l61) this.d;
                if (!((al3) this.b).canScrollVertically(1)) {
                    ha5Var.p = true;
                }
                if (ha5Var.p && !ha5Var.m && !ha5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var.setEnabled(z);
                return;
            case 15:
                la5 la5Var2 = (la5) this.b;
                qd qdVar2 = (qd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = la5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new yn1(la5Var2, qdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    qdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                la5 la5Var3 = (la5) this.b;
                ga5 ga5Var = (ga5) this.c;
                la5Var3.getClass();
                fm3 fm3Var = new fm3((z95) this.d, (byte) 14);
                TL_wallet.tonConnectSession tonconnectsession3 = ga5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (ga5Var.f) {
                        fm3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ga5Var.f = true;
                    la5Var3.b.D0(new lp1(la5Var3, ga5Var, fm3Var, tonconnectsession3, (byte) 28));
                    return;
                }
                fm3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                wa5 wa5Var = (wa5) this.d;
                za5.a.remove((ou) this.b);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(jh6.M0(2131742436, null));
                    wa5Var.a();
                    return;
                }
                return;
            case 18:
                ya5 ya5Var = (ya5) this.b;
                l61 l61Var2 = (l61) this.c;
                l61 l61Var3 = (l61) this.d;
                boolean a = ya5Var.a();
                if (!a && !ya5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l61Var2.setEnabled(z2);
                if (!a && !ya5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                l61Var3.setEnabled(z3);
                return;
            case 19:
                db5 db5Var = (db5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error2 != null) {
                    db5Var.a.b(false);
                    m41.e0(tL_error2);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    db5Var.a.b(false);
                    gwb.x(null, 2131743453, m41.b0(db5Var), null);
                    return;
                } else {
                    db5Var.finishFragment();
                    return;
                }
            case 20:
                zg5 zg5Var = (zg5) this.b;
                yf5 yf5Var = (yf5) this.c;
                yf5 yf5Var2 = (yf5) this.d;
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
            case 21:
                ci5 ci5Var = (ci5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                ei5 ei5Var = ci5Var.J;
                g3a g3aVar = ci5Var.f;
                if (ci5Var.n) {
                    ci5Var.h = null;
                    ci5Var.d = arrayList2;
                    ci5Var.e = arrayList3;
                    g3aVar.f(arrayList2, null);
                    ei5Var.v0(ci5Var.I);
                    ci5Var.f();
                    if (ci5Var.n && !g3aVar.e() && ci5Var.b() == 0) {
                        ei5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ln0 ln0Var = (ln0) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                String str5 = (String) this.d;
                ArrayList arrayList5 = new ArrayList();
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    w11 w11Var = (w11) arrayList4.get(i8);
                    if (ln0.n(w11Var.c, str5) || ((v6dVar = w11Var.d) != null && (ln0.n(v6dVar.c, str5) || ln0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                am.f3(new ti5(ln0Var, arrayList5, (byte) 4));
                return;
            case 23:
                String str6 = (String) this.c;
                qe4 qe4Var = (qe4) this.d;
                us5 us5Var = ((es5) this.b).b;
                HashMap hashMap2 = us5Var.h;
                ?? r4 = us5Var.i;
                is5 is5Var = (is5) hashMap2.remove(str6);
                if (is5Var != null) {
                    ArrayList arrayList6 = is5Var.v;
                    us5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) is5Var.x.get(i9);
                        String str8 = (String) is5Var.y.get(i9);
                        int intValue = ((Integer) is5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) is5Var.w.get(i9)).intValue();
                        is5 is5Var2 = (is5) r4.get(str7);
                        if (is5Var2 == null) {
                            is5Var2 = new is5(us5Var);
                            is5Var2.a = is5Var.a;
                            is5Var2.h = is5Var.h;
                            is5Var2.o = is5Var.o;
                            is5Var2.p = qe4Var.e();
                            is5Var2.j = is5Var.j;
                            is5Var2.c = is5Var.c;
                            is5Var2.d = str7;
                            is5Var2.i = is5Var.i;
                            is5Var2.m = intValue;
                            is5Var2.g = is5Var.g;
                            is5Var2.r = is5Var.r;
                            is5Var2.u = new js5(us5Var, is5Var2);
                            is5Var2.f = str8;
                            is5Var2.l = is5Var.l;
                            is5Var2.n = is5Var.n;
                            r4.put(str7, is5Var2);
                            us5Var.j.add(us5.j(str7));
                            arrayList7.add(is5Var2.u);
                        }
                        is5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        js5 js5Var = (js5) arrayList7.get(i10);
                        is5 is5Var3 = js5Var.c;
                        if (is5Var3.m == 1) {
                            us5Var.q.b(js5Var);
                        } else {
                            wy2 wy2Var = us5Var.p;
                            boolean z4 = is5Var3.a;
                            if (!z4) {
                                wy2Var.getClass();
                                js5Var = new gr3(z4 ? 1 : 0, js5Var);
                            }
                            ((fr3) wy2Var.b).execute(js5Var);
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((js5) this.b).c.c((Drawable) this.c, (String) this.d);
                return;
            case 25:
                kx5 kx5Var = (kx5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str9 = (String) this.d;
                if (!kx5Var.N) {
                    kx5Var.f.setText(tL_langPackString.value);
                    li7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 26:
                rx5 rx5Var = (rx5) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (rx5Var.h) {
                    rx5Var.d = arrayList8;
                    rx5Var.e = arrayList9;
                    rx5Var.f();
                    rx5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 27:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((ny5) this.b).b2 = true;
                return;
            case 28:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                iy5 iy5Var = ((hy5) this.b).a;
                if (tL_error3 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    ny5 ny5Var = iy5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = ny5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (ny5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = ny5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        zk7.a0(ny5Var.a).y1(ny5Var.j1.invitesCount, ny5Var.W1);
                    }
                    ug1 ug1Var = ny5Var.Z1;
                    if (ug1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ny5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        fh1 fh1Var = ug1Var.a;
                        ArrayList arrayList10 = fh1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = djc.h(fh1Var.getAccountInstance().a).n;
                        i4 = ((e) fh1Var).currentAccount;
                        if (new ca7(i4, tL_channelAdminLogEvent, fh1Var.p0, fh1Var.o0, fh1Var.f, fh1Var.U, true).U >= 0) {
                            fh1Var.P0();
                            int size3 = arrayList10.size() - size2;
                            if (size3 > 0) {
                                fh1Var.E0.N = true;
                                ch1 ch1Var = fh1Var.F;
                                ch1Var.p(ch1Var.h, size3);
                                fh1Var.Z0();
                            }
                            fh1Var.A0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                yy5 yy5Var = (yy5) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error4 == null) {
                    yy5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = li7.s1(yy5Var.a).N0(yy5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = yy5Var.p2;
                    }
                    if (yy5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", yy5Var.p2.link));
                        m41.j(yy5Var.g2).j();
                        yy5Var.dismiss();
                    } else {
                        return;
                    }
                }
                yy5Var.o2 = false;
                return;
        }
    }

    public qi4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
