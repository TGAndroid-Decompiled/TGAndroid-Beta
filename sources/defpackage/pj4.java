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
public final class pj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, vmc vmcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = vmcVar;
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
        d9d d9dVar;
        int i4;
        Bitmap bitmap = null;
        byte[] bArr = null;
        r6 = null;
        r6 = null;
        r6 = null;
        int[] iArr2 = null;
        Bitmap decodeFile = null;
        Pair pair = null;
        bitmap = null;
        switch (this.a) {
            case 0:
                sj4 sj4Var = (sj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                vj4 vj4Var = sj4Var.K;
                int[] iArr3 = vj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!vj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, vj4Var.g(!sj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = sj4Var.V;
                if (i5 != 0 && (i2 = sj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, sj4Var.V, sj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(sj4Var.V, sj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 1:
                de deVar = (de) this.c;
                ti7 ti7Var = (ti7) this.d;
                FiltersSetupActivity filtersSetupActivity = ((il4) this.b).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ti7Var);
                cm7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new df7(messagesStorage, ti7Var, (byte) 27));
                return;
            case 2:
                nr4 nr4Var = (nr4) this.b;
                nr4Var.q2 = -1;
                e41 I = m41.b0((e) this.c).I(2131624053, ki6.a0(null, null, 2131750617, nr4Var.T1), ki6.G(((ArrayList) this.d).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                nr4Var.r2 = true;
                nr4Var.dismiss();
                nr4Var.n1.getMessagesController().i2(nr4Var.P1);
                return;
            case 3:
                nr4 nr4Var2 = (nr4) this.b;
                nr4Var2.q2 = nr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new oz3(nr4Var2, (Pair) this.d, (byte) 6));
                return;
            case 4:
                zx4 zx4Var = (zx4) this.b;
                Object obj = this.c;
                String str2 = (String) this.d;
                float f = zx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof wu6) {
                        wu6 wu6Var = (wu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        zx4Var.c(wu6Var, options);
                        iib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = zx4Var.c(wu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (wu6Var.T == 0 && wu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = pue.b(c, true);
                                wu6Var.T = iArr2[0];
                                wu6Var.U = iArr2[1];
                            } else {
                                int i6 = wu6Var.T;
                                if (i6 != 0 && (i3 = wu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj instanceof iib) && (file = ((iib) obj).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        iib.B(options2, min);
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
                bm.f3(new pj4(zx4Var, str2, pair, (byte) 5));
                return;
            case 5:
                zx4 zx4Var2 = (zx4) this.b;
                String str3 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        zx4.g0.put(str3, bitmap2);
                        HashMap hashMap = zx4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, zx4Var2.S)) {
                        zx4.d(str3);
                        return;
                    }
                    zx4Var2.a = bitmap2;
                    ?? r0 = zx4Var2.d;
                    if (iArr4 == null) {
                        r0.setShader(null);
                        zx4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        zx4Var2.e = linearGradient;
                        r0.setShader(linearGradient);
                    }
                    zx4Var2.h();
                    zx4Var2.invalidate();
                    return;
                }
                return;
            case 6:
                cy4 cy4Var = (cy4) this.b;
                TLObject tLObject = (TLObject) this.c;
                oj7 oj7Var = (oj7) this.d;
                cy4Var.r = true;
                cy4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    oj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    oj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    cm7.a0(cy4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    cy4Var.E();
                    return;
                }
                return;
            case 7:
                ((im1) this.c).o(((j05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                return;
            case 8:
                w25 w25Var = (w25) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(w25Var.g2, (String) this.c)) {
                    w25Var.h2 = -1;
                    w25Var.b2.clear();
                    w25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        oj7 s1 = oj7.s1(w25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        w25Var.T0(tL_contacts_found.my_results, hashSet);
                        w25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    w25Var.e2.O(true);
                    return;
                }
                return;
            case 9:
                c cVar = (c) this.b;
                u85 u85Var = (u85) this.d;
                if (cVar.R.get((String) this.c) == u85Var) {
                    u85Var.e = true;
                    ArrayList arrayList = u85Var.f;
                    cVar.C0(u85Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((cnc) obj2).a(u85Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                vmc vmcVar = (vmc) this.d;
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
                    vmcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                vmcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((db5) this.b).f = false;
                ((bi3) this.c).a((String) this.d);
                return;
            case 12:
                ib5 ib5Var = (ib5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                ib5Var.getClass();
                g82 g82Var = new g82((cnc) this.d, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!ib5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        g82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(ib5Var, tonconnectsession, g82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        ib5Var.b.E0(new pj4(ib5Var, rdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                g82Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                return;
            case 14:
                eb5 eb5Var = (eb5) this.c;
                o61 o61Var = (o61) this.d;
                if (!((ol3) this.b).canScrollVertically(1)) {
                    eb5Var.p = true;
                }
                if (eb5Var.p && !eb5Var.m && !eb5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 15:
                ib5 ib5Var2 = (ib5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = ib5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new xn1(ib5Var2, rdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                ib5 ib5Var3 = (ib5) this.b;
                db5 db5Var = (db5) this.c;
                ib5Var3.getClass();
                bi3 bi3Var = new bi3((wa5) this.d, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = db5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (db5Var.f) {
                        bi3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    db5Var.f = true;
                    ib5Var3.b.E0(new kp1(ib5Var3, db5Var, bi3Var, tonconnectsession3, (byte) 29));
                    return;
                }
                bi3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                ub5 ub5Var = (ub5) this.d;
                xb5.a.remove((pu) this.b);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(ki6.M0(2131742416, null));
                    ub5Var.a();
                    return;
                }
                return;
            case 18:
                wb5 wb5Var = (wb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = wb5Var.a();
                if (!a && !wb5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o61Var2.setEnabled(z2);
                if (!a && !wb5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o61Var3.setEnabled(z3);
                return;
            case 19:
                ac5 ac5Var = (ac5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    ac5Var.a.b(false);
                    m41.e0(tL_error);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    ac5Var.a.b(false);
                    n4c.x(null, 2131743437, m41.b0(ac5Var), null);
                    return;
                } else {
                    ac5Var.finishFragment();
                    return;
                }
            case 20:
                zh5 zh5Var = (zh5) this.b;
                yg5 yg5Var = (yg5) this.c;
                yg5 yg5Var2 = (yg5) this.d;
                ValueAnimator valueAnimator = zh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                yg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new xh5(zh5Var, yg5Var, (byte) 3)).setDuration(100L).start();
                if (yg5Var2 != null) {
                    yg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new wg5(yg5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 21:
                cj5 cj5Var = (cj5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                ej5 ej5Var = cj5Var.J;
                s4a s4aVar = cj5Var.f;
                if (cj5Var.n) {
                    cj5Var.h = null;
                    cj5Var.d = arrayList2;
                    cj5Var.e = arrayList3;
                    s4aVar.f(arrayList2, null);
                    ej5Var.v0(cj5Var.I);
                    cj5Var.f();
                    if (cj5Var.n && !s4aVar.e() && cj5Var.b() == 0) {
                        ej5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str5) || ((d9dVar = w11Var.d) != null && (ln0.n(d9dVar.c, str5) || ln0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                bm.f3(new uj5(ln0Var, arrayList5, (byte) 3));
                return;
            case 23:
                String str6 = (String) this.c;
                hf4 hf4Var = (hf4) this.d;
                ut5 ut5Var = ((et5) this.b).b;
                HashMap hashMap2 = ut5Var.h;
                ?? r4 = ut5Var.i;
                it5 it5Var = (it5) hashMap2.remove(str6);
                if (it5Var != null) {
                    ArrayList arrayList6 = it5Var.v;
                    ut5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) it5Var.x.get(i9);
                        String str8 = (String) it5Var.y.get(i9);
                        int intValue = ((Integer) it5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) it5Var.w.get(i9)).intValue();
                        it5 it5Var2 = (it5) r4.get(str7);
                        if (it5Var2 == null) {
                            it5Var2 = new it5(ut5Var);
                            it5Var2.a = it5Var.a;
                            it5Var2.h = it5Var.h;
                            it5Var2.o = it5Var.o;
                            it5Var2.p = hf4Var.e();
                            it5Var2.j = it5Var.j;
                            it5Var2.c = it5Var.c;
                            it5Var2.d = str7;
                            it5Var2.i = it5Var.i;
                            it5Var2.m = intValue;
                            it5Var2.g = it5Var.g;
                            it5Var2.r = it5Var.r;
                            it5Var2.u = new jt5(ut5Var, it5Var2);
                            it5Var2.f = str8;
                            it5Var2.l = it5Var.l;
                            it5Var2.n = it5Var.n;
                            r4.put(str7, it5Var2);
                            ut5Var.j.add(ut5.j(str7));
                            arrayList7.add(it5Var2.u);
                        }
                        it5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        jt5 jt5Var = (jt5) arrayList7.get(i10);
                        it5 it5Var3 = jt5Var.c;
                        if (it5Var3.m == 1) {
                            ut5Var.q.b(jt5Var);
                        } else {
                            jz2 jz2Var = ut5Var.p;
                            boolean z4 = it5Var3.a;
                            if (!z4) {
                                jz2Var.getClass();
                                jt5Var = new xr3(z4 ? 1 : 0, jt5Var);
                            }
                            ((wr3) jz2Var.b).execute(jt5Var);
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((jt5) this.b).c.c((Drawable) this.c, (String) this.d);
                return;
            case 25:
                ly5 ly5Var = (ly5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str9 = (String) this.d;
                if (!ly5Var.N) {
                    ly5Var.f.setText(tL_langPackString.value);
                    oj7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 26:
                sy5 sy5Var = (sy5) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (sy5Var.h) {
                    sy5Var.d = arrayList8;
                    sy5Var.e = arrayList9;
                    sy5Var.f();
                    sy5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 27:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((oz5) this.b).b2 = true;
                return;
            case 28:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                jz5 jz5Var = ((iz5) this.b).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    oz5 oz5Var = jz5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = oz5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (oz5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = oz5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        cm7.a0(oz5Var.a).A1(oz5Var.j1.invitesCount, oz5Var.W1);
                    }
                    yg1 yg1Var = oz5Var.Z1;
                    if (yg1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = oz5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ih1 ih1Var = yg1Var.a;
                        ArrayList arrayList10 = ih1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = ilc.h(ih1Var.getAccountInstance().a).n;
                        i4 = ((e) ih1Var).currentAccount;
                        if (new db7(i4, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
                            ih1Var.P0();
                            int size3 = arrayList10.size() - size2;
                            if (size3 > 0) {
                                ih1Var.E0.N = true;
                                fh1 fh1Var = ih1Var.F;
                                fh1Var.p(fh1Var.h, size3);
                                ih1Var.Z0();
                            }
                            ih1Var.A0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                zz5 zz5Var = (zz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    zz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = oj7.s1(zz5Var.a).N0(zz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = zz5Var.p2;
                    }
                    if (zz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zz5Var.p2.link));
                        m41.j(zz5Var.g2).j();
                        zz5Var.dismiss();
                    } else {
                        return;
                    }
                }
                zz5Var.o2 = false;
                return;
        }
    }

    public pj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
