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
public final class om7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public om7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        pq7 pq7Var;
        d61 Y;
        SpannableStringBuilder W2;
        SpannableStringBuilder W22;
        boolean z3;
        my0 my0Var;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z4 = true;
        boolean z5 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pq7 pq7Var2 = (pq7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                mv6 mv6Var = (mv6) obj2;
                mv6 mv6Var2 = (mv6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    mv6 mv6Var3 = new mv6();
                    for (int i = 0; i < updates_difference.new_encrypted_messages.size(); i++) {
                        ArrayList g = pq7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    wz5.T(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = pq7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            fi7.E0(message);
                            if (!km3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) mv6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = pq7Var2.V;
                                    } else {
                                        concurrentHashMap = pq7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(pq7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                                    z = z5;
                                    message.unread = z;
                                    message.media_unread = z;
                                }
                            } else {
                                z = z5;
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = z;
                                message.media_unread = z;
                                message.out = true;
                            }
                            boolean contains = pq7Var2.q0.contains(Long.valueOf(j));
                            fi7 fi7Var = new fi7(pq7Var2.currentAccount, message, mv6Var, mv6Var2, contains, contains);
                            TLRPC.Message message2 = fi7Var.k;
                            if ((!message2.out || message2.from_scheduled) && fi7Var.R4()) {
                                arrayList.add(fi7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) mv6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                mv6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(fi7Var);
                        }
                        i2++;
                        z5 = false;
                    }
                    pq7Var2.getMessagesStorage().a.b(new yb7(pq7Var2, arrayList, updates_difference, mv6Var3));
                    pq7Var2.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    pq7Var = pq7Var2;
                    pq7Var.c4(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                } else {
                    pq7Var = pq7Var2;
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    pq7Var.d2 = false;
                    pq7Var.getMessagesStorage().P1(updates_difference.state.seq);
                    pq7Var.getMessagesStorage().M1(updates_difference.state.date);
                    pq7Var.getMessagesStorage().N1(updates_difference.state.pts);
                    pq7Var.getMessagesStorage().O1(updates_difference.state.qts);
                    tk4.b("received difference: isUpdating = false");
                    pq7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        pq7Var.e4(i3, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    pq7Var.getMessagesStorage().M1(updates_difference.intermediate_state.date);
                    pq7Var.getMessagesStorage().N1(updates_difference.intermediate_state.pts);
                    pq7Var.getMessagesStorage().O1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    pq7Var.d2 = false;
                    pq7Var.getMessagesStorage().P1(updates_difference.seq);
                    pq7Var.getMessagesStorage().M1(updates_difference.date);
                    pq7Var.getConnectionsManager().setIsUpdating(false);
                    tk4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        pq7Var.e4(i4, 1);
                    }
                }
                et7 messagesStorage = pq7Var.getMessagesStorage();
                et7 messagesStorage2 = pq7Var.getMessagesStorage();
                messagesStorage2.I();
                int i5 = messagesStorage2.w;
                et7 messagesStorage3 = pq7Var.getMessagesStorage();
                messagesStorage3.I();
                int i6 = messagesStorage3.r;
                et7 messagesStorage4 = pq7Var.getMessagesStorage();
                messagesStorage4.I();
                int i7 = messagesStorage4.n;
                et7 messagesStorage5 = pq7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.E1(i5, i6, i7, messagesStorage5.s);
                if (g41.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    et7 messagesStorage6 = pq7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    et7 messagesStorage7 = pq7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    et7 messagesStorage8 = pq7Var.getMessagesStorage();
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
                    tk4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                pq7 pq7Var3 = (pq7) obj4;
                el.c0(pq7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_channels_createChannel) obj, new Object[0]);
                pq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                pq7 pq7Var4 = (pq7) obj4;
                el.c0(pq7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_createChat) obj, new Object[0]);
                pq7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                el.c0(((pq7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLMethod_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                bpa bpaVar = (bpa) obj;
                if (vs0.b(((eqa) obj4).currentAccount).a((TLMethod_messages_forwardMessages) obj3, (ArrayList) obj2, bpaVar)) {
                    bpaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (h8c) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) xo6.M0(2131748142, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new etc(cn.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (hwc.h(hwc.w0).p()) {
                    pr2 pr2Var = new pr2(2131230877, 0);
                    pr2Var.K = 0.7f;
                    pr2Var.r = cn.M(-1.33f);
                    pr2Var.s = cn.M(0.0f);
                    pr2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    pr2 pr2Var2 = new pr2(2131231990, 0);
                    pr2Var2.K = 0.7f;
                    pr2Var2.r = cn.M(-1.33f);
                    pr2Var2.s = cn.M(0.0f);
                    pr2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(pr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                dl dlVar = (dl) obj4;
                va vaVar = (va) obj3;
                ef[] efVarArr = (ef[]) obj2;
                View view = (View) obj;
                String trim = dlVar.getText().toString().trim();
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
                    ef efVar = efVarArr[0];
                    if (efVar != null) {
                        efVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                cn.D3(dlVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                b81[] b81VarArr = (b81[]) obj3;
                bf9 bf9Var = (bf9) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    o57 o57Var = new o57(zArr, b81VarArr, bf9Var, (byte) 8);
                    SharedPreferences f1 = pq7.f1();
                    if (f1.getBoolean("proxycheckstatusip", false)) {
                        o57Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = xo6.M0(2131746169, null);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = M0;
                    efVar2.X = xo6.M0(2131746168, null);
                    alertDialog$Builder.j(xo6.M0(2131746306, null), new n(f1, o57Var, (byte) 11));
                    j19.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                kyc kycVar = (kyc) obj3;
                TLObject tLObject = (TLObject) obj2;
                kyc kycVar2 = (kyc) obj;
                if (tL_error != null) {
                    kycVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    kycVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                kr0 kr0Var = (kr0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                ar0 ar0Var = (ar0) obj;
                ArrayList arrayList3 = kr0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    kr0Var.p0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    pq7.v1(kr0Var.W).o4(tL_premium_boostsList.users, false);
                    kr0Var.o0 = tL_premium_boostsList.next_offset;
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
                    kr0Var.f0 = Math.max(0, tL_premium_boostsList.count - i9);
                    kr0Var.e0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || kr0Var.f0 <= 0) ? false : false;
                    kr0Var.r0 = tL_premium_boostsList.count;
                    if (ar0Var != null) {
                        ar0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                kr0 kr0Var2 = (kr0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                ar0 ar0Var2 = (ar0) obj;
                ArrayList arrayList4 = kr0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    kr0Var2.q0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    pq7.v1(kr0Var2.W).o4(tL_premium_boostsList2.users, false);
                    kr0Var2.n0 = tL_premium_boostsList2.next_offset;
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
                    kr0Var2.d0 = Math.max(0, tL_premium_boostsList2.count - i12);
                    kr0Var2.c0 = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || kr0Var2.d0 <= 0) ? false : false;
                    kr0Var2.s0 = tL_premium_boostsList2.count;
                    if (ar0Var2 != null) {
                        ar0Var2.run();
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
                    Y = d61.b0(T);
                } else {
                    Y = d61.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        W22 = cn.W2(xo6.a0(null, null, 2131753014, uwc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        W22 = cn.W2(xo6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, W22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            W2 = cn.W2(xo6.a0(null, null, 2131753010, uwc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            W2 = cn.W2(xo6.a0(null, null, 2131753009, str2));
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
                Y.t(cn.W2(xo6.a0(null, null, 2131753008, str2)), null).j();
                return;
            case 13:
                vv0 vv0Var = (vv0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                qu0 qu0Var = vv0Var.n;
                wv0 wv0Var = vv0Var.r;
                if (!wv0Var.S) {
                    vv0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        pq7.v1(wv0.s0(wv0Var)).o4(starsStatus.users, false);
                        pq7.v1(wv0.i0(wv0Var)).h4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            vv0Var.h = true;
                        } else {
                            vv0Var.b.addAll(starsStatus.history);
                            vv0Var.d = starsStatus.next_offset;
                            vv0Var.f = !z3;
                        }
                    } else {
                        vv0Var.h = true;
                        if (tL_error3 != null) {
                            d61.e0(tL_error3);
                        }
                    }
                    vv0Var.c.j3.O(false);
                    vv0Var.removeCallbacks(qu0Var);
                    vv0Var.post(qu0Var);
                    return;
                }
                return;
            case 14:
                i01 i01Var = (i01) obj2;
                mw0 mw0Var = (mw0) obj;
                ((f81) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    i01Var.dismiss();
                    mw0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                hy0 hy0Var = (hy0) obj4;
                jy0 jy0Var = (jy0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (hy0Var.c && ((my0Var = hy0Var.U) == null || !my0Var.m(jy0Var))) {
                    tk4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                hy0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                r71 r71Var = (r71) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                iz1 iz1Var = (iz1) obj;
                ArrayList arrayList6 = r71Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        j38.f(r71Var.a).k(128, new Object[0]);
                        if (iz1Var != null) {
                            iz1Var.run();
                        }
                        r71Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                u91 u91Var = (u91) obj4;
                ((wga) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    u91Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                u91 u91Var2 = (u91) obj4;
                long[] jArr = (long[]) obj2;
                t91 t91Var = (t91) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    u91Var2.d.showDialog(t91Var);
                    return;
                }
                return;
            case 19:
                ((ob1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((ai1) obj4).q0((ef) obj3, (TLRPC.TL_error) obj2, (TLMethod_account_updateUsername) obj);
                return;
            case 23:
                ((rj1) obj4).P0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                cn.g(connectedbotstarref.url);
                new d61(((i01) obj3).H, (h8c) obj2).I(2131623994, xo6.M0(2131754318, null), cn.W2(xo6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), uwc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                xj1 xj1Var = (xj1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                uj1 uj1Var = (uj1) obj;
                ArrayList arrayList7 = xj1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    xj1Var.Q = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    pq7.v1(xj1Var.b).o4(tL_premium_boostsList3.users, false);
                    xj1Var.N = tL_premium_boostsList3.next_offset;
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
                    xj1Var.s = Math.max(0, tL_premium_boostsList3.count - i15);
                    xj1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || xj1Var.s <= 0) ? false : false;
                    xj1Var.S = tL_premium_boostsList3.count;
                    if (uj1Var != null) {
                        uj1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                xj1 xj1Var2 = (xj1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                uj1 uj1Var2 = (uj1) obj;
                ArrayList arrayList8 = xj1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    xj1Var2.P = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    pq7.v1(xj1Var2.b).o4(tL_premium_boostsList4.users, false);
                    xj1Var2.O = tL_premium_boostsList4.next_offset;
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
                    xj1Var2.x = Math.max(0, tL_premium_boostsList4.count - i18);
                    xj1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || xj1Var2.x <= 0) ? false : false;
                    xj1Var2.R = tL_premium_boostsList4.count;
                    if (uj1Var2 != null) {
                        uj1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                yx1 yx1Var = (yx1) obj4;
                e eVar = (e) obj3;
                fi7 fi7Var2 = (fi7) obj2;
                hx5 hx5Var = (hx5) obj;
                if (eVar instanceof f38) {
                    yx1Var.getNotificationCenter().n((f38) eVar, 4);
                }
                yx1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", fi7Var2.k.action.channel_id);
                ((ActionBarLayout) hx5Var).b(hx5Var.getFragmentStack().size() - 1, new yx1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                yx1 yx1Var2 = (yx1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                dx0 dx0Var = (dx0) obj;
                ((ct1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    yx1Var2.getMessagesController().o4(tL_contacts_resolvedPeer.users, false);
                    yx1Var2.getMessagesController().h4(tL_contacts_resolvedPeer.chats, false);
                    long n = km3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = yx1Var2.getMessagesController().a2(Long.valueOf(n));
                    }
                }
                dx0Var.a(user2);
                return;
            default:
                yx1 yx1Var3 = (yx1) obj4;
                et7 et7Var = (et7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i21 = messages_messages.messages.get(0).id;
                    fi7 fi7Var3 = (fi7) yx1Var3.K6[0].get(i21);
                    et7Var.a.b(new hr7(et7Var, i21, yx1Var3.p6, (byte) 4));
                    if (fi7Var3 != null) {
                        TLRPC.Message message3 = fi7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    yx1Var3.l(i21, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    yx1Var3.H6 = messages_messages.count;
                } else {
                    yx1Var3.H6 = 0;
                }
                et7Var.a.b(new wr7(et7Var, yx1Var3.c(), yx1Var3.p6, yx1Var3.H6, (byte) 1));
                int i22 = yx1Var3.H6;
                if (i22 == 0) {
                    yx1Var3.I6 = true;
                    yx1Var3.xc(false);
                    return;
                }
                yx1Var3.C1.c(2, i22, true);
                yx1Var3.da();
                return;
        }
    }
}
