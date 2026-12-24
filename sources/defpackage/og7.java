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
import org.telegram.tlgen.TLMethod_account_updateUsername;
import org.telegram.tlgen.TLMethod_channels_createChannel;
import org.telegram.tlgen.TLMethod_messages_createChat;
import org.telegram.tlgen.TLMethod_messages_editChatAdmin;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class og7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public og7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        pk7 pk7Var;
        TLRPC.updates_Difference updates_difference;
        kp6 kp6Var;
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        TLRPC.User user;
        j41 Y;
        SpannableStringBuilder W2;
        SpannableStringBuilder W22;
        boolean z2;
        vw0 vw0Var;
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
                pk7 pk7Var2 = (pk7) obj4;
                TLRPC.updates_Difference updates_difference2 = (TLRPC.updates_Difference) obj3;
                kp6 kp6Var2 = (kp6) obj2;
                kp6 kp6Var3 = (kp6) obj;
                if (updates_difference2.new_messages.isEmpty() && updates_difference2.new_encrypted_messages.isEmpty()) {
                    pk7Var = pk7Var2;
                    updates_difference = updates_difference2;
                } else {
                    kp6 kp6Var4 = new kp6();
                    for (int i2 = 0; i2 < updates_difference2.new_encrypted_messages.size(); i2++) {
                        ArrayList g = pk7Var2.getSecretChatHelper().g(updates_difference2.new_encrypted_messages.get(i2));
                        if (g != null && !g.isEmpty()) {
                            updates_difference2.new_messages.addAll(g);
                        }
                    }
                    fu5.T(updates_difference2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = pk7Var2.getUserConfig().e();
                    int i3 = 0;
                    while (i3 < updates_difference2.new_messages.size()) {
                        TLRPC.Message message = updates_difference2.new_messages.get(i3);
                        if (message instanceof TLRPC.TL_messageEmpty) {
                            kp6Var = kp6Var2;
                        } else {
                            fc7.E0(message);
                            if (!qi3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) kp6Var2.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = pk7Var2.S;
                                    } else {
                                        concurrentHashMap = pk7Var2.R;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(pk7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = pk7Var2.n0.contains(Long.valueOf(j));
                            kp6Var = kp6Var2;
                            fc7 fc7Var = new fc7(pk7Var2.currentAccount, message, kp6Var, kp6Var3, contains, contains);
                            TLRPC.Message message2 = fc7Var.k;
                            if ((!message2.out || message2.from_scheduled) && fc7Var.P4()) {
                                arrayList.add(fc7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) kp6Var4.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                kp6Var4.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(fc7Var);
                        }
                        i3++;
                        kp6Var2 = kp6Var;
                    }
                    wr3 wr3Var = pk7Var2.getMessagesStorage().a;
                    h67 h67Var = new h67(pk7Var2, arrayList, updates_difference2, kp6Var4, (byte) 5);
                    pk7Var = pk7Var2;
                    updates_difference = updates_difference2;
                    wr3Var.b(h67Var);
                    pk7Var.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    pk7Var.a4(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    pk7Var.a2 = false;
                    pk7Var.getMessagesStorage().P1(updates_difference.state.seq);
                    pk7Var.getMessagesStorage().M1(updates_difference.state.date);
                    pk7Var.getMessagesStorage().N1(updates_difference.state.pts);
                    pk7Var.getMessagesStorage().O1(updates_difference.state.qts);
                    zf4.b("received difference: isUpdating = false");
                    pk7Var.getConnectionsManager().setIsUpdating(false);
                    while (i < 3) {
                        pk7Var.c4(i, 1);
                        i++;
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    pk7Var.getMessagesStorage().M1(updates_difference.intermediate_state.date);
                    pk7Var.getMessagesStorage().N1(updates_difference.intermediate_state.pts);
                    pk7Var.getMessagesStorage().O1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    pk7Var.a2 = false;
                    pk7Var.getMessagesStorage().P1(updates_difference.seq);
                    pk7Var.getMessagesStorage().M1(updates_difference.date);
                    pk7Var.getConnectionsManager().setIsUpdating(false);
                    zf4.b("received differenceEmpty: isUpdating = false");
                    while (i < 3) {
                        pk7Var.c4(i, 1);
                        i++;
                    }
                }
                en7 messagesStorage = pk7Var.getMessagesStorage();
                en7 messagesStorage2 = pk7Var.getMessagesStorage();
                messagesStorage2.I();
                int i4 = messagesStorage2.w;
                en7 messagesStorage3 = pk7Var.getMessagesStorage();
                messagesStorage3.I();
                int i5 = messagesStorage3.r;
                en7 messagesStorage4 = pk7Var.getMessagesStorage();
                messagesStorage4.I();
                int i6 = messagesStorage4.n;
                en7 messagesStorage5 = pk7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.E1(i4, i5, i6, messagesStorage5.s);
                if (l21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    en7 messagesStorage6 = pk7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    en7 messagesStorage7 = pk7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    en7 messagesStorage8 = pk7Var.getMessagesStorage();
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
                    zf4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                pk7 pk7Var3 = (pk7) obj4;
                dk.c0(pk7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_channels_createChannel) obj, new Object[0]);
                pk7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                pk7 pk7Var4 = (pk7) obj4;
                dk.c0(pk7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_createChat) obj, new Object[0]);
                pk7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                dk.c0(((pk7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                mha mhaVar = (mha) obj;
                if (dr0.b(((pia) obj4).currentAccount).a((TLMethod_messages_forwardMessages) obj3, (ArrayList) obj2, mhaVar)) {
                    mhaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (k0c) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) wi6.M0(2131748175, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i7 = 0;
                while (true) {
                    if (i7 < iArr.length) {
                        if (iArr2[0] == iArr[i7]) {
                            spannableStringBuilder.append((CharSequence) strArr[i7]);
                            spannableStringBuilder.setSpan(new vkc(bm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i7++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (znc.h(znc.t0).p()) {
                    gp2 gp2Var = new gp2(2131230876, 0);
                    gp2Var.H = 0.7f;
                    gp2Var.r = bm.M(-1.33f);
                    gp2Var.s = bm.M(0.0f);
                    gp2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    gp2 gp2Var2 = new gp2(2131231989, 0);
                    gp2Var2.H = 0.7f;
                    gp2Var2.r = bm.M(-1.33f);
                    gp2Var2.s = bm.M(0.0f);
                    gp2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(gp2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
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
                bm.D3(ckVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                h61[] h61VarArr = (h61[]) obj3;
                l89 l89Var = (l89) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    lz6 lz6Var = new lz6(zArr, h61VarArr, l89Var, (byte) 8);
                    SharedPreferences e1 = pk7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        lz6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = wi6.M0(2131746200, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M0;
                    deVar2.U = wi6.M0(2131746199, null);
                    alertDialog$Builder.j(wi6.M0(2131746337, null), new o(e1, lz6Var, (byte) 11));
                    vu8.z(null, 2131752564, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                cqc cqcVar = (cqc) obj3;
                TLObject tLObject = (TLObject) obj2;
                cqc cqcVar2 = (cqc) obj;
                if (tL_error != null) {
                    cqcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    cqcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                sp0 sp0Var = (sp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                ip0 ip0Var = (ip0) obj;
                ArrayList arrayList3 = sp0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    sp0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    pk7.u1(sp0Var.T).m4(tL_premium_boostsList.users, false);
                    sp0Var.l0 = tL_premium_boostsList.next_offset;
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
                    sp0Var.c0 = Math.max(0, tL_premium_boostsList.count - i8);
                    sp0Var.b0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || sp0Var.c0 <= 0) ? false : false;
                    sp0Var.o0 = tL_premium_boostsList.count;
                    if (ip0Var != null) {
                        ip0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                sp0 sp0Var2 = (sp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                ip0 ip0Var2 = (ip0) obj;
                ArrayList arrayList4 = sp0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    sp0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    pk7.u1(sp0Var2.T).m4(tL_premium_boostsList2.users, false);
                    sp0Var2.k0 = tL_premium_boostsList2.next_offset;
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
                    sp0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i11);
                    sp0Var2.Z = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || sp0Var2.a0 <= 0) ? false : false;
                    sp0Var2.p0 = tL_premium_boostsList2.count;
                    if (ip0Var2 != null) {
                        ip0Var2.run();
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
                    Y = j41.b0(T);
                } else {
                    Y = j41.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        W22 = bm.W2(wi6.a0(null, null, 2131753046, moc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        W22 = bm.W2(wi6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, W22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            W2 = bm.W2(wi6.a0(null, null, 2131753042, moc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            W2 = bm.W2(wi6.a0(null, null, 2131753041, str2));
                        }
                        Y.t(W2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(bm.W2(wi6.a0(null, null, 2131753040, str2)), null).j();
                return;
            case 13:
                eu0 eu0Var = (eu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ys0 ys0Var = eu0Var.n;
                fu0 fu0Var = eu0Var.r;
                if (!fu0Var.P) {
                    eu0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        pk7.u1(fu0.l0(fu0Var)).m4(starsStatus.users, false);
                        pk7.u1(fu0.b0(fu0Var)).f4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            eu0Var.h = true;
                        } else {
                            eu0Var.b.addAll(starsStatus.history);
                            eu0Var.d = starsStatus.next_offset;
                            eu0Var.f = !z2;
                        }
                    } else {
                        eu0Var.h = true;
                        if (tL_error3 != null) {
                            j41.e0(tL_error3);
                        }
                    }
                    eu0Var.c.g3.O(false);
                    eu0Var.removeCallbacks(ys0Var);
                    eu0Var.post(ys0Var);
                    return;
                }
                return;
            case 14:
                ry0 ry0Var = (ry0) obj2;
                vu0 vu0Var = (vu0) obj;
                ((l61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    ry0Var.dismiss();
                    vu0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                qw0 qw0Var = (qw0) obj4;
                sw0 sw0Var = (sw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (qw0Var.c && ((vw0Var = qw0Var.R) == null || !vw0Var.m(sw0Var))) {
                    zf4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                qw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                x51 x51Var = (x51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                gx1 gx1Var = (gx1) obj;
                ArrayList arrayList6 = x51Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        xw7.f(x51Var.a).k(128, new Object[0]);
                        if (gx1Var != null) {
                            gx1Var.run();
                        }
                        x51Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                a81 a81Var = (a81) obj4;
                ((k9a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    a81Var.d.B0(true);
                    return;
                }
                return;
            case 18:
                a81 a81Var2 = (a81) obj4;
                long[] jArr = (long[]) obj2;
                z71 z71Var = (z71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    a81Var2.d.showDialog(z71Var);
                    return;
                }
                return;
            case 19:
                ((v91) obj4).x0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((fg1) obj4).j0((de) obj3, (TLRPC.TL_error) obj2, (TLMethod_account_updateUsername) obj);
                return;
            case 23:
                ((wh1) obj4).I0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                bm.g(connectedbotstarref.url);
                new j41(((ry0) obj3).E, (k0c) obj2).I(2131623994, wi6.M0(2131754318, null), bm.W2(wi6.a0(null, null, 2131754319, fc.K0(connectedbotstarref.commission_permille), moc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                ci1 ci1Var = (ci1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                zh1 zh1Var = (zh1) obj;
                ArrayList arrayList7 = ci1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    ci1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    pk7.u1(ci1Var.b).m4(tL_premium_boostsList3.users, false);
                    ci1Var.K = tL_premium_boostsList3.next_offset;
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
                    ci1Var.s = Math.max(0, tL_premium_boostsList3.count - i14);
                    ci1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || ci1Var.s <= 0) ? false : false;
                    ci1Var.P = tL_premium_boostsList3.count;
                    if (zh1Var != null) {
                        zh1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ci1 ci1Var2 = (ci1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                zh1 zh1Var2 = (zh1) obj;
                ArrayList arrayList8 = ci1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    ci1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    pk7.u1(ci1Var2.b).m4(tL_premium_boostsList4.users, false);
                    ci1Var2.L = tL_premium_boostsList4.next_offset;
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
                    ci1Var2.x = Math.max(0, tL_premium_boostsList4.count - i17);
                    ci1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || ci1Var2.x <= 0) ? false : false;
                    ci1Var2.O = tL_premium_boostsList4.count;
                    if (zh1Var2 != null) {
                        zh1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                zv1 zv1Var = (zv1) obj4;
                e eVar = (e) obj3;
                fc7 fc7Var2 = (fc7) obj2;
                tr5 tr5Var = (tr5) obj;
                if (eVar instanceof tw7) {
                    zv1Var.getNotificationCenter().n((tw7) eVar, 4);
                }
                zv1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", fc7Var2.k.action.channel_id);
                ((ActionBarLayout) tr5Var).b(tr5Var.getFragmentStack().size() - 1, new zv1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                zv1 zv1Var2 = (zv1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                mv0 mv0Var = (mv0) obj;
                ((er1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    zv1Var2.getMessagesController().m4(tL_contacts_resolvedPeer.users, false);
                    zv1Var2.getMessagesController().f4(tL_contacts_resolvedPeer.chats, false);
                    long n = qi3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = zv1Var2.getMessagesController().Z1(Long.valueOf(n));
                    }
                }
                mv0Var.a(user2);
                return;
            default:
                zv1 zv1Var3 = (zv1) obj4;
                fc7 fc7Var3 = (fc7) obj3;
                de deVar3 = (de) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = zs6.d(fc7Var3);
                } catch (Throwable th) {
                    zf4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                if (user2 == null && tL_webPage != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bm.g3(new kha(zv1Var3, deVar3, zArr2, z3, fc7Var3, tL_webPage));
                return;
        }
    }
}
