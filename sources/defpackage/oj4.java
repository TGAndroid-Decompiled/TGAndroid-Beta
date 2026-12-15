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
public final class oj4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public oj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, qmc qmcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = qmcVar;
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
        z8d z8dVar;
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
                rj4 rj4Var = (rj4) this.b;
                Bitmap[] bitmapArr = (Bitmap[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                uj4 uj4Var = rj4Var.K;
                int[] iArr3 = uj4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!uj4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, uj4Var.g(!rj4Var.U ? 1 : 0), 0);
                GLES20.glClear(0);
                int i5 = rj4Var.V;
                if (i5 != 0 && (i2 = rj4Var.W) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i2) << 2);
                    GLES20.glReadPixels(0, 0, rj4Var.V, rj4Var.W, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(rj4Var.V, rj4Var.W, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 1:
                de deVar = (de) this.c;
                qi7 qi7Var = (qi7) this.d;
                FiltersSetupActivity filtersSetupActivity = ((hl4) this.b).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(qi7Var);
                zl7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new af7(messagesStorage, qi7Var, (byte) 27));
                return;
            case 2:
                mr4 mr4Var = (mr4) this.b;
                mr4Var.q2 = -1;
                e41 I = m41.b0((e) this.c).I(2131624053, hi6.a0(null, null, 2131750617, mr4Var.T1), hi6.G(((ArrayList) this.d).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                mr4Var.r2 = true;
                mr4Var.dismiss();
                mr4Var.n1.getMessagesController().i2(mr4Var.P1);
                return;
            case 3:
                mr4 mr4Var2 = (mr4) this.b;
                mr4Var2.q2 = mr4Var2.n1.getConnectionsManager().sendRequest((TLObject) this.c, new nz3(mr4Var2, (Pair) this.d, (byte) 6));
                return;
            case 4:
                wx4 wx4Var = (wx4) this.b;
                Object obj = this.c;
                String str2 = (String) this.d;
                float f = wx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof tu6) {
                        tu6 tu6Var = (tu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        wx4Var.c(tu6Var, options);
                        dib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = wx4Var.c(tu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (tu6Var.T == 0 && tu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = lue.b(c, true);
                                tu6Var.T = iArr2[0];
                                tu6Var.U = iArr2[1];
                            } else {
                                int i6 = tu6Var.T;
                                if (i6 != 0 && (i3 = tu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj instanceof dib) && (file = ((dib) obj).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        dib.B(options2, min);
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
                bm.f3(new oj4(wx4Var, str2, pair, (byte) 5));
                return;
            case 5:
                wx4 wx4Var2 = (wx4) this.b;
                String str3 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        wx4.g0.put(str3, bitmap2);
                        HashMap hashMap = wx4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, wx4Var2.S)) {
                        wx4.d(str3);
                        return;
                    }
                    wx4Var2.a = bitmap2;
                    ?? r0 = wx4Var2.d;
                    if (iArr4 == null) {
                        r0.setShader(null);
                        wx4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        wx4Var2.e = linearGradient;
                        r0.setShader(linearGradient);
                    }
                    wx4Var2.h();
                    wx4Var2.invalidate();
                    return;
                }
                return;
            case 6:
                zx4 zx4Var = (zx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                lj7 lj7Var = (lj7) this.d;
                zx4Var.r = true;
                zx4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    lj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    lj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    zl7.a0(zx4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    zx4Var.E();
                    return;
                }
                return;
            case 7:
                ((im1) this.c).o(((g05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                return;
            case 8:
                t25 t25Var = (t25) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(t25Var.g2, (String) this.c)) {
                    t25Var.h2 = -1;
                    t25Var.b2.clear();
                    t25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        lj7 s1 = lj7.s1(t25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        t25Var.T0(tL_contacts_found.my_results, hashSet);
                        t25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    t25Var.e2.O(true);
                    return;
                }
                return;
            case 9:
                c cVar = (c) this.b;
                r85 r85Var = (r85) this.d;
                if (cVar.R.get((String) this.c) == r85Var) {
                    r85Var.e = true;
                    ArrayList arrayList = r85Var.f;
                    cVar.C0(r85Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((xmc) obj2).a(r85Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                qmc qmcVar = (qmc) this.d;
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
                    qmcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                qmcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((za5) this.b).f = false;
                ((bi3) this.c).a((String) this.d);
                return;
            case 12:
                eb5 eb5Var = (eb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                eb5Var.getClass();
                g82 g82Var = new g82((xmc) this.d, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!eb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        g82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(eb5Var, tonconnectsession, g82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        eb5Var.b.E0(new oj4(eb5Var, rdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                g82Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                return;
            case 14:
                ab5 ab5Var = (ab5) this.c;
                o61 o61Var = (o61) this.d;
                if (!((ol3) this.b).canScrollVertically(1)) {
                    ab5Var.p = true;
                }
                if (ab5Var.p && !ab5Var.m && !ab5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 15:
                eb5 eb5Var2 = (eb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = eb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new xn1(eb5Var2, rdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                eb5 eb5Var3 = (eb5) this.b;
                za5 za5Var = (za5) this.c;
                eb5Var3.getClass();
                bi3 bi3Var = new bi3((sa5) this.d, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = za5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (za5Var.f) {
                        bi3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    za5Var.f = true;
                    eb5Var3.b.E0(new kp1(eb5Var3, za5Var, bi3Var, tonconnectsession3, (byte) 29));
                    return;
                }
                bi3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                qb5 qb5Var = (qb5) this.d;
                tb5.a.remove((pu) this.b);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(hi6.M0(2131742416, null));
                    qb5Var.a();
                    return;
                }
                return;
            case 18:
                sb5 sb5Var = (sb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = sb5Var.a();
                if (!a && !sb5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o61Var2.setEnabled(z2);
                if (!a && !sb5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o61Var3.setEnabled(z3);
                return;
            case 19:
                xb5 xb5Var = (xb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    xb5Var.a.b(false);
                    m41.e0(tL_error);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    xb5Var.a.b(false);
                    j4c.x(null, 2131743437, m41.b0(xb5Var), null);
                    return;
                } else {
                    xb5Var.finishFragment();
                    return;
                }
            case 20:
                wh5 wh5Var = (wh5) this.b;
                vg5 vg5Var = (vg5) this.c;
                vg5 vg5Var2 = (vg5) this.d;
                ValueAnimator valueAnimator = wh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                vg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new uh5(wh5Var, vg5Var, (byte) 3)).setDuration(100L).start();
                if (vg5Var2 != null) {
                    vg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new tg5(vg5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 21:
                zi5 zi5Var = (zi5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                bj5 bj5Var = zi5Var.J;
                p4a p4aVar = zi5Var.f;
                if (zi5Var.n) {
                    zi5Var.h = null;
                    zi5Var.d = arrayList2;
                    zi5Var.e = arrayList3;
                    p4aVar.f(arrayList2, null);
                    bj5Var.v0(zi5Var.I);
                    zi5Var.f();
                    if (zi5Var.n && !p4aVar.e() && zi5Var.b() == 0) {
                        bj5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str5) || ((z8dVar = w11Var.d) != null && (ln0.n(z8dVar.c, str5) || ln0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                bm.f3(new rj5(ln0Var, arrayList5, (byte) 3));
                return;
            case 23:
                String str6 = (String) this.c;
                gf4 gf4Var = (gf4) this.d;
                rt5 rt5Var = ((bt5) this.b).b;
                HashMap hashMap2 = rt5Var.h;
                ?? r4 = rt5Var.i;
                ft5 ft5Var = (ft5) hashMap2.remove(str6);
                if (ft5Var != null) {
                    ArrayList arrayList6 = ft5Var.v;
                    rt5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) ft5Var.x.get(i9);
                        String str8 = (String) ft5Var.y.get(i9);
                        int intValue = ((Integer) ft5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) ft5Var.w.get(i9)).intValue();
                        ft5 ft5Var2 = (ft5) r4.get(str7);
                        if (ft5Var2 == null) {
                            ft5Var2 = new ft5(rt5Var);
                            ft5Var2.a = ft5Var.a;
                            ft5Var2.h = ft5Var.h;
                            ft5Var2.o = ft5Var.o;
                            ft5Var2.p = gf4Var.e();
                            ft5Var2.j = ft5Var.j;
                            ft5Var2.c = ft5Var.c;
                            ft5Var2.d = str7;
                            ft5Var2.i = ft5Var.i;
                            ft5Var2.m = intValue;
                            ft5Var2.g = ft5Var.g;
                            ft5Var2.r = ft5Var.r;
                            ft5Var2.u = new gt5(rt5Var, ft5Var2);
                            ft5Var2.f = str8;
                            ft5Var2.l = ft5Var.l;
                            ft5Var2.n = ft5Var.n;
                            r4.put(str7, ft5Var2);
                            rt5Var.j.add(rt5.j(str7));
                            arrayList7.add(ft5Var2.u);
                        }
                        ft5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        gt5 gt5Var = (gt5) arrayList7.get(i10);
                        ft5 ft5Var3 = gt5Var.c;
                        if (ft5Var3.m == 1) {
                            rt5Var.q.b(gt5Var);
                        } else {
                            jz2 jz2Var = rt5Var.p;
                            boolean z4 = ft5Var3.a;
                            if (!z4) {
                                jz2Var.getClass();
                                gt5Var = new wr3(z4 ? 1 : 0, gt5Var);
                            }
                            ((vr3) jz2Var.b).execute(gt5Var);
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((gt5) this.b).c.c((Drawable) this.c, (String) this.d);
                return;
            case 25:
                iy5 iy5Var = (iy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str9 = (String) this.d;
                if (!iy5Var.N) {
                    iy5Var.f.setText(tL_langPackString.value);
                    lj7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 26:
                py5 py5Var = (py5) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (py5Var.h) {
                    py5Var.d = arrayList8;
                    py5Var.e = arrayList9;
                    py5Var.f();
                    py5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 27:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((lz5) this.b).b2 = true;
                return;
            case 28:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                gz5 gz5Var = ((fz5) this.b).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    lz5 lz5Var = gz5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = lz5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (lz5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = lz5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        zl7.a0(lz5Var.a).A1(lz5Var.j1.invitesCount, lz5Var.W1);
                    }
                    yg1 yg1Var = lz5Var.Z1;
                    if (yg1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = lz5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ih1 ih1Var = yg1Var.a;
                        ArrayList arrayList10 = ih1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = dlc.h(ih1Var.getAccountInstance().a).n;
                        i4 = ((e) ih1Var).currentAccount;
                        if (new ab7(i4, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                wz5 wz5Var = (wz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    wz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = lj7.s1(wz5Var.a).N0(wz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = wz5Var.p2;
                    }
                    if (wz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", wz5Var.p2.link));
                        m41.j(wz5Var.g2).j();
                        wz5Var.dismiss();
                    } else {
                        return;
                    }
                }
                wz5Var.o2 = false;
                return;
        }
    }

    public oj4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
