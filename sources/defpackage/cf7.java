package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cf7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public cf7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        qzc qzcVar;
        gj7 gj7Var;
        u41 Y;
        SpannableStringBuilder X2;
        SpannableStringBuilder X22;
        boolean z2;
        hx0 hx0Var;
        byte b = this.a;
        hqb hqbVar = hqb.boolTrue;
        qzc qzcVar2 = null;
        boolean z3 = true;
        int i = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var2 = (gj7) obj4;
                fid fidVar = (fid) obj3;
                xo6 xo6Var = (xo6) obj2;
                xo6 xo6Var2 = (xo6) obj;
                if (!fidVar.new_messages.isEmpty() || !fidVar.new_encrypted_messages.isEmpty()) {
                    xo6 xo6Var3 = new xo6();
                    for (int i2 = 0; i2 < fidVar.new_encrypted_messages.size(); i2++) {
                        ArrayList g = gj7Var2.getSecretChatHelper().g(fidVar.new_encrypted_messages.get(i2));
                        if (g != null && !g.isEmpty()) {
                            fidVar.new_messages.addAll(g);
                        }
                    }
                    xt5.T(fidVar.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = gj7Var2.getUserConfig().e();
                    for (int i3 = 0; i3 < fidVar.new_messages.size(); i3++) {
                        TLRPC.Message message = fidVar.new_messages.get(i3);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            xa7.E0(message);
                            if (!fj3.B(message.dialog_id)) {
                                ibc ibcVar = message.action;
                                if ((ibcVar instanceof wbc) && (qzcVar = (qzc) xo6Var.f(ibcVar.user_id)) != null && qzcVar.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                ibc ibcVar2 = message.action;
                                if (!(ibcVar2 instanceof ecc) && !(ibcVar2 instanceof obc)) {
                                    if (message.out) {
                                        concurrentHashMap = gj7Var2.V;
                                    } else {
                                        concurrentHashMap = gj7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(gj7Var2.getMessagesStorage().V(message.dialog_id, message.out));
                                        concurrentHashMap.put(Long.valueOf(message.dialog_id), num);
                                    }
                                    if (num.intValue() < message.id) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    message.unread = z;
                                } else {
                                    message.unread = false;
                                    message.media_unread = false;
                                }
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = false;
                                message.media_unread = false;
                                message.out = true;
                            }
                            boolean contains = gj7Var2.q0.contains(Long.valueOf(j));
                            xa7 xa7Var = new xa7(gj7Var2.currentAccount, message, xo6Var, xo6Var2, contains, contains);
                            TLRPC.Message message2 = xa7Var.k;
                            if ((!message2.out || message2.from_scheduled) && xa7Var.S4()) {
                                arrayList.add(xa7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) xo6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                xo6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(xa7Var);
                        }
                    }
                    gj7Var2.getMessagesStorage().a.b(new t47(gj7Var2, arrayList, fidVar, xo6Var3));
                    gj7Var2.getSecretChatHelper().m();
                }
                if (!fidVar.other_updates.isEmpty()) {
                    gj7Var = gj7Var2;
                    gj7Var.e4(fidVar.other_updates, fidVar.users, fidVar.chats, true, 0);
                } else {
                    gj7Var = gj7Var2;
                }
                if (fidVar instanceof gid) {
                    gj7Var.d2 = false;
                    gj7Var.getMessagesStorage().Q1(fidVar.state.seq);
                    gj7Var.getMessagesStorage().N1(fidVar.state.date);
                    gj7Var.getMessagesStorage().O1(fidVar.state.pts);
                    gj7Var.getMessagesStorage().P1(fidVar.state.qts);
                    tg4.b("received difference: isUpdating = false");
                    gj7Var.getConnectionsManager().setIsUpdating(false);
                    while (i < 3) {
                        gj7Var.g4(i, 1);
                        i++;
                    }
                } else if (fidVar instanceof iid) {
                    gj7Var.getMessagesStorage().N1(fidVar.intermediate_state.date);
                    gj7Var.getMessagesStorage().O1(fidVar.intermediate_state.pts);
                    gj7Var.getMessagesStorage().P1(fidVar.intermediate_state.qts);
                } else if (fidVar instanceof hid) {
                    gj7Var.d2 = false;
                    gj7Var.getMessagesStorage().Q1(fidVar.seq);
                    gj7Var.getMessagesStorage().N1(fidVar.date);
                    gj7Var.getConnectionsManager().setIsUpdating(false);
                    tg4.b("received differenceEmpty: isUpdating = false");
                    while (i < 3) {
                        gj7Var.g4(i, 1);
                        i++;
                    }
                }
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                messagesStorage2.J();
                int i4 = messagesStorage2.w;
                xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                messagesStorage3.J();
                int i5 = messagesStorage3.r;
                xl7 messagesStorage4 = gj7Var.getMessagesStorage();
                messagesStorage4.J();
                int i6 = messagesStorage4.n;
                xl7 messagesStorage5 = gj7Var.getMessagesStorage();
                messagesStorage5.J();
                messagesStorage.F1(i4, i5, i6, messagesStorage5.s);
                if (y21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    xl7 messagesStorage6 = gj7Var.getMessagesStorage();
                    messagesStorage6.J();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    xl7 messagesStorage7 = gj7Var.getMessagesStorage();
                    messagesStorage7.J();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    xl7 messagesStorage8 = gj7Var.getMessagesStorage();
                    messagesStorage8.J();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(fidVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(fidVar.users.size());
                    sb.append(" chats = ");
                    sb.append(fidVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(fidVar.other_updates.size());
                    tg4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                gj7 gj7Var3 = (gj7) obj4;
                qk.c0(gj7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (dqd) obj, new Object[0]);
                gj7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                gj7 gj7Var4 = (gj7) obj4;
                qk.c0(gj7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (zvd) obj, new Object[0]);
                gj7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                qk.c0(((gj7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (uwd) obj, Boolean.FALSE);
                return;
            case 4:
                sea seaVar = (sea) obj;
                if (sr0.b(((vfa) obj4).currentAccount).a((gxd) obj3, (ArrayList) obj2, seaVar)) {
                    seaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((npb) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (wie) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ki6.M0(2131748145, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i7 = 0;
                while (true) {
                    if (i7 < iArr.length) {
                        if (iArr2[0] == iArr[i7]) {
                            spannableStringBuilder.append((CharSequence) strArr[i7]);
                            spannableStringBuilder.setSpan(new a3f(nm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i7++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (b6f.h(b6f.w0).p()) {
                    so2 so2Var = new so2(2131230877, 0);
                    so2Var.K = 0.7f;
                    so2Var.r = nm.M(-1.33f);
                    so2Var.s = nm.M(0.0f);
                    so2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    so2 so2Var2 = new so2(2131231990, 0);
                    so2Var2.K = 0.7f;
                    so2Var2.r = nm.M(-1.33f);
                    so2Var2.s = nm.M(0.0f);
                    so2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(so2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                pk pkVar = (pk) obj4;
                ta taVar = (ta) obj3;
                ze[] zeVarArr = (ze[]) obj2;
                View view = (View) obj;
                String trim = pkVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    taVar.a(lowerCase);
                    ze zeVar = zeVarArr[0];
                    if (zeVar != null) {
                        zeVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                nm.E3(pkVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                r61[] r61VarArr = (r61[]) obj3;
                y59 y59Var = (y59) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    jy6 jy6Var = new jy6(zArr, r61VarArr, y59Var, (byte) 8);
                    SharedPreferences g1 = gj7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        jy6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = ki6.M0(2131746172, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = ki6.M0(2131746171, null);
                    alertDialog$Builder.j(ki6.M0(2131746309, null), new n(g1, jy6Var, (byte) 11));
                    vs8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                d8f d8fVar = (d8f) obj3;
                TLObject tLObject = (TLObject) obj2;
                d8f d8fVar2 = (d8f) obj;
                if (tL_error != null) {
                    d8fVar.a(tL_error);
                    return;
                } else if (tLObject instanceof ved) {
                    d8fVar2.a((ved) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                hq0 hq0Var = (hq0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                zp0 zp0Var = (zp0) obj;
                ArrayList arrayList3 = hq0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    hq0Var.p0 = (byte) 20;
                    zgd zgdVar = (zgd) tLObject2;
                    gj7.w1(hq0Var.W).q4(zgdVar.users, false);
                    hq0Var.o0 = zgdVar.next_offset;
                    arrayList3.addAll(zgdVar.boosts);
                    int size = arrayList3.size();
                    int i8 = 0;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj5 = arrayList3.get(i9);
                        i9++;
                        int i10 = ((TL_stories.Boost) obj5).multiplier;
                        if (i10 <= 0) {
                            i10 = 1;
                        }
                        i8 += i10;
                    }
                    hq0Var.f0 = Math.max(0, zgdVar.count - i8);
                    hq0Var.e0 = (TextUtils.isEmpty(zgdVar.next_offset) || hq0Var.f0 <= 0) ? false : false;
                    hq0Var.r0 = zgdVar.count;
                    if (zp0Var != null) {
                        zp0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                hq0 hq0Var2 = (hq0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                zp0 zp0Var2 = (zp0) obj;
                ArrayList arrayList4 = hq0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    hq0Var2.q0 = (byte) 20;
                    zgd zgdVar2 = (zgd) tLObject3;
                    gj7.w1(hq0Var2.W).q4(zgdVar2.users, false);
                    hq0Var2.n0 = zgdVar2.next_offset;
                    arrayList4.addAll(zgdVar2.boosts);
                    int size2 = arrayList4.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj6 = arrayList4.get(i12);
                        i12++;
                        int i13 = ((TL_stories.Boost) obj6).multiplier;
                        if (i13 <= 0) {
                            i13 = 1;
                        }
                        i11 += i13;
                    }
                    hq0Var2.d0 = Math.max(0, zgdVar2.count - i11);
                    hq0Var2.c0 = (TextUtils.isEmpty(zgdVar2.next_offset) || hq0Var2.d0 <= 0) ? false : false;
                    hq0Var2.s0 = zgdVar2.count;
                    if (zp0Var2 != null) {
                        zp0Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    Y = u41.b0(T);
                } else {
                    Y = u41.Y();
                }
                if (emb.d(hqbVar, tLObject4)) {
                    if (arrayList5.size() == 1) {
                        X22 = nm.X2(ki6.a0(null, null, 2131753014, n6f.r((qzc) arrayList5.get(0)), str2));
                    } else {
                        X22 = nm.X2(ki6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, X22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            X2 = nm.X2(ki6.a0(null, null, 2131753010, n6f.r((qzc) arrayList5.get(0)), str2));
                        } else {
                            X2 = nm.X2(ki6.a0(null, null, 2131753009, str2));
                        }
                        Y.t(X2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(nm.X2(ki6.a0(null, null, 2131753008, str2)), null).j();
                return;
            case 13:
                qu0 qu0Var = (qu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                nt0 nt0Var = qu0Var.n;
                ru0 ru0Var = qu0Var.r;
                if (!ru0Var.S) {
                    qu0Var.e = false;
                    if (tLObject5 instanceof ggd) {
                        ggd ggdVar = (ggd) tLObject5;
                        gj7.w1(ru0.t0(ru0Var)).q4(ggdVar.users, false);
                        gj7.w1(ru0.j0(ru0Var)).j4(ggdVar.chats, false);
                        if ((ggdVar.flags & 1) != 0 && ggdVar.next_offset != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && TextUtils.equals(str4, ggdVar.next_offset)) {
                            qu0Var.h = true;
                        } else {
                            qu0Var.b.addAll(ggdVar.history);
                            qu0Var.d = ggdVar.next_offset;
                            qu0Var.f = !z2;
                        }
                    } else {
                        qu0Var.h = true;
                        if (tL_error3 != null) {
                            u41.e0(tL_error3);
                        }
                    }
                    qu0Var.c.j3.O(false);
                    qu0Var.removeCallbacks(nt0Var);
                    qu0Var.post(nt0Var);
                    return;
                }
                return;
            case 14:
                dz0 dz0Var = (dz0) obj2;
                hv0 hv0Var = (hv0) obj;
                ((v61) obj4).setLoading(false);
                if (emb.d(hqbVar, (TLObject) obj3)) {
                    dz0Var.dismiss();
                    hv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                cx0 cx0Var = (cx0) obj4;
                ex0 ex0Var = (ex0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (cx0Var.c && ((hx0Var = cx0Var.U) == null || !hx0Var.m(ex0Var))) {
                    tg4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                cx0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                i61 i61Var = (i61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                wrb wrbVar = (wrb) obj2;
                hx1 hx1Var = (hx1) obj;
                ArrayList arrayList6 = i61Var.b;
                if (tLObject6 instanceof wrb) {
                    wrb wrbVar2 = (wrb) tLObject6;
                    int indexOf = arrayList6.indexOf(wrbVar);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, wrbVar2);
                        yv7.f(i61Var.a).k(128, new Object[0]);
                        if (hx1Var != null) {
                            hx1Var.run();
                        }
                        i61Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                j81 j81Var = (j81) obj4;
                ((u6a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    j81Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                j81 j81Var2 = (j81) obj4;
                long[] jArr = (long[]) obj2;
                i81 i81Var = (i81) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    j81Var2.d.showDialog(i81Var);
                    return;
                }
                return;
            case 19:
                ((da1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((mg1) obj4).r0((ze) obj3, (TLRPC.TL_error) obj2, (nnd) obj);
                return;
            case 23:
                ((ai1) obj4).P0((Context) obj3, (qzc) obj2, (qxb) obj);
                return;
            case 24:
                qxb qxbVar = (qxb) obj4;
                nm.g(qxbVar.url);
                new u41(((dz0) obj3).H, (wie) obj2).I(2131623994, ki6.M0(2131754318, null), nm.X2(ki6.a0(null, null, 2131754319, dc.R0(qxbVar.commission_permille), n6f.r((qzc) obj)))).j();
                return;
            case 25:
                gi1 gi1Var = (gi1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                di1 di1Var = (di1) obj;
                ArrayList arrayList7 = gi1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    gi1Var.Q = (byte) 20;
                    zgd zgdVar3 = (zgd) tLObject7;
                    gj7.w1(gi1Var.b).q4(zgdVar3.users, false);
                    gi1Var.N = zgdVar3.next_offset;
                    arrayList7.addAll(zgdVar3.boosts);
                    int size3 = arrayList7.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < size3) {
                        Object obj7 = arrayList7.get(i15);
                        i15++;
                        int i16 = ((TL_stories.Boost) obj7).multiplier;
                        if (i16 <= 0) {
                            i16 = 1;
                        }
                        i14 += i16;
                    }
                    gi1Var.s = Math.max(0, zgdVar3.count - i14);
                    gi1Var.r = (TextUtils.isEmpty(zgdVar3.next_offset) || gi1Var.s <= 0) ? false : false;
                    gi1Var.S = zgdVar3.count;
                    if (di1Var != null) {
                        di1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                gi1 gi1Var2 = (gi1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                di1 di1Var2 = (di1) obj;
                ArrayList arrayList8 = gi1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    gi1Var2.P = (byte) 20;
                    zgd zgdVar4 = (zgd) tLObject8;
                    gj7.w1(gi1Var2.b).q4(zgdVar4.users, false);
                    gi1Var2.O = zgdVar4.next_offset;
                    arrayList8.addAll(zgdVar4.boosts);
                    int size4 = arrayList8.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size4) {
                        Object obj8 = arrayList8.get(i18);
                        i18++;
                        int i19 = ((TL_stories.Boost) obj8).multiplier;
                        if (i19 <= 0) {
                            i19 = 1;
                        }
                        i17 += i19;
                    }
                    gi1Var2.x = Math.max(0, zgdVar4.count - i17);
                    gi1Var2.w = (TextUtils.isEmpty(zgdVar4.next_offset) || gi1Var2.x <= 0) ? false : false;
                    gi1Var2.R = zgdVar4.count;
                    if (di1Var2 != null) {
                        di1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                yv1 yv1Var = (yv1) obj4;
                e eVar = (e) obj3;
                xa7 xa7Var2 = (xa7) obj2;
                jr5 jr5Var = (jr5) obj;
                if (eVar instanceof uv7) {
                    yv1Var.getNotificationCenter().n((uv7) eVar, 4);
                }
                yv1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", xa7Var2.k.action.channel_id);
                ((ActionBarLayout) jr5Var).b(jr5Var.getFragmentStack().size() - 1, new yv1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                yv1 yv1Var2 = (yv1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                yv0 yv0Var = (yv0) obj;
                ((kr1) obj3).c(false);
                if (tLObject9 instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject9;
                    yv1Var2.getMessagesController().q4(l7dVar.users, false);
                    yv1Var2.getMessagesController().j4(l7dVar.chats, false);
                    long n = fj3.n(l7dVar.peer);
                    if (n >= 0) {
                        qzcVar2 = yv1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                yv0Var.a(qzcVar2);
                return;
            default:
                yv1 yv1Var3 = (yv1) obj4;
                xl7 xl7Var = (xl7) obj;
                pcd pcdVar = (pcd) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !pcdVar.messages.isEmpty()) {
                    int i20 = pcdVar.messages.get(0).id;
                    xa7 xa7Var3 = (xa7) yv1Var3.L6[0].get(i20);
                    xl7Var.a.b(new wj7(xl7Var, i20, yv1Var3.q6, (byte) 4));
                    if (xa7Var3 != null) {
                        TLRPC.Message message3 = xa7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    yv1Var3.l(i20, 0, false, 0, true, 0);
                    return;
                }
                if (pcdVar != null) {
                    yv1Var3.I6 = pcdVar.count;
                } else {
                    yv1Var3.I6 = 0;
                }
                xl7Var.a.b(new lk7(xl7Var, yv1Var3.b(), yv1Var3.q6, yv1Var3.I6, (byte) 1));
                int i21 = yv1Var3.I6;
                if (i21 == 0) {
                    yv1Var3.J6 = true;
                    yv1Var3.Bc(false);
                    return;
                }
                yv1Var3.C1.c(2, i21, true);
                yv1Var3.ha();
                return;
        }
    }
}
