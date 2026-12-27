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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class dm7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dm7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        kq7 kq7Var;
        x51 Y;
        SpannableStringBuilder X2;
        SpannableStringBuilder X22;
        boolean z3;
        hy0 hy0Var;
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
                kq7 kq7Var2 = (kq7) obj4;
                eqc eqcVar = (eqc) obj3;
                fv6 fv6Var = (fv6) obj2;
                fv6 fv6Var2 = (fv6) obj;
                if (!eqcVar.new_messages.isEmpty() || !eqcVar.new_encrypted_messages.isEmpty()) {
                    fv6 fv6Var3 = new fv6();
                    for (int i = 0; i < eqcVar.new_encrypted_messages.size(); i++) {
                        ArrayList g = kq7Var2.getSecretChatHelper().g(eqcVar.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            eqcVar.new_messages.addAll(g);
                        }
                    }
                    nz5.T(eqcVar.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = kq7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < eqcVar.new_messages.size()) {
                        TLRPC.Message message = eqcVar.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            vh7.E0(message);
                            if (!dm3.B(message.dialog_id)) {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) fv6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if (!(messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) && !(messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    if (message.out) {
                                        concurrentHashMap = kq7Var2.V;
                                    } else {
                                        concurrentHashMap = kq7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(kq7Var2.getMessagesStorage().V(message.dialog_id, message.out));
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
                            boolean contains = kq7Var2.q0.contains(Long.valueOf(j));
                            vh7 vh7Var = new vh7(kq7Var2.currentAccount, message, fv6Var, fv6Var2, contains, contains);
                            TLRPC.Message message2 = vh7Var.k;
                            if ((!message2.out || message2.from_scheduled) && vh7Var.R4()) {
                                arrayList.add(vh7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) fv6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                fv6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(vh7Var);
                        }
                        i2++;
                        z5 = false;
                    }
                    kq7Var2.getMessagesStorage().a.b(new qb7(kq7Var2, arrayList, eqcVar, fv6Var3));
                    kq7Var2.getSecretChatHelper().m();
                }
                if (!eqcVar.other_updates.isEmpty()) {
                    kq7Var = kq7Var2;
                    kq7Var.e4(eqcVar.other_updates, eqcVar.users, eqcVar.chats, true, 0);
                } else {
                    kq7Var = kq7Var2;
                }
                if (eqcVar instanceof fqc) {
                    kq7Var.d2 = false;
                    kq7Var.getMessagesStorage().Q1(eqcVar.state.seq);
                    kq7Var.getMessagesStorage().N1(eqcVar.state.date);
                    kq7Var.getMessagesStorage().O1(eqcVar.state.pts);
                    kq7Var.getMessagesStorage().P1(eqcVar.state.qts);
                    mk4.b("received difference: isUpdating = false");
                    kq7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        kq7Var.g4(i3, 1);
                    }
                } else if (eqcVar instanceof hqc) {
                    kq7Var.getMessagesStorage().N1(eqcVar.intermediate_state.date);
                    kq7Var.getMessagesStorage().O1(eqcVar.intermediate_state.pts);
                    kq7Var.getMessagesStorage().P1(eqcVar.intermediate_state.qts);
                } else if (eqcVar instanceof gqc) {
                    kq7Var.d2 = false;
                    kq7Var.getMessagesStorage().Q1(eqcVar.seq);
                    kq7Var.getMessagesStorage().N1(eqcVar.date);
                    kq7Var.getConnectionsManager().setIsUpdating(false);
                    mk4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        kq7Var.g4(i4, 1);
                    }
                }
                at7 messagesStorage = kq7Var.getMessagesStorage();
                at7 messagesStorage2 = kq7Var.getMessagesStorage();
                messagesStorage2.J();
                int i5 = messagesStorage2.w;
                at7 messagesStorage3 = kq7Var.getMessagesStorage();
                messagesStorage3.J();
                int i6 = messagesStorage3.r;
                at7 messagesStorage4 = kq7Var.getMessagesStorage();
                messagesStorage4.J();
                int i7 = messagesStorage4.n;
                at7 messagesStorage5 = kq7Var.getMessagesStorage();
                messagesStorage5.J();
                messagesStorage.F1(i5, i6, i7, messagesStorage5.s);
                if (a41.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    at7 messagesStorage6 = kq7Var.getMessagesStorage();
                    messagesStorage6.J();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    at7 messagesStorage7 = kq7Var.getMessagesStorage();
                    messagesStorage7.J();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    at7 messagesStorage8 = kq7Var.getMessagesStorage();
                    messagesStorage8.J();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(eqcVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(eqcVar.users.size());
                    sb.append(" chats = ");
                    sb.append(eqcVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(eqcVar.other_updates.size());
                    mk4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                kq7 kq7Var3 = (kq7) obj4;
                dl.c0(kq7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (ayc) obj, new Object[0]);
                kq7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                kq7 kq7Var4 = (kq7) obj4;
                dl.c0(kq7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (x3d) obj, new Object[0]);
                kq7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                dl.c0(((kq7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (s4d) obj, Boolean.FALSE);
                return;
            case 4:
                toa toaVar = (toa) obj;
                if (qs0.b(((wpa) obj4).currentAccount).a((e5d) obj3, (ArrayList) obj2, toaVar)) {
                    toaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (krd) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) qo6.M0(2131748145, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (mfe.h(mfe.w0).p()) {
                    hr2 hr2Var = new hr2(2131230877, 0);
                    hr2Var.K = 0.7f;
                    hr2Var.r = an.M(-1.33f);
                    hr2Var.s = an.M(0.0f);
                    hr2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    hr2 hr2Var2 = new hr2(2131231990, 0);
                    hr2Var2.K = 0.7f;
                    hr2Var2.r = an.M(-1.33f);
                    hr2Var2.s = an.M(0.0f);
                    hr2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(hr2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                cl clVar = (cl) obj4;
                va vaVar = (va) obj3;
                df[] dfVarArr = (df[]) obj2;
                View view = (View) obj;
                String trim = clVar.getText().toString().trim();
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
                    df dfVar = dfVarArr[0];
                    if (dfVar != null) {
                        dfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                an.E3(clVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                v71[] v71VarArr = (v71[]) obj3;
                ye9 ye9Var = (ye9) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    h57 h57Var = new h57(zArr, v71VarArr, ye9Var, (byte) 8);
                    SharedPreferences g1 = kq7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        h57Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = qo6.M0(2131746172, null);
                    df dfVar2 = alertDialog$Builder.a;
                    dfVar2.V = M0;
                    dfVar2.X = qo6.M0(2131746171, null);
                    alertDialog$Builder.j(qo6.M0(2131746309, null), new n(g1, h57Var, (byte) 11));
                    g19.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                qhe qheVar = (qhe) obj3;
                TLObject tLObject = (TLObject) obj2;
                qhe qheVar2 = (qhe) obj;
                if (tL_error != null) {
                    qheVar.a(tL_error);
                    return;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    qheVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                fr0 fr0Var = (fr0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                wq0 wq0Var = (wq0) obj;
                ArrayList arrayList3 = fr0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    fr0Var.p0 = (byte) 20;
                    mpc mpcVar = (mpc) tLObject2;
                    kq7.w1(fr0Var.W).q4(mpcVar.users, false);
                    fr0Var.o0 = mpcVar.next_offset;
                    arrayList3.addAll(mpcVar.boosts);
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
                    fr0Var.f0 = Math.max(0, mpcVar.count - i9);
                    fr0Var.e0 = (TextUtils.isEmpty(mpcVar.next_offset) || fr0Var.f0 <= 0) ? false : false;
                    fr0Var.r0 = mpcVar.count;
                    if (wq0Var != null) {
                        wq0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                fr0 fr0Var2 = (fr0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                wq0 wq0Var2 = (wq0) obj;
                ArrayList arrayList4 = fr0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    fr0Var2.q0 = (byte) 20;
                    mpc mpcVar2 = (mpc) tLObject3;
                    kq7.w1(fr0Var2.W).q4(mpcVar2.users, false);
                    fr0Var2.n0 = mpcVar2.next_offset;
                    arrayList4.addAll(mpcVar2.boosts);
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
                    fr0Var2.d0 = Math.max(0, mpcVar2.count - i12);
                    fr0Var2.c0 = (TextUtils.isEmpty(mpcVar2.next_offset) || fr0Var2.d0 <= 0) ? false : false;
                    fr0Var2.s0 = mpcVar2.count;
                    if (wq0Var2 != null) {
                        wq0Var2.run();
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
                    Y = x51.b0(T);
                } else {
                    Y = x51.Y();
                }
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    if (arrayList5.size() == 1) {
                        X22 = an.X2(qo6.a0(null, null, 2131753014, zfe.r((TLRPC.User) arrayList5.get(0)), str2));
                    } else {
                        X22 = an.X2(qo6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, X22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            X2 = an.X2(qo6.a0(null, null, 2131753010, zfe.r((TLRPC.User) arrayList5.get(0)), str2));
                        } else {
                            X2 = an.X2(qo6.a0(null, null, 2131753009, str2));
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
                Y.t(an.X2(qo6.a0(null, null, 2131753008, str2)), null).j();
                return;
            case 13:
                qv0 qv0Var = (qv0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                lu0 lu0Var = qv0Var.n;
                rv0 rv0Var = qv0Var.r;
                if (!rv0Var.S) {
                    qv0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        kq7.w1(rv0.t0(rv0Var)).q4(starsStatus.users, false);
                        kq7.w1(rv0.j0(rv0Var)).j4(starsStatus.chats, false);
                        if ((starsStatus.flags & 1) != 0 && starsStatus.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            qv0Var.h = true;
                        } else {
                            qv0Var.b.addAll(starsStatus.history);
                            qv0Var.d = starsStatus.next_offset;
                            qv0Var.f = !z3;
                        }
                    } else {
                        qv0Var.h = true;
                        if (tL_error3 != null) {
                            x51.e0(tL_error3);
                        }
                    }
                    qv0Var.c.j3.O(false);
                    qv0Var.removeCallbacks(lu0Var);
                    qv0Var.post(lu0Var);
                    return;
                }
                return;
            case 14:
                d01 d01Var = (d01) obj2;
                hw0 hw0Var = (hw0) obj;
                ((z71) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    d01Var.dismiss();
                    hw0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                cy0 cy0Var = (cy0) obj4;
                ey0 ey0Var = (ey0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (cy0Var.c && ((hy0Var = cy0Var.U) == null || !hy0Var.m(ey0Var))) {
                    mk4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                cy0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                l71 l71Var = (l71) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                bz1 bz1Var = (bz1) obj;
                ArrayList arrayList6 = l71Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        e38.f(l71Var.a).k(128, new Object[0]);
                        if (bz1Var != null) {
                            bz1Var.run();
                        }
                        l71Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                o91 o91Var = (o91) obj4;
                ((pga) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    o91Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                o91 o91Var2 = (o91) obj4;
                long[] jArr = (long[]) obj2;
                n91 n91Var = (n91) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    o91Var2.d.showDialog(n91Var);
                    return;
                }
                return;
            case 19:
                ((ib1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((uh1) obj4).r0((df) obj3, (TLRPC.TL_error) obj2, (ivc) obj);
                return;
            case 23:
                j2c j2cVar = (j2c) obj4;
                an.g(j2cVar.url);
                new x51(((d01) obj3).H, (krd) obj2).I(2131623994, qo6.M0(2131754318, null), an.X2(qo6.a0(null, null, 2131754319, fc.R0(j2cVar.commission_permille), zfe.r((TLRPC.User) obj)))).j();
                return;
            case 24:
                ((lj1) obj4).P0((Context) obj3, (TLRPC.User) obj2, (j2c) obj);
                return;
            case 25:
                rj1 rj1Var = (rj1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                oj1 oj1Var = (oj1) obj;
                ArrayList arrayList7 = rj1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    rj1Var.Q = (byte) 20;
                    mpc mpcVar3 = (mpc) tLObject7;
                    kq7.w1(rj1Var.b).q4(mpcVar3.users, false);
                    rj1Var.N = mpcVar3.next_offset;
                    arrayList7.addAll(mpcVar3.boosts);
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
                    rj1Var.s = Math.max(0, mpcVar3.count - i15);
                    rj1Var.r = (TextUtils.isEmpty(mpcVar3.next_offset) || rj1Var.s <= 0) ? false : false;
                    rj1Var.S = mpcVar3.count;
                    if (oj1Var != null) {
                        oj1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                rj1 rj1Var2 = (rj1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                oj1 oj1Var2 = (oj1) obj;
                ArrayList arrayList8 = rj1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    rj1Var2.P = (byte) 20;
                    mpc mpcVar4 = (mpc) tLObject8;
                    kq7.w1(rj1Var2.b).q4(mpcVar4.users, false);
                    rj1Var2.O = mpcVar4.next_offset;
                    arrayList8.addAll(mpcVar4.boosts);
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
                    rj1Var2.x = Math.max(0, mpcVar4.count - i18);
                    rj1Var2.w = (TextUtils.isEmpty(mpcVar4.next_offset) || rj1Var2.x <= 0) ? false : false;
                    rj1Var2.R = mpcVar4.count;
                    if (oj1Var2 != null) {
                        oj1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                rx1 rx1Var = (rx1) obj4;
                e eVar = (e) obj3;
                vh7 vh7Var2 = (vh7) obj2;
                yw5 yw5Var = (yw5) obj;
                if (eVar instanceof a38) {
                    rx1Var.getNotificationCenter().n((a38) eVar, 4);
                }
                rx1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", vh7Var2.k.action.channel_id);
                ((ActionBarLayout) yw5Var).b(yw5Var.getFragmentStack().size() - 1, new rx1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                rx1 rx1Var2 = (rx1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                yw0 yw0Var = (yw0) obj;
                ((ws1) obj3).c(false);
                if (tLObject9 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject9;
                    rx1Var2.getMessagesController().q4(ijcVar.users, false);
                    rx1Var2.getMessagesController().j4(ijcVar.chats, false);
                    long n = dm3.n(ijcVar.peer);
                    if (n >= 0) {
                        user2 = rx1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                yw0Var.a(user2);
                return;
            default:
                rx1 rx1Var3 = (rx1) obj4;
                at7 at7Var = (at7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i21 = messages_messages.messages.get(0).id;
                    vh7 vh7Var3 = (vh7) rx1Var3.L6[0].get(i21);
                    at7Var.a.b(new cr7(at7Var, i21, rx1Var3.q6, (byte) 4));
                    if (vh7Var3 != null) {
                        TLRPC.Message message3 = vh7Var3.k;
                        message3.media_unread = true;
                        message3.mentioned = true;
                    }
                    rx1Var3.l(i21, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    rx1Var3.I6 = messages_messages.count;
                } else {
                    rx1Var3.I6 = 0;
                }
                at7Var.a.b(new qr7(at7Var, rx1Var3.c(), rx1Var3.q6, rx1Var3.I6, (byte) 1));
                int i22 = rx1Var3.I6;
                if (i22 == 0) {
                    rx1Var3.J6 = true;
                    rx1Var3.Bc(false);
                    return;
                }
                rx1Var3.C1.c(2, i22, true);
                rx1Var3.ha();
                return;
        }
    }
}
