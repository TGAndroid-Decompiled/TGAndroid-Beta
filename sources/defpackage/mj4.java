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
public final class mj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public mj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, jmc jmcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = jmcVar;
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
        q8d q8dVar;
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
                pj4 pj4Var = (pj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                sj4 sj4Var = pj4Var.K;
                int[] iArr3 = sj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!sj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, sj4Var.g(!pj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = pj4Var.V;
                if (i5 != 0 && (i2 = pj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, pj4Var.V, pj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(pj4Var.V, pj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 1:
                de deVar = (de) this.c;
                ni7 ni7Var = (ni7) this.d;
                FiltersSetupActivity filtersSetupActivity = ((fl4) this.b).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ni7Var);
                wl7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new xe7(messagesStorage, ni7Var, (byte) 26));
                return;
            case 2:
                kr4 kr4Var = (kr4) this.b;
                kr4Var.q2 = -1;
                e41 I = m41.b0((e) this.c).I(2131624053, fi6.a0(null, null, 2131750617, kr4Var.T1), fi6.G(((ArrayList) this.d).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                kr4Var.r2 = true;
                kr4Var.dismiss();
                kr4Var.n1.getMessagesController().i2(kr4Var.P1);
                return;
            case 3:
                kr4 kr4Var2 = (kr4) this.b;
                kr4Var2.q2 = kr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new lz3(kr4Var2, (Pair) this.d, (byte) 6));
                return;
            case 4:
                ux4 ux4Var = (ux4) this.b;
                Object obj = this.c;
                String str2 = (String) this.d;
                float f = ux4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof qu6) {
                        qu6 qu6Var = (qu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        ux4Var.c(qu6Var, options);
                        whb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = ux4Var.c(qu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (qu6Var.T == 0 && qu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = bue.b(c, true);
                                qu6Var.T = iArr2[0];
                                qu6Var.U = iArr2[1];
                            } else {
                                int i6 = qu6Var.T;
                                if (i6 != 0 && (i3 = qu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj instanceof whb) && (file = ((whb) obj).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        whb.B(options2, min);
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
                bm.f3(new mj4(ux4Var, str2, pair, (byte) 5));
                return;
            case 5:
                ux4 ux4Var2 = (ux4) this.b;
                String str3 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        ux4.g0.put(str3, bitmap2);
                        HashMap hashMap = ux4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, ux4Var2.S)) {
                        ux4.d(str3);
                        return;
                    }
                    ux4Var2.a = bitmap2;
                    ?? r0 = ux4Var2.d;
                    if (iArr4 == null) {
                        r0.setShader(null);
                        ux4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        ux4Var2.e = linearGradient;
                        r0.setShader(linearGradient);
                    }
                    ux4Var2.h();
                    ux4Var2.invalidate();
                    return;
                }
                return;
            case 6:
                xx4 xx4Var = (xx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                ij7 ij7Var = (ij7) this.d;
                xx4Var.r = true;
                xx4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    ij7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ij7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    wl7.a0(xx4Var.x.a).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    xx4Var.E();
                    return;
                }
                return;
            case 7:
                ((im1) this.c).o(((e05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                return;
            case 8:
                r25 r25Var = (r25) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(r25Var.g2, (String) this.c)) {
                    r25Var.h2 = -1;
                    r25Var.b2.clear();
                    r25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        ij7 s1 = ij7.s1(r25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        r25Var.T0(tL_contacts_found.my_results, hashSet);
                        r25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    r25Var.e2.O(true);
                    return;
                }
                return;
            case 9:
                c cVar = (c) this.b;
                p85 p85Var = (p85) this.d;
                if (cVar.R.get((String) this.c) == p85Var) {
                    p85Var.e = true;
                    ArrayList arrayList = p85Var.f;
                    cVar.C0(p85Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((qmc) obj2).a(p85Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                jmc jmcVar = (jmc) this.d;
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
                    jmcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                jmcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((xa5) this.b).f = false;
                ((sm3) this.c).a((String) this.d);
                return;
            case 12:
                cb5 cb5Var = (cb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                cb5Var.getClass();
                g82 g82Var = new g82((qmc) this.d, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!cb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        g82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(cb5Var, tonconnectsession, g82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        cb5Var.b.E0(new mj4(cb5Var, rdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                g82Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                return;
            case 14:
                ya5 ya5Var = (ya5) this.c;
                o61 o61Var = (o61) this.d;
                if (!((nl3) this.b).canScrollVertically(1)) {
                    ya5Var.p = true;
                }
                if (ya5Var.p && !ya5Var.m && !ya5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 15:
                cb5 cb5Var2 = (cb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = cb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new xn1(cb5Var2, rdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                cb5 cb5Var3 = (cb5) this.b;
                xa5 xa5Var = (xa5) this.c;
                cb5Var3.getClass();
                sm3 sm3Var = new sm3((qa5) this.d, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = xa5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (xa5Var.f) {
                        sm3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    xa5Var.f = true;
                    cb5Var3.b.E0(new kp1(cb5Var3, xa5Var, sm3Var, tonconnectsession3, (byte) 29));
                    return;
                }
                sm3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                ob5 ob5Var = (ob5) this.d;
                rb5.a.remove((pu) this.b);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(fi6.M0(2131742416, null));
                    ob5Var.a();
                    return;
                }
                return;
            case 18:
                qb5 qb5Var = (qb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = qb5Var.a();
                if (!a && !qb5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o61Var2.setEnabled(z2);
                if (!a && !qb5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o61Var3.setEnabled(z3);
                return;
            case 19:
                vb5 vb5Var = (vb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    vb5Var.a.b(false);
                    m41.e0(tL_error);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    vb5Var.a.b(false);
                    c4c.x(null, 2131743437, m41.b0(vb5Var), null);
                    return;
                } else {
                    vb5Var.finishFragment();
                    return;
                }
            case 20:
                uh5 uh5Var = (uh5) this.b;
                tg5 tg5Var = (tg5) this.c;
                tg5 tg5Var2 = (tg5) this.d;
                ValueAnimator valueAnimator = uh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                tg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new sh5(uh5Var, tg5Var, (byte) 3)).setDuration(100L).start();
                if (tg5Var2 != null) {
                    tg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new rg5(tg5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 21:
                xi5 xi5Var = (xi5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                zi5 zi5Var = xi5Var.J;
                m4a m4aVar = xi5Var.f;
                if (xi5Var.n) {
                    xi5Var.h = null;
                    xi5Var.d = arrayList2;
                    xi5Var.e = arrayList3;
                    m4aVar.f(arrayList2, null);
                    zi5Var.v0(xi5Var.I);
                    xi5Var.f();
                    if (xi5Var.n && !m4aVar.e() && xi5Var.b() == 0) {
                        zi5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str5) || ((q8dVar = w11Var.d) != null && (ln0.n(q8dVar.c, str5) || ln0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                bm.f3(new pj5(ln0Var, arrayList5, (byte) 3));
                return;
            case 23:
                String str6 = (String) this.c;
                ef4 ef4Var = (ef4) this.d;
                pt5 pt5Var = ((zs5) this.b).b;
                HashMap hashMap2 = pt5Var.h;
                ?? r4 = pt5Var.i;
                dt5 dt5Var = (dt5) hashMap2.remove(str6);
                if (dt5Var != null) {
                    ArrayList arrayList6 = dt5Var.v;
                    pt5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) dt5Var.x.get(i9);
                        String str8 = (String) dt5Var.y.get(i9);
                        int intValue = ((Integer) dt5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) dt5Var.w.get(i9)).intValue();
                        dt5 dt5Var2 = (dt5) r4.get(str7);
                        if (dt5Var2 == null) {
                            dt5Var2 = new dt5(pt5Var);
                            dt5Var2.a = dt5Var.a;
                            dt5Var2.h = dt5Var.h;
                            dt5Var2.o = dt5Var.o;
                            dt5Var2.p = ef4Var.e();
                            dt5Var2.j = dt5Var.j;
                            dt5Var2.c = dt5Var.c;
                            dt5Var2.d = str7;
                            dt5Var2.i = dt5Var.i;
                            dt5Var2.m = intValue;
                            dt5Var2.g = dt5Var.g;
                            dt5Var2.r = dt5Var.r;
                            dt5Var2.u = new et5(pt5Var, dt5Var2);
                            dt5Var2.f = str8;
                            dt5Var2.l = dt5Var.l;
                            dt5Var2.n = dt5Var.n;
                            r4.put(str7, dt5Var2);
                            pt5Var.j.add(pt5.j(str7));
                            arrayList7.add(dt5Var2.u);
                        }
                        dt5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        et5 et5Var = (et5) arrayList7.get(i10);
                        dt5 dt5Var3 = et5Var.c;
                        if (dt5Var3.m == 1) {
                            pt5Var.q.b(et5Var);
                        } else {
                            jz2 jz2Var = pt5Var.p;
                            boolean z4 = dt5Var3.a;
                            if (!z4) {
                                jz2Var.getClass();
                                et5Var = new ur3(z4 ? 1 : 0, et5Var);
                            }
                            ((tr3) jz2Var.b).execute(et5Var);
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((et5) this.b).c.c((Drawable) this.c, (String) this.d);
                return;
            case 25:
                gy5 gy5Var = (gy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str9 = (String) this.d;
                if (!gy5Var.N) {
                    gy5Var.f.setText(tL_langPackString.value);
                    ij7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 26:
                ny5 ny5Var = (ny5) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (ny5Var.h) {
                    ny5Var.d = arrayList8;
                    ny5Var.e = arrayList9;
                    ny5Var.f();
                    ny5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 27:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((jz5) this.b).b2 = true;
                return;
            case 28:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                ez5 ez5Var = ((dz5) this.b).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    jz5 jz5Var = ez5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = jz5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (jz5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = jz5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        wl7.a0(jz5Var.a).z1(jz5Var.j1.invitesCount, jz5Var.W1);
                    }
                    yg1 yg1Var = jz5Var.Z1;
                    if (yg1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = jz5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ih1 ih1Var = yg1Var.a;
                        ArrayList arrayList10 = ih1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = wkc.h(ih1Var.getAccountInstance().a).n;
                        i4 = ((e) ih1Var).currentAccount;
                        if (new xa7(i4, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                uz5 uz5Var = (uz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    uz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = ij7.s1(uz5Var.a).N0(uz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = uz5Var.p2;
                    }
                    if (uz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", uz5Var.p2.link));
                        m41.j(uz5Var.g2).j();
                        uz5Var.dismiss();
                    } else {
                        return;
                    }
                }
                uz5Var.o2 = false;
                return;
        }
    }

    public mj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
