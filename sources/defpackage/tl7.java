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
public final class tl7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tl7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        ep7 ep7Var;
        TLRPC.updates_Difference updates_difference;
        cu6 cu6Var;
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        TLRPC.User user;
        d51 Y;
        SpannableStringBuilder V2;
        SpannableStringBuilder V22;
        boolean z2;
        nx0 nx0Var;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z3 = true;
        int i = 0;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ep7 ep7Var2 = (ep7) obj4;
                TLRPC.updates_Difference updates_difference2 = (TLRPC.updates_Difference) obj3;
                cu6 cu6Var2 = (cu6) obj2;
                cu6 cu6Var3 = (cu6) obj;
                if (updates_difference2.new_messages.isEmpty() && updates_difference2.new_encrypted_messages.isEmpty()) {
                    ep7Var = ep7Var2;
                    updates_difference = updates_difference2;
                } else {
                    cu6 cu6Var4 = new cu6();
                    for (int i2 = 0; i2 < updates_difference2.new_encrypted_messages.size(); i2++) {
                        ArrayList g = ep7Var2.getSecretChatHelper().g(updates_difference2.new_encrypted_messages.get(i2));
                        if (g != null && !g.isEmpty()) {
                            updates_difference2.new_messages.addAll(g);
                        }
                    }
                    py5.T(updates_difference2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = ep7Var2.getUserConfig().e();
                    int i3 = 0;
                    while (i3 < updates_difference2.new_messages.size()) {
                        TLRPC.Message message = updates_difference2.new_messages.get(i3);
                        if (message instanceof TLRPC.TL_messageEmpty) {
                            cu6Var = cu6Var2;
                        } else {
                            ug7.B0(message);
                            if (!gl3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) cu6Var2.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = ep7Var2.V;
                                    } else {
                                        concurrentHashMap = ep7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(ep7Var2.getMessagesStorage().U(message.dialog_id, message.out));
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
                            boolean contains = ep7Var2.q0.contains(Long.valueOf(j));
                            cu6Var = cu6Var2;
                            ug7 ug7Var = new ug7(ep7Var2.currentAccount, message, cu6Var, cu6Var3, contains, contains);
                            TLRPC.Message message2 = ug7Var.k;
                            if ((!message2.out || message2.from_scheduled) && ug7Var.K4()) {
                                arrayList.add(ug7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) cu6Var4.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                cu6Var4.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(ug7Var);
                        }
                        i3++;
                        cu6Var2 = cu6Var;
                    }
                    iu3 iu3Var = ep7Var2.getMessagesStorage().a;
                    j37 j37Var = new j37(ep7Var2, arrayList, updates_difference2, cu6Var4, (byte) 8);
                    ep7Var = ep7Var2;
                    updates_difference = updates_difference2;
                    iu3Var.b(j37Var);
                    ep7Var.getSecretChatHelper().m();
                }
                if (!updates_difference.other_updates.isEmpty()) {
                    ep7Var.Y3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    ep7Var.d2 = false;
                    ep7Var.getMessagesStorage().P1(updates_difference.state.seq);
                    ep7Var.getMessagesStorage().M1(updates_difference.state.date);
                    ep7Var.getMessagesStorage().N1(updates_difference.state.pts);
                    ep7Var.getMessagesStorage().O1(updates_difference.state.qts);
                    pj4.b("received difference: isUpdating = false");
                    ep7Var.getConnectionsManager().setIsUpdating(false);
                    while (i < 3) {
                        ep7Var.a4(i, 1);
                        i++;
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    ep7Var.getMessagesStorage().M1(updates_difference.intermediate_state.date);
                    ep7Var.getMessagesStorage().N1(updates_difference.intermediate_state.pts);
                    ep7Var.getMessagesStorage().O1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    ep7Var.d2 = false;
                    ep7Var.getMessagesStorage().P1(updates_difference.seq);
                    ep7Var.getMessagesStorage().M1(updates_difference.date);
                    ep7Var.getConnectionsManager().setIsUpdating(false);
                    pj4.b("received differenceEmpty: isUpdating = false");
                    while (i < 3) {
                        ep7Var.a4(i, 1);
                        i++;
                    }
                }
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                sr7 messagesStorage2 = ep7Var.getMessagesStorage();
                messagesStorage2.I();
                int i4 = messagesStorage2.w;
                sr7 messagesStorage3 = ep7Var.getMessagesStorage();
                messagesStorage3.I();
                int i5 = messagesStorage3.r;
                sr7 messagesStorage4 = ep7Var.getMessagesStorage();
                messagesStorage4.I();
                int i6 = messagesStorage4.n;
                sr7 messagesStorage5 = ep7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.E1(i4, i5, i6, messagesStorage5.s);
                if (g31.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    sr7 messagesStorage6 = ep7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    sr7 messagesStorage7 = ep7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    sr7 messagesStorage8 = ep7Var.getMessagesStorage();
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
                    pj4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                ep7 ep7Var3 = (ep7) obj4;
                ek.c0(ep7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                ep7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                ep7 ep7Var4 = (ep7) obj4;
                ek.c0(ep7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                ep7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                ek.c0(((ep7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                return;
            case 4:
                kna knaVar = (kna) obj;
                if (vr0.b(((noa) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, knaVar)) {
                    knaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (f6c) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) on6.M0(2131748188, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i7 = 0;
                while (true) {
                    if (i7 < iArr.length) {
                        if (iArr2[0] == iArr[i7]) {
                            spannableStringBuilder.append((CharSequence) strArr[i7]);
                            spannableStringBuilder.setSpan(new wqc(cm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i7++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (ztc.h(ztc.w0).p()) {
                    mq2 mq2Var = new mq2(2131230876, 0);
                    mq2Var.K = 0.7f;
                    mq2Var.r = cm.M(-1.33f);
                    mq2Var.s = cm.M(0.0f);
                    mq2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    mq2 mq2Var2 = new mq2(2131231989, 0);
                    mq2Var2.K = 0.7f;
                    mq2Var2.r = cm.M(-1.33f);
                    mq2Var2.s = cm.M(0.0f);
                    mq2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(mq2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                dk dkVar = (dk) obj4;
                va vaVar = (va) obj3;
                ee[] eeVarArr = (ee[]) obj2;
                View view = (View) obj;
                String trim = dkVar.getText().toString().trim();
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
                    ee eeVar = eeVarArr[0];
                    if (eeVar != null) {
                        eeVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                cm.C3(dkVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                b71[] b71VarArr = (b71[]) obj3;
                jd9 jd9Var = (jd9) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    e47 e47Var = new e47(zArr, b71VarArr, jd9Var, (byte) 8);
                    SharedPreferences e1 = ep7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        e47Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = on6.M0(2131746214, null);
                    ee eeVar2 = alertDialog$Builder.a;
                    eeVar2.V = M0;
                    eeVar2.X = on6.M0(2131746213, null);
                    alertDialog$Builder.j(on6.M0(2131746351, null), new n(e1, e47Var, (byte) 11));
                    wz8.z(null, 2131752564, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                yvc yvcVar = (yvc) obj3;
                TLObject tLObject = (TLObject) obj2;
                yvc yvcVar2 = (yvc) obj;
                if (tL_error != null) {
                    yvcVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    yvcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                kq0 kq0Var = (kq0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                aq0 aq0Var = (aq0) obj;
                ArrayList arrayList3 = kq0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    kq0Var.p0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    ep7.s1(kq0Var.W).k4(tL_premium_boostsList.users, false);
                    kq0Var.o0 = tL_premium_boostsList.next_offset;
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
                    kq0Var.f0 = Math.max(0, tL_premium_boostsList.count - i8);
                    kq0Var.e0 = (TextUtils.isEmpty(tL_premium_boostsList.next_offset) || kq0Var.f0 <= 0) ? false : false;
                    kq0Var.r0 = tL_premium_boostsList.count;
                    if (aq0Var != null) {
                        aq0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                kq0 kq0Var2 = (kq0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                aq0 aq0Var2 = (aq0) obj;
                ArrayList arrayList4 = kq0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    kq0Var2.q0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    ep7.s1(kq0Var2.W).k4(tL_premium_boostsList2.users, false);
                    kq0Var2.n0 = tL_premium_boostsList2.next_offset;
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
                    kq0Var2.d0 = Math.max(0, tL_premium_boostsList2.count - i11);
                    kq0Var2.c0 = (TextUtils.isEmpty(tL_premium_boostsList2.next_offset) || kq0Var2.d0 <= 0) ? false : false;
                    kq0Var2.s0 = tL_premium_boostsList2.count;
                    if (aq0Var2 != null) {
                        aq0Var2.run();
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
                    Y = d51.b0(S);
                } else {
                    Y = d51.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        V22 = cm.V2(on6.a0(null, null, 2131753046, muc.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        V22 = cm.V2(on6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, V22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            V2 = cm.V2(on6.a0(null, null, 2131753042, muc.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            V2 = cm.V2(on6.a0(null, null, 2131753041, str2));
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
                Y.t(cm.V2(on6.a0(null, null, 2131753040, str2)), null).j();
                return;
            case 13:
                wu0 wu0Var = (wu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                rt0 rt0Var = wu0Var.n;
                xu0 xu0Var = wu0Var.r;
                if (!xu0Var.S) {
                    wu0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        ep7.s1(xu0.s0(xu0Var)).k4(starsStatus.users, false);
                        ep7.s1(xu0.i0(xu0Var)).d4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            wu0Var.h = true;
                        } else {
                            wu0Var.b.addAll(starsStatus.history);
                            wu0Var.d = starsStatus.next_offset;
                            wu0Var.f = !z2;
                        }
                    } else {
                        wu0Var.h = true;
                        if (tL_error3 != null) {
                            d51.e0(tL_error3);
                        }
                    }
                    wu0Var.c.k3.O(false);
                    wu0Var.removeCallbacks(rt0Var);
                    wu0Var.post(rt0Var);
                    return;
                }
                return;
            case 14:
                jz0 jz0Var = (jz0) obj2;
                nv0 nv0Var = (nv0) obj;
                ((f71) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    jz0Var.dismiss();
                    nv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                ix0 ix0Var = (ix0) obj4;
                kx0 kx0Var = (kx0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (ix0Var.c && ((nx0Var = ix0Var.U) == null || !nx0Var.m(kx0Var))) {
                    pj4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                ix0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                r61 r61Var = (r61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                iy1 iy1Var = (iy1) obj;
                ArrayList arrayList6 = r61Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        v18.f(r61Var.a).k(128, new Object[0]);
                        if (iy1Var != null) {
                            iy1Var.run();
                        }
                        r61Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                u81 u81Var = (u81) obj4;
                ((gfa) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    u81Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                u81 u81Var2 = (u81) obj4;
                long[] jArr = (long[]) obj2;
                t81 t81Var = (t81) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    u81Var2.d.showDialog(t81Var);
                    return;
                }
                return;
            case 19:
                ((pa1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((ch1) obj4).q0((ee) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                return;
            case 23:
                ((ti1) obj4).P0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                return;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                cm.g(connectedbotstarref.url);
                new d51(((jz0) obj3).H, (f6c) obj2).I(2131623994, on6.M0(2131754318, null), cm.V2(on6.a0(null, null, 2131754319, fc.R0(connectedbotstarref.commission_permille), muc.r((TLRPC.User) obj)))).j();
                return;
            case 25:
                zi1 zi1Var = (zi1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                wi1 wi1Var = (wi1) obj;
                ArrayList arrayList7 = zi1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    zi1Var.Q = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    ep7.s1(zi1Var.b).k4(tL_premium_boostsList3.users, false);
                    zi1Var.N = tL_premium_boostsList3.next_offset;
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
                    zi1Var.s = Math.max(0, tL_premium_boostsList3.count - i14);
                    zi1Var.r = (TextUtils.isEmpty(tL_premium_boostsList3.next_offset) || zi1Var.s <= 0) ? false : false;
                    zi1Var.S = tL_premium_boostsList3.count;
                    if (wi1Var != null) {
                        wi1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                zi1 zi1Var2 = (zi1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                wi1 wi1Var2 = (wi1) obj;
                ArrayList arrayList8 = zi1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    zi1Var2.P = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    ep7.s1(zi1Var2.b).k4(tL_premium_boostsList4.users, false);
                    zi1Var2.O = tL_premium_boostsList4.next_offset;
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
                    zi1Var2.x = Math.max(0, tL_premium_boostsList4.count - i17);
                    zi1Var2.w = (TextUtils.isEmpty(tL_premium_boostsList4.next_offset) || zi1Var2.x <= 0) ? false : false;
                    zi1Var2.R = tL_premium_boostsList4.count;
                    if (wi1Var2 != null) {
                        wi1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                zw1 zw1Var = (zw1) obj4;
                e eVar = (e) obj3;
                ug7 ug7Var2 = (ug7) obj2;
                aw5 aw5Var = (aw5) obj;
                if (eVar instanceof r18) {
                    zw1Var.getNotificationCenter().n((r18) eVar, 4);
                }
                zw1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ug7Var2.k.action.channel_id);
                ((ActionBarLayout) aw5Var).b(aw5Var.getFragmentStack().size() - 1, new zw1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                zw1 zw1Var2 = (zw1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                ew0 ew0Var = (ew0) obj;
                ((es1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    zw1Var2.getMessagesController().k4(tL_contacts_resolvedPeer.users, false);
                    zw1Var2.getMessagesController().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gl3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = zw1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                ew0Var.a(user2);
                return;
            default:
                zw1 zw1Var3 = (zw1) obj4;
                sr7 sr7Var = (sr7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i20 = messages_messages.messages.get(0).id;
                    ug7 ug7Var3 = (ug7) zw1Var3.J6[0].get(i20);
                    sr7Var.a.b(new vp7(sr7Var, i20, zw1Var3.o6, (byte) 4));
                    if (ug7Var3 != null) {
                        TLRPC.Message message3 = ug7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    zw1Var3.l(i20, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    zw1Var3.G6 = messages_messages.count;
                } else {
                    zw1Var3.G6 = 0;
                }
                sr7Var.a.b(new lq7(sr7Var, zw1Var3.c(), zw1Var3.o6, zw1Var3.G6, (byte) 1));
                int i21 = zw1Var3.G6;
                if (i21 == 0) {
                    zw1Var3.H6 = true;
                    zw1Var3.sc(false);
                    return;
                }
                zw1Var3.B1.c(2, i21, true);
                zw1Var3.aa();
                return;
        }
    }
}
