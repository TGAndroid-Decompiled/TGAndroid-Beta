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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bg7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        lj7 lj7Var;
        TLRPC.updates_Difference updates_difference;
        to6 to6Var;
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        TLRPC.User user;
        m41 Y;
        SpannableStringBuilder V2;
        SpannableStringBuilder V22;
        boolean z2;
        zw0 zw0Var;
        TLRPC.TL_webPage tL_webPage;
        boolean z3;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z4 = true;
        int i = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                lj7 lj7Var2 = (lj7) obj4;
                TLRPC.updates_Difference updates_difference2 = (TLRPC.updates_Difference) obj3;
                to6 to6Var2 = (to6) obj2;
                to6 to6Var3 = (to6) obj;
                if (updates_difference2.new_messages.isEmpty() && updates_difference2.new_encrypted_messages.isEmpty()) {
                    lj7Var = lj7Var2;
                    updates_difference = updates_difference2;
                } else {
                    to6 to6Var4 = new to6();
                    for (int i2 = 0; i2 < updates_difference2.new_encrypted_messages.size(); i2++) {
                        ArrayList g = lj7Var2.getSecretChatHelper().g(updates_difference2.new_encrypted_messages.get(i2));
                        if (g != null && !g.isEmpty()) {
                            updates_difference2.new_messages.addAll(g);
                        }
                    }
                    rt5.T(updates_difference2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = lj7Var2.getUserConfig().e();
                    int i3 = 0;
                    while (i3 < updates_difference2.new_messages.size()) {
                        TLRPC.Message message = updates_difference2.new_messages.get(i3);
                        if (message instanceof TLRPC.TL_messageEmpty) {
                            to6Var = to6Var2;
                        } else {
                            ab7.B0(message);
                            if (!si3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) to6Var2.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = lj7Var2.S;
                                    } else {
                                        concurrentHashMap = lj7Var2.R;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(lj7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = lj7Var2.n0.contains(Long.valueOf(j));
                            to6Var = to6Var2;
                            ab7 ab7Var = new ab7(lj7Var2.currentAccount, message, to6Var, to6Var3, contains, contains);
                            TLRPC.Message message2 = ab7Var.k;
                            if ((!message2.out || message2.from_scheduled) && ab7Var.H4()) {
                                arrayList.add(ab7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) to6Var4.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                to6Var4.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(ab7Var);
                        }
                        i3++;
                        to6Var2 = to6Var;
                    }
                    sr3 sr3Var = lj7Var2.getMessagesStorage().a;
                    x37 x37Var = new x37(lj7Var2, arrayList, updates_difference2, to6Var4, (byte) 7);
                    lj7Var = lj7Var2;
                    updates_difference = updates_difference2;
                    sr3Var.b(x37Var);
                    lj7Var.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    lj7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    lj7Var.a2 = false;
                    lj7Var.getMessagesStorage().P1(updates_difference.state.seq);
                    lj7Var.getMessagesStorage().M1(updates_difference.state.date);
                    lj7Var.getMessagesStorage().N1(updates_difference.state.pts);
                    lj7Var.getMessagesStorage().O1(updates_difference.state.qts);
                    bg4.b("received difference: isUpdating = false");
                    lj7Var.getConnectionsManager().setIsUpdating(false);
                    while (i < 3) {
                        lj7Var.a4(i, 1);
                        i++;
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    lj7Var.getMessagesStorage().M1(updates_difference.intermediate_state.date);
                    lj7Var.getMessagesStorage().N1(updates_difference.intermediate_state.pts);
                    lj7Var.getMessagesStorage().O1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    lj7Var.a2 = false;
                    lj7Var.getMessagesStorage().P1(updates_difference.seq);
                    lj7Var.getMessagesStorage().M1(updates_difference.date);
                    lj7Var.getConnectionsManager().setIsUpdating(false);
                    bg4.b("received differenceEmpty: isUpdating = false");
                    while (i < 3) {
                        lj7Var.a4(i, 1);
                        i++;
                    }
                }
                zl7 messagesStorage = lj7Var.getMessagesStorage();
                zl7 messagesStorage2 = lj7Var.getMessagesStorage();
                messagesStorage2.I();
                int i4 = messagesStorage2.w;
                zl7 messagesStorage3 = lj7Var.getMessagesStorage();
                messagesStorage3.I();
                int i5 = messagesStorage3.r;
                zl7 messagesStorage4 = lj7Var.getMessagesStorage();
                messagesStorage4.I();
                int i6 = messagesStorage4.n;
                zl7 messagesStorage5 = lj7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.E1(i4, i5, i6, messagesStorage5.s);
                if (o21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    zl7 messagesStorage6 = lj7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    zl7 messagesStorage7 = lj7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    zl7 messagesStorage8 = lj7Var.getMessagesStorage();
                    messagesStorage8.I();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(updates_difference.new_messages.size());
                    sb.append(" users = ");
                    sb.append(updates_difference.users.size());
                    sb.append(" chats = ");
                    sb.append(updates_difference.chats.size());
                    sb.append(" other updates = ");
                    sb.append(updates_difference.other_updates.size());
                    bg4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                lj7 lj7Var3 = (lj7) obj4;
                dk.c0(lj7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                lj7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                lj7 lj7Var4 = (lj7) obj4;
                dk.c0(lj7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                lj7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                dk.c0(((lj7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                nfa nfaVar = (nfa) obj;
                if (fr0.b(((qga) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, nfaVar)) {
                    nfaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (yxb) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) hi6.M0(2131748224, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i7 = 0;
                while (true) {
                    if (i7 < iArr.length) {
                        if (iArr2[0] == iArr[i7]) {
                            spannableStringBuilder.append((CharSequence) strArr[i7]);
                            spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i7++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (dlc.h(dlc.t0).p()) {
                    ip2 ip2Var = new ip2(2131230876, 0);
                    ip2Var.H = 0.7f;
                    ip2Var.r = bm.M(-1.33f);
                    ip2Var.s = bm.M(0.0f);
                    ip2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    ip2 ip2Var2 = new ip2(2131231985, 0);
                    ip2Var2.H = 0.7f;
                    ip2Var2.r = bm.M(-1.33f);
                    ip2Var2.s = bm.M(0.0f);
                    ip2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(ip2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                return;
            case 7:
                ck ckVar = (ck) obj4;
                va vaVar = (va) obj3;
                de[] deVarArr = (de[]) obj2;
                View view = (View) obj;
                String trim = ckVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    vaVar.a(lowerCase);
                    de deVar = deVarArr[0];
                    if (deVar != null) {
                        deVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                bm.C3(ckVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                k61[] k61VarArr = (k61[]) obj3;
                o69 o69Var = (o69) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    iy6 iy6Var = new iy6(zArr, k61VarArr, o69Var, (byte) 8);
                    SharedPreferences e1 = lj7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        iy6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = hi6.M0(2131746250, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = hi6.M0(2131746249, null);
                    alertDialog$Builder.j(hi6.M0(2131746387, null), new o(e1, iy6Var, (byte) 11));
                    ct8.z(null, 2131752564, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                xmc xmcVar = (xmc) obj3;
                TLObject tLObject = (TLObject) obj2;
                xmc xmcVar2 = (xmc) obj;
                if (tL_error != null) {
                    xmcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    xmcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                up0 up0Var = (up0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                kp0 kp0Var = (kp0) obj;
                ArrayList arrayList3 = up0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    up0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    lj7.s1(up0Var.T).k4(tL_premium_boostsList.users, false);
                    up0Var.l0 = tL_premium_boostsList.next_offset;
                    arrayList3.addAll(tL_premium_boostsList.boosts);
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
                    up0Var.c0 = Math.max(0, tL_premium_boostsList.count - i8);
                    up0Var.b0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || up0Var.c0 <= 0) ? false : false;
                    up0Var.o0 = tL_premium_boostsList.count;
                    if (kp0Var != null) {
                        kp0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                up0 up0Var2 = (up0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                kp0 kp0Var2 = (kp0) obj;
                ArrayList arrayList4 = up0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    up0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    lj7.s1(up0Var2.T).k4(tL_premium_boostsList2.users, false);
                    up0Var2.k0 = tL_premium_boostsList2.next_offset;
                    arrayList4.addAll(tL_premium_boostsList2.boosts);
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
                    up0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i11);
                    up0Var2.Z = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || up0Var2.a0 <= 0) ? false : false;
                    up0Var2.p0 = tL_premium_boostsList2.count;
                    if (kp0Var2 != null) {
                        kp0Var2.run();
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
                e S = LaunchActivity.S();
                if (S != null) {
                    Y = m41.b0(S);
                } else {
                    Y = m41.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        V22 = bm.V2(hi6.a0(null, null, 2131753046, rlc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        V22 = bm.V2(hi6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, V22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            V2 = bm.V2(hi6.a0(null, null, 2131753042, rlc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            V2 = bm.V2(hi6.a0(null, null, 2131753041, str2));
                        }
                        Y.t(V2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(bm.V2(hi6.a0(null, null, 2131753040, str2)), null).j();
                return;
            case 13:
                iu0 iu0Var = (iu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ct0 ct0Var = iu0Var.n;
                ju0 ju0Var = iu0Var.r;
                if (!ju0Var.P) {
                    iu0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        lj7.s1(ju0.m0(ju0Var)).k4(starsStatus.users, false);
                        lj7.s1(ju0.c0(ju0Var)).d4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            iu0Var.h = true;
                        } else {
                            iu0Var.b.addAll(starsStatus.history);
                            iu0Var.d = starsStatus.next_offset;
                            iu0Var.f = !z2;
                        }
                    } else {
                        iu0Var.h = true;
                        if (tL_error3 != null) {
                            m41.e0(tL_error3);
                        }
                    }
                    iu0Var.c.h3.O(false);
                    iu0Var.removeCallbacks(ct0Var);
                    iu0Var.post(ct0Var);
                    return;
                }
                return;
            case 14:
                vy0 vy0Var = (vy0) obj2;
                zu0 zu0Var = (zu0) obj;
                ((o61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    vy0Var.dismiss();
                    zu0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                uw0 uw0Var = (uw0) obj4;
                ww0 ww0Var = (ww0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (uw0Var.c && ((zw0Var = uw0Var.R) == null || !zw0Var.m(ww0Var))) {
                    bg4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                uw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                a61 a61Var = (a61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                nx1 nx1Var = (nx1) obj;
                ArrayList arrayList6 = a61Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        rv7.f(a61Var.a).k(128, new Object[0]);
                        if (nx1Var != null) {
                            nx1Var.run();
                        }
                        a61Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                d81 d81Var = (d81) obj4;
                ((m7a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    d81Var.d.B0(true);
                    return;
                }
                return;
            case 18:
                d81 d81Var2 = (d81) obj4;
                long[] jArr = (long[]) obj2;
                c81 c81Var = (c81) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    d81Var2.d.showDialog(c81Var);
                    return;
                }
                return;
            case 19:
                ((y91) obj4).x0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((ig1) obj4).k0((de) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                return;
            case 23:
                ((zh1) obj4).I0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                bm.g(connectedbotstarref.url);
                new m41(((vy0) obj3).E, (yxb) obj2).I(2131623994, hi6.M0(2131754318, null), bm.V2(hi6.a0(null, null, 2131754319, fc.K0(connectedbotstarref.commission_permille), rlc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                fi1 fi1Var = (fi1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                ci1 ci1Var = (ci1) obj;
                ArrayList arrayList7 = fi1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    fi1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    lj7.s1(fi1Var.b).k4(tL_premium_boostsList3.users, false);
                    fi1Var.K = tL_premium_boostsList3.next_offset;
                    arrayList7.addAll(tL_premium_boostsList3.boosts);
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
                    fi1Var.s = Math.max(0, tL_premium_boostsList3.count - i14);
                    fi1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || fi1Var.s <= 0) ? false : false;
                    fi1Var.P = tL_premium_boostsList3.count;
                    if (ci1Var != null) {
                        ci1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                fi1 fi1Var2 = (fi1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                ci1 ci1Var2 = (ci1) obj;
                ArrayList arrayList8 = fi1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    fi1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    lj7.s1(fi1Var2.b).k4(tL_premium_boostsList4.users, false);
                    fi1Var2.L = tL_premium_boostsList4.next_offset;
                    arrayList8.addAll(tL_premium_boostsList4.boosts);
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
                    fi1Var2.x = Math.max(0, tL_premium_boostsList4.count - i17);
                    fi1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || fi1Var2.x <= 0) ? false : false;
                    fi1Var2.O = tL_premium_boostsList4.count;
                    if (ci1Var2 != null) {
                        ci1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                gw1 gw1Var = (gw1) obj4;
                e eVar = (e) obj3;
                ab7 ab7Var2 = (ab7) obj2;
                fr5 fr5Var = (fr5) obj;
                if (eVar instanceof nv7) {
                    gw1Var.getNotificationCenter().n((nv7) eVar, 4);
                }
                gw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ab7Var2.k.action.channel_id);
                ((ActionBarLayout) fr5Var).b(fr5Var.getFragmentStack().size() - 1, new gw1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                gw1 gw1Var2 = (gw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                qv0 qv0Var = (qv0) obj;
                ((kr1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    gw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    gw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = gw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                qv0Var.a(user2);
                return;
            default:
                gw1 gw1Var3 = (gw1) obj4;
                ab7 ab7Var3 = (ab7) obj3;
                de deVar3 = (de) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = ur6.d(ab7Var3);
                } catch (Throwable th) {
                    bg4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                if (user2 == null && tL_webPage != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bm.f3(new xfa(gw1Var3, deVar3, zArr2, z3, ab7Var3, tL_webPage));
                return;
        }
    }
}
