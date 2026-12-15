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

    public pj4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, smc smcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = smcVar;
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
        b9d b9dVar;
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
                ri7 ri7Var = (ri7) this.d;
                FiltersSetupActivity filtersSetupActivity = ((il4) this.b).e;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ri7Var);
                am7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new bf7(messagesStorage, ri7Var, (byte) 27));
                return;
            case 2:
                nr4 nr4Var = (nr4) this.b;
                nr4Var.q2 = -1;
                e41 I = m41.b0((e) this.c).I(2131624053, ii6.a0(null, null, 2131750617, nr4Var.T1), ii6.G(((ArrayList) this.d).size(), "FolderLinkDeletedSubtitle", new Object[0]));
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
                xx4 xx4Var = (xx4) this.b;
                Object obj = this.c;
                String str2 = (String) this.d;
                float f = xx4Var.L;
                if (obj != null) {
                    int min = (int) Math.min(bm.q.x / 3.0f, bm.M(330.0f));
                    if (obj instanceof uu6) {
                        uu6 uu6Var = (uu6) obj;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        xx4Var.c(uu6Var, options);
                        gib.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = xx4Var.c(uu6Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (uu6Var.T == 0 && uu6Var.U == 0 && !c.isRecycled()) {
                                iArr2 = nue.b(c, true);
                                uu6Var.T = iArr2[0];
                                uu6Var.U = iArr2[1];
                            } else {
                                int i6 = uu6Var.T;
                                if (i6 != 0 && (i3 = uu6Var.U) != 0) {
                                    iArr2 = new int[]{i6, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj instanceof gib) && (file = ((gib) obj).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        gib.B(options2, min);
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
                bm.f3(new pj4(xx4Var, str2, pair, (byte) 5));
                return;
            case 5:
                xx4 xx4Var2 = (xx4) this.b;
                String str3 = (String) this.c;
                Pair pair2 = (Pair) this.d;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        xx4.g0.put(str3, bitmap2);
                        HashMap hashMap = xx4.f0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, xx4Var2.S)) {
                        xx4.d(str3);
                        return;
                    }
                    xx4Var2.a = bitmap2;
                    ?? r0 = xx4Var2.d;
                    if (iArr4 == null) {
                        r0.setShader(null);
                        xx4Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        xx4Var2.e = linearGradient;
                        r0.setShader(linearGradient);
                    }
                    xx4Var2.h();
                    xx4Var2.invalidate();
                    return;
                }
                return;
            case 6:
                ay4 ay4Var = (ay4) this.b;
                TLObject tLObject = (TLObject) this.c;
                mj7 mj7Var = (mj7) this.d;
                ay4Var.r = true;
                ay4Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    mj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    mj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    am7.a0(ay4Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    ay4Var.E();
                    return;
                }
                return;
            case 7:
                ((im1) this.c).o(((h05) this.b).a, ((TLRPC.TL_messageActionGiftCode) this.d).slug);
                return;
            case 8:
                u25 u25Var = (u25) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (TextUtils.equals(u25Var.g2, (String) this.c)) {
                    u25Var.h2 = -1;
                    u25Var.b2.clear();
                    u25Var.c2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        mj7 s1 = mj7.s1(u25Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        u25Var.T0(tL_contacts_found.my_results, hashSet);
                        u25Var.T0(tL_contacts_found.results, hashSet);
                    }
                    u25Var.e2.O(true);
                    return;
                }
                return;
            case 9:
                c cVar = (c) this.b;
                s85 s85Var = (s85) this.d;
                if (cVar.R.get((String) this.c) == s85Var) {
                    s85Var.e = true;
                    ArrayList arrayList = s85Var.f;
                    cVar.C0(s85Var);
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        ((zmc) obj2).a(s85Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) this.b;
                Exception exc = (Exception) this.c;
                smc smcVar = (smc) this.d;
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
                    smcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                smcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((ab5) this.b).f = false;
                ((bi3) this.c).a((String) this.d);
                return;
            case 12:
                fb5 fb5Var = (fb5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                fb5Var.getClass();
                g82 g82Var = new g82((zmc) this.d, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!fb5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        g82Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rd rdVar = new rd(fb5Var, tonconnectsession, g82Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        rdVar.a(null);
                        return;
                    } else {
                        fb5Var.b.E0(new pj4(fb5Var, rdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                g82Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((xg2) this.b).a((TL_wallet.inputTonConnectOauthSession) this.c, (String) this.d);
                return;
            case 14:
                bb5 bb5Var = (bb5) this.c;
                o61 o61Var = (o61) this.d;
                if (!((ol3) this.b).canScrollVertically(1)) {
                    bb5Var.p = true;
                }
                if (bb5Var.p && !bb5Var.m && !bb5Var.n) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 15:
                fb5 fb5Var2 = (fb5) this.b;
                rd rdVar2 = (rd) this.c;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.d;
                c cVar2 = fb5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new xn1(fb5Var2, rdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    rdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                fb5 fb5Var3 = (fb5) this.b;
                ab5 ab5Var = (ab5) this.c;
                fb5Var3.getClass();
                bi3 bi3Var = new bi3((ta5) this.d, (byte) 16);
                TL_wallet.tonConnectSession tonconnectsession3 = ab5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (ab5Var.f) {
                        bi3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    ab5Var.f = true;
                    fb5Var3.b.E0(new kp1(fb5Var3, ab5Var, bi3Var, tonconnectsession3, (byte) 29));
                    return;
                }
                bi3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                rb5 rb5Var = (rb5) this.d;
                ub5.a.remove((pu) this.b);
                if (!zArr[0]) {
                    zArr[0] = true;
                    m41.c0(ii6.M0(2131742416, null));
                    rb5Var.a();
                    return;
                }
                return;
            case 18:
                tb5 tb5Var = (tb5) this.b;
                o61 o61Var2 = (o61) this.c;
                o61 o61Var3 = (o61) this.d;
                boolean a = tb5Var.a();
                if (!a && !tb5Var.d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                o61Var2.setEnabled(z2);
                if (!a && !tb5Var.d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                o61Var3.setEnabled(z3);
                return;
            case 19:
                yb5 yb5Var = (yb5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (tL_error != null) {
                    yb5Var.a.b(false);
                    m41.e0(tL_error);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    yb5Var.a.b(false);
                    l4c.x(null, 2131743437, m41.b0(yb5Var), null);
                    return;
                } else {
                    yb5Var.finishFragment();
                    return;
                }
            case 20:
                xh5 xh5Var = (xh5) this.b;
                wg5 wg5Var = (wg5) this.c;
                wg5 wg5Var2 = (wg5) this.d;
                ValueAnimator valueAnimator = xh5Var.O0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                wg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new vh5(xh5Var, wg5Var, (byte) 3)).setDuration(100L).start();
                if (wg5Var2 != null) {
                    wg5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new ug5(wg5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 21:
                aj5 aj5Var = (aj5) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                cj5 cj5Var = aj5Var.J;
                q4a q4aVar = aj5Var.f;
                if (aj5Var.n) {
                    aj5Var.h = null;
                    aj5Var.d = arrayList2;
                    aj5Var.e = arrayList3;
                    q4aVar.f(arrayList2, null);
                    cj5Var.v0(aj5Var.I);
                    aj5Var.f();
                    if (aj5Var.n && !q4aVar.e() && aj5Var.b() == 0) {
                        cj5Var.s.e(false, true);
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
                    if (ln0.n(w11Var.c, str5) || ((b9dVar = w11Var.d) != null && (ln0.n(b9dVar.c, str5) || ln0.n(w11Var.d.d, str5)))) {
                        arrayList5.add(w11Var);
                    }
                }
                bm.f3(new sj5(ln0Var, arrayList5, (byte) 3));
                return;
            case 23:
                String str6 = (String) this.c;
                hf4 hf4Var = (hf4) this.d;
                st5 st5Var = ((ct5) this.b).b;
                HashMap hashMap2 = st5Var.h;
                ?? r4 = st5Var.i;
                gt5 gt5Var = (gt5) hashMap2.remove(str6);
                if (gt5Var != null) {
                    ArrayList arrayList6 = gt5Var.v;
                    st5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) gt5Var.x.get(i9);
                        String str8 = (String) gt5Var.y.get(i9);
                        int intValue = ((Integer) gt5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) gt5Var.w.get(i9)).intValue();
                        gt5 gt5Var2 = (gt5) r4.get(str7);
                        if (gt5Var2 == null) {
                            gt5Var2 = new gt5(st5Var);
                            gt5Var2.a = gt5Var.a;
                            gt5Var2.h = gt5Var.h;
                            gt5Var2.o = gt5Var.o;
                            gt5Var2.p = hf4Var.e();
                            gt5Var2.j = gt5Var.j;
                            gt5Var2.c = gt5Var.c;
                            gt5Var2.d = str7;
                            gt5Var2.i = gt5Var.i;
                            gt5Var2.m = intValue;
                            gt5Var2.g = gt5Var.g;
                            gt5Var2.r = gt5Var.r;
                            gt5Var2.u = new ht5(st5Var, gt5Var2);
                            gt5Var2.f = str8;
                            gt5Var2.l = gt5Var.l;
                            gt5Var2.n = gt5Var.n;
                            r4.put(str7, gt5Var2);
                            st5Var.j.add(st5.j(str7));
                            arrayList7.add(gt5Var2.u);
                        }
                        gt5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        ht5 ht5Var = (ht5) arrayList7.get(i10);
                        gt5 gt5Var3 = ht5Var.c;
                        if (gt5Var3.m == 1) {
                            st5Var.q.b(ht5Var);
                        } else {
                            jz2 jz2Var = st5Var.p;
                            boolean z4 = gt5Var3.a;
                            if (!z4) {
                                jz2Var.getClass();
                                ht5Var = new xr3(z4 ? 1 : 0, ht5Var);
                            }
                            ((wr3) jz2Var.b).execute(ht5Var);
                        }
                    }
                    return;
                }
                return;
            case 24:
                ((ht5) this.b).c.c((Drawable) this.c, (String) this.d);
                return;
            case 25:
                jy5 jy5Var = (jy5) this.b;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) this.c;
                String str9 = (String) this.d;
                if (!jy5Var.N) {
                    jy5Var.f.setText(tL_langPackString.value);
                    mj7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 26:
                qy5 qy5Var = (qy5) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                if (qy5Var.h) {
                    qy5Var.d = arrayList8;
                    qy5Var.e = arrayList9;
                    qy5Var.f();
                    qy5Var.n.r.e(false, true);
                    return;
                }
                return;
            case 27:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) this.c).id);
                ((e) this.d).presentFragment(new ProfileActivity(bundle, null));
                ((mz5) this.b).b2 = true;
                return;
            case 28:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                hz5 hz5Var = ((gz5) this.b).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    mz5 mz5Var = hz5Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = mz5Var.j1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (mz5Var.Z1 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = mz5Var.j1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        am7.a0(mz5Var.a).A1(mz5Var.j1.invitesCount, mz5Var.W1);
                    }
                    yg1 yg1Var = mz5Var.Z1;
                    if (yg1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = mz5Var.h1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ih1 ih1Var = yg1Var.a;
                        ArrayList arrayList10 = ih1Var.q0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = glc.h(ih1Var.getAccountInstance().a).n;
                        i4 = ((e) ih1Var).currentAccount;
                        if (new bb7(i4, tL_channelAdminLogEvent, ih1Var.p0, ih1Var.o0, ih1Var.f, ih1Var.U, true).U != bc2.y) {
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
                xz5 xz5Var = (xz5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                if (tL_error3 == null) {
                    xz5Var.p2 = (TLRPC.TL_chatInviteExported) tLObject5;
                    TLRPC.ChatFull N0 = mj7.s1(xz5Var.a).N0(xz5Var.l2);
                    if (N0 != null) {
                        N0.exported_invite = xz5Var.p2;
                    }
                    if (xz5Var.p2.link != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xz5Var.p2.link));
                        m41.j(xz5Var.g2).j();
                        xz5Var.dismiss();
                    } else {
                        return;
                    }
                }
                xz5Var.o2 = false;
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
