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
public final class ed7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ed7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        kh7 kh7Var;
        c41 Y;
        SpannableStringBuilder U2;
        SpannableStringBuilder U22;
        boolean z3;
        pw0 pw0Var;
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
                kh7 kh7Var2 = (kh7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                lm6 lm6Var = (lm6) obj2;
                lm6 lm6Var2 = (lm6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    lm6 lm6Var3 = new lm6();
                    for (int i = 0; i < updates_difference.new_encrypted_messages.size(); i++) {
                        ArrayList g = kh7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    kr5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = kh7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            e97.B0(message);
                            if (!uh3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) lm6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = kh7Var2.S;
                                    } else {
                                        concurrentHashMap = kh7Var2.R;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(kh7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = kh7Var2.n0.contains(Long.valueOf(j));
                            e97 e97Var = new e97(kh7Var2.currentAccount, message, lm6Var, lm6Var2, contains, contains);
                            TLRPC.Message message2 = e97Var.k;
                            if ((!message2.out || message2.from_scheduled) && e97Var.F4()) {
                                arrayList.add(e97Var);
                            }
                            ArrayList arrayList2 = (ArrayList) lm6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                lm6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(e97Var);
                        }
                        i2++;
                        z6 = false;
                    }
                    kh7Var2.getMessagesStorage().a.b(new w27(kh7Var2, arrayList, updates_difference, lm6Var3));
                    kh7Var2.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    kh7Var = kh7Var2;
                    kh7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                } else {
                    kh7Var = kh7Var2;
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    kh7Var.a2 = false;
                    kh7Var.getMessagesStorage().N1(updates_difference.state.seq);
                    kh7Var.getMessagesStorage().K1(updates_difference.state.date);
                    kh7Var.getMessagesStorage().L1(updates_difference.state.pts);
                    kh7Var.getMessagesStorage().M1(updates_difference.state.qts);
                    ef4.b("received difference: isUpdating = false");
                    kh7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        kh7Var.a4(i3, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    kh7Var.getMessagesStorage().K1(updates_difference.intermediate_state.date);
                    kh7Var.getMessagesStorage().L1(updates_difference.intermediate_state.pts);
                    kh7Var.getMessagesStorage().M1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    kh7Var.a2 = false;
                    kh7Var.getMessagesStorage().N1(updates_difference.seq);
                    kh7Var.getMessagesStorage().K1(updates_difference.date);
                    kh7Var.getConnectionsManager().setIsUpdating(false);
                    ef4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        kh7Var.a4(i4, 1);
                    }
                }
                ak7 messagesStorage = kh7Var.getMessagesStorage();
                ak7 messagesStorage2 = kh7Var.getMessagesStorage();
                messagesStorage2.I();
                int i5 = messagesStorage2.w;
                ak7 messagesStorage3 = kh7Var.getMessagesStorage();
                messagesStorage3.I();
                int i6 = messagesStorage3.r;
                ak7 messagesStorage4 = kh7Var.getMessagesStorage();
                messagesStorage4.I();
                int i7 = messagesStorage4.n;
                ak7 messagesStorage5 = kh7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.C1(i5, i6, i7, messagesStorage5.s);
                if (e21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    ak7 messagesStorage6 = kh7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    ak7 messagesStorage7 = kh7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    ak7 messagesStorage8 = kh7Var.getMessagesStorage();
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
                    ef4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                kh7 kh7Var3 = (kh7) obj4;
                rj.c0(kh7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                kh7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                kh7 kh7Var4 = (kh7) obj4;
                rj.c0(kh7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                kh7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                rj.c0(((kh7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                hda hdaVar = (hda) obj;
                if (uq0.b(((kea) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, hdaVar)) {
                    hdaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (hvb) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ag6.M0(2131748249, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new ofc(pl.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (nic.h(nic.t0).p()) {
                    no2 no2Var = new no2(2131230876, 0);
                    no2Var.H = 0.7f;
                    no2Var.r = pl.M(-1.33f);
                    no2Var.s = pl.M(0.0f);
                    no2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    no2 no2Var2 = new no2(2131231983, 0);
                    no2Var2.H = 0.7f;
                    no2Var2.r = pl.M(-1.33f);
                    no2Var2.s = pl.M(0.0f);
                    no2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(no2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                return;
            case 7:
                qj qjVar = (qj) obj4;
                sa saVar = (sa) obj3;
                qd[] qdVarArr = (qd[]) obj2;
                View view = (View) obj;
                String trim = qjVar.getText().toString().trim();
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
                    qd qdVar = qdVarArr[0];
                    if (qdVar != null) {
                        qdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                pl.B3(qjVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                x51[] x51VarArr = (x51[]) obj3;
                b49 b49Var = (b49) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    lw6 lw6Var = new lw6(zArr, x51VarArr, b49Var, (byte) 8);
                    SharedPreferences e1 = kh7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        lw6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = ag6.M0(2131746282, null);
                    qd qdVar2 = alertDialog$Builder.a;
                    qdVar2.S = M0;
                    qdVar2.U = ag6.M0(2131746281, null);
                    alertDialog$Builder.j(ag6.M0(2131746419, null), new o(e1, lw6Var, (byte) 11));
                    xq8.y(null, 2131752562, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                fkc fkcVar = (fkc) obj3;
                TLObject tLObject = (TLObject) obj2;
                fkc fkcVar2 = (fkc) obj;
                if (tL_error != null) {
                    fkcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    fkcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                jp0 jp0Var = (jp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                zo0 zo0Var = (zo0) obj;
                ArrayList arrayList3 = jp0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    jp0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    kh7.s1(jp0Var.T).k4(tL_premium_boostsList.users, false);
                    jp0Var.l0 = tL_premium_boostsList.next_offset;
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
                    jp0Var.c0 = Math.max(0, tL_premium_boostsList.count - i9);
                    jp0Var.b0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || jp0Var.c0 <= 0) ? false : false;
                    jp0Var.o0 = tL_premium_boostsList.count;
                    if (zo0Var != null) {
                        zo0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                jp0 jp0Var2 = (jp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                zo0 zo0Var2 = (zo0) obj;
                ArrayList arrayList4 = jp0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    jp0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    kh7.s1(jp0Var2.T).k4(tL_premium_boostsList2.users, false);
                    jp0Var2.k0 = tL_premium_boostsList2.next_offset;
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
                    jp0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i12);
                    jp0Var2.Z = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || jp0Var2.a0 <= 0) ? false : false;
                    jp0Var2.p0 = tL_premium_boostsList2.count;
                    if (zo0Var2 != null) {
                        zo0Var2.run();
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
                    Y = c41.b0(S);
                } else {
                    Y = c41.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        U22 = pl.U2(ag6.a0(null, null, 2131753044, bjc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        U22 = pl.U2(ag6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, U22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            U2 = pl.U2(ag6.a0(null, null, 2131753040, bjc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            U2 = pl.U2(ag6.a0(null, null, 2131753039, str2));
                        }
                        Y.t(U2, null).j();
                        return;
                    }
                    String str3 = tL_error2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(tL_error2).j();
                        return;
                    }
                }
                Y.t(pl.U2(ag6.a0(null, null, 2131753038, str2)), null).j();
                return;
            case 13:
                yt0 yt0Var = (yt0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                ts0 ts0Var = yt0Var.n;
                zt0 zt0Var = yt0Var.r;
                if (!zt0Var.P) {
                    yt0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        kh7.s1(zt0.l0(zt0Var)).k4(starsStatus.users, false);
                        kh7.s1(zt0.b0(zt0Var)).d4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            yt0Var.h = true;
                        } else {
                            yt0Var.b.addAll(starsStatus.history);
                            yt0Var.d = starsStatus.next_offset;
                            yt0Var.f = !z3;
                        }
                    } else {
                        yt0Var.h = true;
                        if (tL_error3 != null) {
                            c41.e0(tL_error3);
                        }
                    }
                    yt0Var.c.g3.O(false);
                    yt0Var.removeCallbacks(ts0Var);
                    yt0Var.post(ts0Var);
                    return;
                }
                return;
            case 14:
                ly0 ly0Var = (ly0) obj2;
                pu0 pu0Var = (pu0) obj;
                ((b61) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    ly0Var.dismiss();
                    pu0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                lw0 lw0Var = (lw0) obj4;
                nw0 nw0Var = (nw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (lw0Var.c && ((pw0Var = lw0Var.R) == null || !pw0Var.m(nw0Var))) {
                    ef4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                lw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                q51 q51Var = (q51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                hx1 hx1Var = (hx1) obj;
                ArrayList arrayList6 = q51Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        rt7.f(q51Var.a).k(128, new Object[0]);
                        if (hx1Var != null) {
                            hx1Var.run();
                        }
                        q51Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                q71 q71Var = (q71) obj4;
                ((fu) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    q71Var.d.A0(true);
                    return;
                }
                return;
            case 18:
                q71 q71Var2 = (q71) obj4;
                long[] jArr = (long[]) obj2;
                p71 p71Var = (p71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    q71Var2.d.showDialog(p71Var);
                    return;
                }
                return;
            case 19:
                ((k91) obj4).w0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((wf1) obj4).j0((qd) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                return;
            case 23:
                ((oh1) obj4).H0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                pl.g(connectedbotstarref.url);
                new c41(((ly0) obj3).E, (hvb) obj2).I(2131623994, ag6.M0(2131754318, null), pl.U2(ag6.a0(null, null, 2131754319, cc.J0(connectedbotstarref.commission_permille), bjc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                uh1 uh1Var = (uh1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                rh1 rh1Var = (rh1) obj;
                ArrayList arrayList7 = uh1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    uh1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    kh7.s1(uh1Var.b).k4(tL_premium_boostsList3.users, false);
                    uh1Var.K = tL_premium_boostsList3.next_offset;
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
                    uh1Var.s = Math.max(0, tL_premium_boostsList3.count - i15);
                    uh1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || uh1Var.s <= 0) ? false : false;
                    uh1Var.P = tL_premium_boostsList3.count;
                    if (rh1Var != null) {
                        rh1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                uh1 uh1Var2 = (uh1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                rh1 rh1Var2 = (rh1) obj;
                ArrayList arrayList8 = uh1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    uh1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    kh7.s1(uh1Var2.b).k4(tL_premium_boostsList4.users, false);
                    uh1Var2.L = tL_premium_boostsList4.next_offset;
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
                    uh1Var2.x = Math.max(0, tL_premium_boostsList4.count - i18);
                    uh1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || uh1Var2.x <= 0) ? false : false;
                    uh1Var2.O = tL_premium_boostsList4.count;
                    if (rh1Var2 != null) {
                        rh1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                bw1 bw1Var = (bw1) obj4;
                e eVar = (e) obj3;
                e97 e97Var2 = (e97) obj2;
                zo5 zo5Var = (zo5) obj;
                if (eVar instanceof nt7) {
                    bw1Var.getNotificationCenter().n((nt7) eVar, 4);
                }
                bw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", e97Var2.k.action.channel_id);
                ((ActionBarLayout) zo5Var).b(zo5Var.getFragmentStack().size() - 1, new bw1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                bw1 bw1Var2 = (bw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                gv0 gv0Var = (gv0) obj;
                ((dr1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    bw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    bw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = bw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                gv0Var.a(user2);
                return;
            default:
                bw1 bw1Var3 = (bw1) obj4;
                e97 e97Var3 = (e97) obj3;
                qd qdVar3 = (qd) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = mp6.d(e97Var3);
                } catch (Throwable th) {
                    ef4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                if (user2 == null && tL_webPage != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                pl.e3(new rda(bw1Var3, qdVar3, zArr2, z4, e97Var3, tL_webPage));
                return;
        }
    }
}
