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
public final class rb7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public rb7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        boolean z2;
        TLRPC.User user;
        ye7 ye7Var;
        d41 Y;
        SpannableStringBuilder S2;
        SpannableStringBuilder S22;
        boolean z3;
        qw0 qw0Var;
        TLRPC.TL_webPage tL_webPage;
        boolean z4;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z5 = true;
        boolean z6 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ye7 ye7Var2 = (ye7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                zj6 zj6Var = (zj6) obj2;
                zj6 zj6Var2 = (zj6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    zj6 zj6Var3 = new zj6();
                    for (int i = 0; i < updates_difference.new_encrypted_messages.size(); i++) {
                        ArrayList g = ye7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    dp5.S(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = ye7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            s67.B0(message);
                            if (!fh3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) zj6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = ye7Var2.Q;
                                    } else {
                                        concurrentHashMap = ye7Var2.P;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(ye7Var2.getMessagesStorage().U(message.dialog_id, message.out));
                                        concurrentHashMap.put(Long.valueOf(message.dialog_id), num);
                                    }
                                    if (num.intValue() < message.id) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    message.unread = z2;
                                    z = false;
                                } else {
                                    z = z6;
                                    message.unread = z;
                                    message.media_unread = z;
                                }
                            } else {
                                z = z6;
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = z;
                                message.media_unread = z;
                                message.out = true;
                            }
                            boolean contains = ye7Var2.l0.contains(Long.valueOf(j));
                            s67 s67Var = new s67(ye7Var2.currentAccount, message, zj6Var, zj6Var2, contains, contains);
                            TLRPC.Message message2 = s67Var.k;
                            if ((!message2.out || message2.from_scheduled) && s67Var.E4()) {
                                arrayList.add(s67Var);
                            }
                            ArrayList arrayList2 = (ArrayList) zj6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                zj6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(s67Var);
                        }
                        i2++;
                        z6 = false;
                    }
                    ye7Var2.getMessagesStorage().a.c(new l07(ye7Var2, arrayList, updates_difference, zj6Var3));
                    ye7Var2.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    ye7Var = ye7Var2;
                    ye7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                } else {
                    ye7Var = ye7Var2;
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    ye7Var.Y1 = false;
                    ye7Var.getMessagesStorage().M1(updates_difference.state.seq);
                    ye7Var.getMessagesStorage().J1(updates_difference.state.date);
                    ye7Var.getMessagesStorage().K1(updates_difference.state.pts);
                    ye7Var.getMessagesStorage().L1(updates_difference.state.qts);
                    fd4.b("received difference: isUpdating = false");
                    ye7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ye7Var.a4(i3, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    ye7Var.getMessagesStorage().J1(updates_difference.intermediate_state.date);
                    ye7Var.getMessagesStorage().K1(updates_difference.intermediate_state.pts);
                    ye7Var.getMessagesStorage().L1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    ye7Var.Y1 = false;
                    ye7Var.getMessagesStorage().M1(updates_difference.seq);
                    ye7Var.getMessagesStorage().J1(updates_difference.date);
                    ye7Var.getConnectionsManager().setIsUpdating(false);
                    fd4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        ye7Var.a4(i4, 1);
                    }
                }
                nh7 messagesStorage = ye7Var.getMessagesStorage();
                nh7 messagesStorage2 = ye7Var.getMessagesStorage();
                messagesStorage2.I();
                int i5 = messagesStorage2.w;
                nh7 messagesStorage3 = ye7Var.getMessagesStorage();
                messagesStorage3.I();
                int i6 = messagesStorage3.r;
                nh7 messagesStorage4 = ye7Var.getMessagesStorage();
                messagesStorage4.I();
                int i7 = messagesStorage4.n;
                nh7 messagesStorage5 = ye7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.B1(i5, i6, i7, messagesStorage5.s);
                if (f21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    nh7 messagesStorage6 = ye7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    nh7 messagesStorage7 = ye7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    nh7 messagesStorage8 = ye7Var.getMessagesStorage();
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
                    fd4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                ye7 ye7Var3 = (ye7) obj4;
                jk.c0(ye7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                ye7Var3.getNotificationCenter().k(30, new Object[0]);
                return;
            case 2:
                ye7 ye7Var4 = (ye7) obj4;
                jk.c0(ye7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                ye7Var4.getNotificationCenter().k(30, new Object[0]);
                return;
            case 3:
                jk.c0(((ye7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                g9a g9aVar = (g9a) obj;
                if (wq0.b(((jaa) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, g9aVar)) {
                    g9aVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (wqb) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) nd6.M0(2131748228, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new bbc(hm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (aec.h(aec.t0).p()) {
                    do2 do2Var = new do2(2131230874, 0);
                    do2Var.H = 0.7f;
                    do2Var.r = hm.L(-1.33f);
                    do2Var.s = hm.L(0.0f);
                    do2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(do2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    do2 do2Var2 = new do2(2131231981, 0);
                    do2Var2.H = 0.7f;
                    do2Var2.r = hm.L(-1.33f);
                    do2Var2.s = hm.L(0.0f);
                    do2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(do2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                return;
            case 7:
                ik ikVar = (ik) obj4;
                sa saVar = (sa) obj3;
                ie[] ieVarArr = (ie[]) obj2;
                View view = (View) obj;
                String trim = ikVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    saVar.a(lowerCase);
                    ie ieVar = ieVarArr[0];
                    if (ieVar != null) {
                        ieVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                hm.z3(ikVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                y51[] y51VarArr = (y51[]) obj3;
                yz8 yz8Var = (yz8) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    bu6 bu6Var = new bu6(zArr, y51VarArr, yz8Var, (byte) 8);
                    SharedPreferences f1 = ye7.f1();
                    if (f1.getBoolean("proxycheckstatusip", false)) {
                        bu6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = nd6.M0(2131746303, null);
                    ie ieVar2 = alertDialog$Builder.a;
                    ieVar2.S = M0;
                    ieVar2.U = nd6.M0(2131746302, null);
                    alertDialog$Builder.j(nd6.M0(2131746440, null), new o(f1, bu6Var, (byte) 11));
                    um8.y(null, 2131752538, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                rfc rfcVar = (rfc) obj3;
                TLObject tLObject = (TLObject) obj2;
                rfc rfcVar2 = (rfc) obj;
                if (tL_error != null) {
                    rfcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    rfcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                lp0 lp0Var = (lp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                bp0 bp0Var = (bp0) obj;
                ArrayList arrayList3 = lp0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    lp0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    ye7.t1(lp0Var.T).k4(tL_premium_boostsList.users, false);
                    lp0Var.l0 = tL_premium_boostsList.next_offset;
                    arrayList3.addAll(tL_premium_boostsList.boosts);
                    int size = arrayList3.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj5 = arrayList3.get(i10);
                        i10++;
                        int i11 = ((TL_stories.Boost) obj5).multiplier;
                        if (i11 <= 0) {
                            i11 = 1;
                        }
                        i9 += i11;
                    }
                    lp0Var.c0 = Math.max(0, tL_premium_boostsList.count - i9);
                    lp0Var.b0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || lp0Var.c0 <= 0) ? false : false;
                    lp0Var.o0 = tL_premium_boostsList.count;
                    if (bp0Var != null) {
                        bp0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                lp0 lp0Var2 = (lp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                bp0 bp0Var2 = (bp0) obj;
                ArrayList arrayList4 = lp0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    lp0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    ye7.t1(lp0Var2.T).k4(tL_premium_boostsList2.users, false);
                    lp0Var2.k0 = tL_premium_boostsList2.next_offset;
                    arrayList4.addAll(tL_premium_boostsList2.boosts);
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj6 = arrayList4.get(i13);
                        i13++;
                        int i14 = ((TL_stories.Boost) obj6).multiplier;
                        if (i14 <= 0) {
                            i14 = 1;
                        }
                        i12 += i14;
                    }
                    lp0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i12);
                    lp0Var2.Z = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || lp0Var2.a0 <= 0) ? false : false;
                    lp0Var2.p0 = tL_premium_boostsList2.count;
                    if (bp0Var2 != null) {
                        bp0Var2.run();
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
                    Y = d41.b0(S);
                } else {
                    Y = d41.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        S22 = hm.S2(nd6.a0(null, null, 2131753020, nec.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        S22 = hm.S2(nd6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, S22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            S2 = hm.S2(nd6.a0(null, null, 2131753016, nec.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            S2 = hm.S2(nd6.a0(null, null, 2131753015, str2));
                        }
                        Y.t(S2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(hm.S2(nd6.a0(null, null, 2131753014, str2)), null).j();
                return;
            case 13:
                zt0 zt0Var = (zt0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                vs0 vs0Var = zt0Var.n;
                au0 au0Var = zt0Var.r;
                if (!au0Var.P) {
                    zt0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        ye7.t1(au0.l0(au0Var)).k4(starsStatus.users, false);
                        ye7.t1(au0.b0(au0Var)).d4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            zt0Var.h = true;
                        } else {
                            zt0Var.b.addAll(starsStatus.history);
                            zt0Var.d = starsStatus.next_offset;
                            zt0Var.f = !z3;
                        }
                    } else {
                        zt0Var.h = true;
                        if (tL_error3 != null) {
                            d41.e0(tL_error3);
                        }
                    }
                    zt0Var.c.g3.O(false);
                    zt0Var.removeCallbacks(vs0Var);
                    zt0Var.post(vs0Var);
                    return;
                }
                return;
            case 14:
                my0 my0Var = (my0) obj2;
                qu0 qu0Var = (qu0) obj;
                ((c61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    my0Var.dismiss();
                    qu0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                mw0 mw0Var = (mw0) obj4;
                ow0 ow0Var = (ow0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (mw0Var.c && ((qw0Var = mw0Var.R) == null || !qw0Var.m(ow0Var))) {
                    fd4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                mw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                r51 r51Var = (r51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                ix1 ix1Var = (ix1) obj;
                ArrayList arrayList6 = r51Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        op7.f(r51Var.a).k(126, new Object[0]);
                        if (ix1Var != null) {
                            ix1Var.run();
                        }
                        r51Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                r71 r71Var = (r71) obj4;
                ((su) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    r71Var.d.A0(true);
                    return;
                }
                return;
            case 18:
                r71 r71Var2 = (r71) obj4;
                long[] jArr = (long[]) obj2;
                q71 q71Var = (q71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    r71Var2.d.showDialog(q71Var);
                    return;
                }
                return;
            case 19:
                ((m91) obj4).w0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((vf1) obj4).j0((ie) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                return;
            case 23:
                ((nh1) obj4).H0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                hm.g(connectedbotstarref.url);
                new d41(((my0) obj3).F, (wqb) obj2).I(2131623994, nd6.M0(2131754326, null), hm.S2(nd6.a0(null, null, 2131754327, cc.J0(connectedbotstarref.commission_permille), nec.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                th1 th1Var = (th1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                qh1 qh1Var = (qh1) obj;
                ArrayList arrayList7 = th1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    th1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    ye7.t1(th1Var.b).k4(tL_premium_boostsList3.users, false);
                    th1Var.K = tL_premium_boostsList3.next_offset;
                    arrayList7.addAll(tL_premium_boostsList3.boosts);
                    int size3 = arrayList7.size();
                    int i15 = 0;
                    int i16 = 0;
                    while (i16 < size3) {
                        Object obj7 = arrayList7.get(i16);
                        i16++;
                        int i17 = ((TL_stories.Boost) obj7).multiplier;
                        if (i17 <= 0) {
                            i17 = 1;
                        }
                        i15 += i17;
                    }
                    th1Var.s = Math.max(0, tL_premium_boostsList3.count - i15);
                    th1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || th1Var.s <= 0) ? false : false;
                    th1Var.P = tL_premium_boostsList3.count;
                    if (qh1Var != null) {
                        qh1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                th1 th1Var2 = (th1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                qh1 qh1Var2 = (qh1) obj;
                ArrayList arrayList8 = th1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    th1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    ye7.t1(th1Var2.b).k4(tL_premium_boostsList4.users, false);
                    th1Var2.L = tL_premium_boostsList4.next_offset;
                    arrayList8.addAll(tL_premium_boostsList4.boosts);
                    int size4 = arrayList8.size();
                    int i18 = 0;
                    int i19 = 0;
                    while (i19 < size4) {
                        Object obj8 = arrayList8.get(i19);
                        i19++;
                        int i20 = ((TL_stories.Boost) obj8).multiplier;
                        if (i20 <= 0) {
                            i20 = 1;
                        }
                        i18 += i20;
                    }
                    th1Var2.x = Math.max(0, tL_premium_boostsList4.count - i18);
                    th1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || th1Var2.x <= 0) ? false : false;
                    th1Var2.O = tL_premium_boostsList4.count;
                    if (qh1Var2 != null) {
                        qh1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                zv1 zv1Var = (zv1) obj4;
                e eVar = (e) obj3;
                s67 s67Var2 = (s67) obj2;
                qm5 qm5Var = (qm5) obj;
                if (eVar instanceof kp7) {
                    zv1Var.getNotificationCenter().n((kp7) eVar, 4);
                }
                zv1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", s67Var2.k.action.channel_id);
                ((ActionBarLayout) qm5Var).b(qm5Var.getFragmentStack().size() - 1, new zv1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                zv1 zv1Var2 = (zv1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                hv0 hv0Var = (hv0) obj;
                ((cr1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    zv1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    zv1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = fh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = zv1Var2.getMessagesController().Y1(Long.valueOf(n));
                    }
                }
                hv0Var.a(user2);
                return;
            default:
                zv1 zv1Var3 = (zv1) obj4;
                s67 s67Var3 = (s67) obj3;
                ie ieVar3 = (ie) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = bn6.d(s67Var3);
                } catch (Throwable th) {
                    fd4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                if (user2 == null && tL_webPage != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                hm.c3(new q9a(zv1Var3, ieVar3, zArr2, z4, s67Var3, tL_webPage));
                return;
        }
    }
}
