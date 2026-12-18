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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class dn4 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dn4(c cVar, WalletEngine2.ImportedWalletProof importedWalletProof, Exception exc, rvc rvcVar) {
        this.a = (byte) 10;
        this.b = importedWalletProof;
        this.c = exc;
        this.d = rvcVar;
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
        kjd kjdVar;
        int i4;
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
        int i5 = 0;
        r8 = false;
        boolean z2 = false;
        r8 = false;
        r8 = false;
        boolean z3 = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                gn4 gn4Var = (gn4) obj3;
                Bitmap[] bitmapArr = (Bitmap[]) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                ln4 ln4Var = gn4Var.N;
                int[] iArr3 = ln4Var.U0;
                if (iArr3 != null) {
                    i = iArr3[(!ln4Var.g1 ? 1 : 0) == true ? 1 : 0];
                } else {
                    i = 0;
                }
                GLES20.glBindFramebuffer(36160, i);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, ln4Var.g(!gn4Var.X ? 1 : 0), 0);
                GLES20.glClear(0);
                int i6 = gn4Var.Y;
                if (i6 != 0 && (i2 = gn4Var.Z) != 0) {
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i2) << 2);
                    GLES20.glReadPixels(0, 0, gn4Var.Y, gn4Var.Z, 6408, 5121, allocateDirect);
                    bitmap = Bitmap.createBitmap(gn4Var.Y, gn4Var.Z, Bitmap.Config.ARGB_8888);
                    bitmap.copyPixelsFromBuffer(allocateDirect);
                }
                bitmapArr[0] = bitmap;
                countDownLatch.countDown();
                GLES20.glBindFramebuffer(36160, 0);
                GLES20.glClear(0);
                return;
            case 1:
                ee eeVar = (ee) obj2;
                ko7 ko7Var = (ko7) obj;
                FiltersSetupActivity filtersSetupActivity = ((zo4) obj3).e;
                if (eeVar != null) {
                    try {
                        eeVar.dismiss();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                filtersSetupActivity.getMessagesController().t4(ko7Var);
                sr7 messagesStorage = filtersSetupActivity.getMessagesStorage();
                messagesStorage.a.b(new dq7(messagesStorage, ko7Var, (byte) 6));
                return;
            case 2:
                jv4 jv4Var = (jv4) obj3;
                jv4Var.t2 = -1;
                w41 I = d51.b0((e) obj2).I(2131624067, on6.a0(null, null, 2131750617, jv4Var.W1), on6.G(((ArrayList) obj).size(), "FolderLinkDeletedSubtitle", new Object[0]));
                I.j = 5000;
                I.j();
                jv4Var.u2 = true;
                jv4Var.dismiss();
                jv4Var.q1.getMessagesController().i2(jv4Var.S1);
                return;
            case 3:
                jv4 jv4Var2 = (jv4) obj3;
                jv4Var2.t2 = jv4Var2.q1.getConnectionsManager().sendRequest((TLObject) obj2, new i24(jv4Var2, (Pair) obj, (byte) 6));
                return;
            case 4:
                a25 a25Var = (a25) obj3;
                String str2 = (String) obj;
                float f = a25Var.O;
                if (obj2 != null) {
                    int min = (int) Math.min(cm.q.x / 3.0f, cm.M(330.0f));
                    if (obj2 instanceof p07) {
                        p07 p07Var = (p07) obj2;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        a25Var.c(p07Var, options);
                        aqb.B(options, min);
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        options.inDither = true;
                        options.inJustDecodeBounds = false;
                        Bitmap c = a25Var.c(p07Var, options);
                        if (c != null && c.getHeight() / c.getWidth() < f) {
                            if (p07Var.T == 0 && p07Var.U == 0 && !c.isRecycled()) {
                                iArr2 = l5f.b(c, true);
                                p07Var.T = iArr2[0];
                                p07Var.U = iArr2[1];
                            } else {
                                int i7 = p07Var.T;
                                if (i7 != 0 && (i3 = p07Var.U) != 0) {
                                    iArr2 = new int[]{i7, i3};
                                }
                            }
                        }
                        iArr = iArr2;
                        decodeFile = c;
                    } else if ((obj2 instanceof aqb) && (file = ((aqb) obj2).O0) != null) {
                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                        options2.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(file.getPath(), options2);
                        aqb.B(options2, min);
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
                cm.f3(new dn4(a25Var, str2, pair, (byte) 5));
                return;
            case 5:
                a25 a25Var2 = (a25) obj3;
                String str3 = (String) obj2;
                Pair pair2 = (Pair) obj;
                Bitmap bitmap2 = (Bitmap) pair2.first;
                int[] iArr4 = (int[]) pair2.second;
                if (bitmap2 != null) {
                    if (str3 != null) {
                        a25.j0.put(str3, bitmap2);
                        HashMap hashMap = a25.i0;
                        Integer num = (Integer) hashMap.get(str3);
                        if (num != null) {
                            hashMap.put(str3, Integer.valueOf(num.intValue() + 1));
                        } else {
                            hashMap.put(str3, 1);
                        }
                    }
                    if (!TextUtils.equals(str3, a25Var2.V)) {
                        a25.d(str3);
                        return;
                    }
                    a25Var2.a = bitmap2;
                    ?? r1 = a25Var2.d;
                    if (iArr4 == null) {
                        r1.setShader(null);
                        a25Var2.e = null;
                    } else {
                        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr4, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                        a25Var2.e = linearGradient;
                        r1.setShader(linearGradient);
                    }
                    a25Var2.h();
                    a25Var2.invalidate();
                    return;
                }
                return;
            case 6:
                d25 d25Var = (d25) obj3;
                TLObject tLObject = (TLObject) obj2;
                ep7 ep7Var = (ep7) obj;
                d25Var.r = true;
                d25Var.d = false;
                if (tLObject instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                    ep7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ep7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    sr7.a0(d25Var.x.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                    d25Var.E();
                    return;
                }
                return;
            case 7:
                ((en1) obj2).n(((k45) obj3).a, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                return;
            case 8:
                y65 y65Var = (y65) obj3;
                TLObject tLObject2 = (TLObject) obj;
                if (TextUtils.equals(y65Var.j2, (String) obj2)) {
                    y65Var.k2 = -1;
                    y65Var.e2.clear();
                    y65Var.f2.clear();
                    if (tLObject2 instanceof TLRPC.TL_contacts_found) {
                        TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject2;
                        ep7 s1 = ep7.s1(y65Var.a);
                        s1.k4(tL_contacts_found.users, false);
                        s1.d4(tL_contacts_found.chats, false);
                        HashSet hashSet = new HashSet();
                        y65Var.T0(tL_contacts_found.my_results, hashSet);
                        y65Var.T0(tL_contacts_found.results, hashSet);
                    }
                    y65Var.h2.O(true);
                    return;
                }
                return;
            case 9:
                c cVar = (c) obj3;
                id5 id5Var = (id5) obj;
                if (cVar.R.get((String) obj2) == id5Var) {
                    id5Var.e = true;
                    ArrayList arrayList = id5Var.f;
                    cVar.C0(id5Var);
                    int size = arrayList.size();
                    while (i5 < size) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        ((yvc) obj4).a(id5Var);
                    }
                    arrayList.clear();
                    cVar.W();
                    return;
                }
                return;
            case 10:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj3;
                Exception exc = (Exception) obj2;
                rvc rvcVar = (rvc) obj;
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
                    rvcVar.a(null, str4);
                    return;
                }
                c.S("proof done");
                rvcVar.a(importedWalletProof, null);
                return;
            case 11:
                ((rf5) obj3).f = false;
                ((gp3) obj2).a((String) obj);
                return;
            case 12:
                wf5 wf5Var = (wf5) obj3;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj2;
                wf5Var.getClass();
                j92 j92Var = new j92((yvc) obj, (byte) 2);
                if (tonconnectsession != null && tonconnectsession.dapp_client_id != null && tonconnectsession.client_id != null && tonconnectsession.nonce != null) {
                    if (!wf5Var.c.add(Long.valueOf(tonconnectsession.id))) {
                        j92Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    sd sdVar = new sd(wf5Var, tonconnectsession, j92Var, (byte) 22);
                    if (tonconnectsession.closed) {
                        sdVar.a(null);
                        return;
                    } else {
                        wf5Var.b.E0(new dn4(wf5Var, sdVar, tonconnectsession, (byte) 15));
                        return;
                    }
                }
                j92Var.a("Missing TON Connect session data");
                return;
            case 13:
                ((ai2) obj3).a((TL_wallet.inputTonConnectOauthSession) obj2, (String) obj);
                return;
            case 14:
                sf5 sf5Var = (sf5) obj2;
                f71 f71Var = (f71) obj;
                if (!((bo3) obj3).canScrollVertically(1)) {
                    sf5Var.p = true;
                }
                if (sf5Var.p && !sf5Var.m && !sf5Var.n) {
                    z3 = true;
                }
                f71Var.setEnabled(z3);
                return;
            case 15:
                wf5 wf5Var2 = (wf5) obj3;
                sd sdVar2 = (sd) obj2;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                c cVar2 = wf5Var2.b;
                String y = cVar2.y();
                byte[] E = cVar2.E();
                if (E != null) {
                    bArr = (byte[]) E.clone();
                }
                byte[] bArr2 = bArr;
                if (y != null && bArr2 != null) {
                    cVar2.F(true, false, false, new so1(wf5Var2, sdVar2, tonconnectsession2, y, bArr2, (byte) 5));
                    return;
                } else {
                    sdVar2.a("Wallet is not ready");
                    return;
                }
            case 16:
                wf5 wf5Var3 = (wf5) obj3;
                rf5 rf5Var = (rf5) obj2;
                wf5Var3.getClass();
                gp3 gp3Var = new gp3((kf5) obj, (byte) 15);
                TL_wallet.tonConnectSession tonconnectsession3 = rf5Var.e;
                if (!tonconnectsession3.closed && !tonconnectsession3.closing && tonconnectsession3.manifest_error == null && tonconnectsession3.manifest != null) {
                    if (rf5Var.f) {
                        gp3Var.a("A TON Connect operation is already in progress");
                        return;
                    }
                    rf5Var.f = true;
                    wf5Var3.b.E0(new eq1(wf5Var3, rf5Var, gp3Var, tonconnectsession3, (byte) 29));
                    return;
                }
                gp3Var.a("The dApp manifest is unavailable or the session is closed");
                return;
            case 17:
                boolean[] zArr = (boolean[]) obj2;
                jg5 jg5Var = (jg5) obj;
                mg5.a.remove((ru) obj3);
                if (!zArr[0]) {
                    zArr[0] = true;
                    d51.c0(on6.M0(2131742378, null));
                    jg5Var.a();
                    return;
                }
                return;
            case 18:
                lg5 lg5Var = (lg5) obj3;
                f71 f71Var2 = (f71) obj2;
                f71 f71Var3 = (f71) obj;
                boolean a = lg5Var.a();
                if (!a && !lg5Var.d) {
                    z = true;
                } else {
                    z = false;
                }
                f71Var2.setEnabled(z);
                if (!a && !lg5Var.d) {
                    z2 = true;
                }
                f71Var3.setEnabled(z2);
                return;
            case 19:
                qg5 qg5Var = (qg5) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject3 = (TLObject) obj;
                if (tL_error != null) {
                    qg5Var.a.b(false);
                    d51.e0(tL_error);
                    return;
                } else if (tLObject3 instanceof TLRPC.TL_boolFalse) {
                    qg5Var.a.b(false);
                    cyb.v(null, 2131743401, d51.b0(qg5Var), null);
                    return;
                } else {
                    qg5Var.finishFragment();
                    return;
                }
            case 20:
                sm5 sm5Var = (sm5) obj3;
                rl5 rl5Var = (rl5) obj2;
                rl5 rl5Var2 = (rl5) obj;
                ValueAnimator valueAnimator = sm5Var.R0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                rl5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qm5(sm5Var, rl5Var, (byte) 3)).setDuration(100L).start();
                if (rl5Var2 != null) {
                    rl5Var2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).setListener(new pl5(rl5Var2, (byte) 3)).start();
                    return;
                }
                return;
            case 21:
                vn5 vn5Var = (vn5) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                xn5 xn5Var = vn5Var.M;
                ica icaVar = vn5Var.f;
                if (vn5Var.n) {
                    vn5Var.h = null;
                    vn5Var.d = arrayList2;
                    vn5Var.e = arrayList3;
                    icaVar.f(arrayList2, null);
                    xn5Var.C0(vn5Var.L);
                    vn5Var.f();
                    if (vn5Var.n && !icaVar.e() && vn5Var.b() == 0) {
                        xn5Var.s.e(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                co0 co0Var = (co0) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = new ArrayList();
                for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                    n21 n21Var = (n21) arrayList4.get(i8);
                    if (co0.n(n21Var.c, str5) || ((kjdVar = n21Var.d) != null && (co0.n(kjdVar.c, str5) || co0.n(n21Var.d.d, str5)))) {
                        arrayList5.add(n21Var);
                    }
                }
                cm.f3(new dg5(co0Var, arrayList5, (byte) 10));
                return;
            case 23:
                ((kx5) obj3).a.a((Bitmap) obj2, (ew4) obj);
                return;
            case 24:
                String str6 = (String) obj2;
                ui4 ui4Var = (ui4) obj;
                py5 py5Var = ((zx5) obj3).b;
                HashMap hashMap2 = py5Var.h;
                ?? r2 = py5Var.i;
                dy5 dy5Var = (dy5) hashMap2.remove(str6);
                if (dy5Var != null) {
                    ArrayList arrayList6 = dy5Var.v;
                    py5Var.g.remove(str6);
                    ArrayList arrayList7 = new ArrayList();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        String str7 = (String) dy5Var.x.get(i9);
                        String str8 = (String) dy5Var.y.get(i9);
                        int intValue = ((Integer) dy5Var.z.get(i9)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList6.get(i9);
                        int intValue2 = ((Integer) dy5Var.w.get(i9)).intValue();
                        dy5 dy5Var2 = (dy5) r2.get(str7);
                        if (dy5Var2 == null) {
                            dy5Var2 = new dy5(py5Var);
                            dy5Var2.a = dy5Var.a;
                            dy5Var2.h = dy5Var.h;
                            dy5Var2.o = dy5Var.o;
                            dy5Var2.p = ui4Var.e();
                            dy5Var2.j = dy5Var.j;
                            dy5Var2.c = dy5Var.c;
                            dy5Var2.d = str7;
                            dy5Var2.i = dy5Var.i;
                            dy5Var2.m = intValue;
                            dy5Var2.g = dy5Var.g;
                            dy5Var2.r = dy5Var.r;
                            dy5Var2.u = new ey5(py5Var, dy5Var2);
                            dy5Var2.f = str8;
                            dy5Var2.l = dy5Var.l;
                            dy5Var2.n = dy5Var.n;
                            r2.put(str7, dy5Var2);
                            py5Var.j.add(py5.j(str7));
                            arrayList7.add(dy5Var2.u);
                        }
                        dy5Var2.a(imageReceiver, str7, str8, intValue, intValue2);
                    }
                    for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                        ey5 ey5Var = (ey5) arrayList7.get(i10);
                        dy5 dy5Var3 = ey5Var.c;
                        if (dy5Var3.m == 1) {
                            py5Var.q.b(ey5Var);
                        } else {
                            o03 o03Var = py5Var.p;
                            boolean z4 = dy5Var3.a;
                            if (!z4) {
                                o03Var.getClass();
                                ey5Var = new mu3(z4 ? 1 : 0, ey5Var);
                            }
                            ((lu3) o03Var.b).execute(ey5Var);
                        }
                    }
                    return;
                }
                return;
            case 25:
                ((ey5) obj3).c.c((Drawable) obj2, (String) obj);
                return;
            case 26:
                o36 o36Var = (o36) obj3;
                TLRPC.TL_langPackString tL_langPackString = (TLRPC.TL_langPackString) obj2;
                String str9 = (String) obj;
                if (!o36Var.Q) {
                    o36Var.f.setText(tL_langPackString.value);
                    ep7.e1().edit().putString("language_showed2", str9.toLowerCase()).apply();
                    return;
                }
                return;
            case 27:
                v36 v36Var = (v36) obj3;
                ArrayList arrayList8 = (ArrayList) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                if (v36Var.h) {
                    v36Var.d = arrayList8;
                    v36Var.e = arrayList9;
                    v36Var.f();
                    v36Var.n.r.e(false, true);
                    return;
                }
                return;
            case 28:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ((TLRPC.User) obj2).id);
                ((e) obj).presentFragment(new ProfileActivity(bundle, null));
                ((r46) obj3).e2 = true;
                return;
            default:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                TLObject tLObject4 = (TLObject) obj;
                m46 m46Var = ((l46) obj3).a;
                if (tL_error2 == null) {
                    boolean z5 = tLObject4 instanceof TLRPC.TL_messages_exportedChatInviteReplaced;
                    r46 r46Var = m46Var.c;
                    if (z5) {
                        TLRPC.TL_messages_exportedChatInviteReplaced tL_messages_exportedChatInviteReplaced = (TLRPC.TL_messages_exportedChatInviteReplaced) tLObject4;
                        TLRPC.ChatFull chatFull = r46Var.m1;
                        if (chatFull != null) {
                            chatFull.exported_invite = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInviteReplaced.new_invite;
                        }
                        if (r46Var.c2 != null) {
                            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
                            return;
                        }
                        return;
                    }
                    TLRPC.ChatFull chatFull2 = r46Var.m1;
                    if (chatFull2 != null) {
                        int i11 = chatFull2.invitesCount - 1;
                        chatFull2.invitesCount = i11;
                        if (i11 < 0) {
                            chatFull2.invitesCount = 0;
                        }
                        sr7.a0(r46Var.a).A1(r46Var.m1.invitesCount, r46Var.Z1);
                    }
                    sh1 sh1Var = r46Var.c2;
                    if (sh1Var != null) {
                        TLRPC.TL_chatInviteExported tL_chatInviteExported2 = r46Var.k1;
                        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
                        ci1 ci1Var = sh1Var.a;
                        ArrayList arrayList10 = ci1Var.t0;
                        int size2 = arrayList10.size();
                        tL_chatInviteExported2.revoked = true;
                        TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke tL_channelAdminLogEventActionExportedInviteRevoke = new TLRPC.TL_channelAdminLogEventActionExportedInviteRevoke();
                        tL_channelAdminLogEventActionExportedInviteRevoke.invite = tL_chatInviteExported2;
                        tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteRevoke;
                        tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
                        tL_channelAdminLogEvent.user_id = ztc.h(ci1Var.getAccountInstance().a).n;
                        i4 = ((e) ci1Var).currentAccount;
                        if (new ug7(i4, tL_channelAdminLogEvent, ci1Var.s0, ci1Var.r0, ci1Var.f, ci1Var.X, true).U != ed2.y) {
                            ci1Var.W0();
                            int size3 = arrayList10.size() - size2;
                            if (size3 > 0) {
                                ci1Var.H0.N = true;
                                zh1 zh1Var = ci1Var.I;
                                zh1Var.p(zh1Var.h, size3);
                                ci1Var.g1();
                            }
                            ci1Var.D0.remove(tL_chatInviteExported2.link);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dn4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
