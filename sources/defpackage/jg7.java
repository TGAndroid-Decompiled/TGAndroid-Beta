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
public final class jg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jg7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        mk7 mk7Var;
        zkd zkdVar;
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        boolean z2;
        k2d k2dVar;
        v41 Y;
        SpannableStringBuilder X2;
        SpannableStringBuilder X22;
        boolean z3;
        hx0 hx0Var;
        e5d e5dVar;
        boolean z4;
        byte b = this.a;
        psb psbVar = psb.boolTrue;
        k2d k2dVar2 = null;
        boolean z5 = true;
        boolean z6 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                mk7 mk7Var2 = (mk7) obj4;
                zkd zkdVar2 = (zkd) obj3;
                sp6 sp6Var = (sp6) obj2;
                sp6 sp6Var2 = (sp6) obj;
                if (zkdVar2.new_messages.isEmpty() && zkdVar2.new_encrypted_messages.isEmpty()) {
                    mk7Var = mk7Var2;
                    zkdVar = zkdVar2;
                } else {
                    sp6 sp6Var3 = new sp6();
                    for (int i = 0; i < zkdVar2.new_encrypted_messages.size(); i++) {
                        ArrayList g = mk7Var2.getSecretChatHelper().g(zkdVar2.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            zkdVar2.new_messages.addAll(g);
                        }
                    }
                    zt5.T(zkdVar2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = mk7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < zkdVar2.new_messages.size()) {
                        TLRPC.Message message = zkdVar2.new_messages.get(i2);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            dc7.E0(message);
                            if (!gj3.B(message.dialog_id)) {
                                aec aecVar = message.action;
                                if ((aecVar instanceof oec) && (k2dVar = (k2d) sp6Var.f(aecVar.user_id)) != null && k2dVar.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                aec aecVar2 = message.action;
                                if (!(aecVar2 instanceof wec) && !(aecVar2 instanceof gec)) {
                                    if (message.out) {
                                        concurrentHashMap = mk7Var2.V;
                                    } else {
                                        concurrentHashMap = mk7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(mk7Var2.getMessagesStorage().W(message.dialog_id, message.out));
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
                            boolean contains = mk7Var2.q0.contains(Long.valueOf(j));
                            dc7 dc7Var = new dc7(mk7Var2.currentAccount, message, sp6Var, sp6Var2, contains, contains);
                            TLRPC.Message message2 = dc7Var.k;
                            if ((!message2.out || message2.from_scheduled) && dc7Var.T4()) {
                                arrayList.add(dc7Var);
                            }
                            ArrayList arrayList2 = (ArrayList) sp6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                sp6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(dc7Var);
                        }
                        i2++;
                        z6 = false;
                    }
                    js3 js3Var = mk7Var2.getMessagesStorage().a;
                    f57 f57Var = new f57(mk7Var2, arrayList, zkdVar2, sp6Var3, (byte) 7);
                    mk7Var = mk7Var2;
                    zkdVar = zkdVar2;
                    js3Var.b(f57Var);
                    mk7Var.getSecretChatHelper().m();
                }
                if (!zkdVar.other_updates.isEmpty()) {
                    mk7Var.c4(zkdVar.other_updates, zkdVar.users, zkdVar.chats, true, 0);
                }
                if (zkdVar instanceof ald) {
                    mk7Var.d2 = false;
                    mk7Var.getMessagesStorage().R1(zkdVar.state.seq);
                    mk7Var.getMessagesStorage().O1(zkdVar.state.date);
                    mk7Var.getMessagesStorage().P1(zkdVar.state.pts);
                    mk7Var.getMessagesStorage().Q1(zkdVar.state.qts);
                    ug4.b("received difference: isUpdating = false");
                    mk7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        mk7Var.e4(i3, 1);
                    }
                } else if (zkdVar instanceof cld) {
                    mk7Var.getMessagesStorage().O1(zkdVar.intermediate_state.date);
                    mk7Var.getMessagesStorage().P1(zkdVar.intermediate_state.pts);
                    mk7Var.getMessagesStorage().Q1(zkdVar.intermediate_state.qts);
                } else if (zkdVar instanceof bld) {
                    mk7Var.d2 = false;
                    mk7Var.getMessagesStorage().R1(zkdVar.seq);
                    mk7Var.getMessagesStorage().O1(zkdVar.date);
                    mk7Var.getConnectionsManager().setIsUpdating(false);
                    ug4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        mk7Var.e4(i4, 1);
                    }
                }
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                messagesStorage2.K();
                int i5 = messagesStorage2.w;
                cn7 messagesStorage3 = mk7Var.getMessagesStorage();
                messagesStorage3.K();
                int i6 = messagesStorage3.r;
                cn7 messagesStorage4 = mk7Var.getMessagesStorage();
                messagesStorage4.K();
                int i7 = messagesStorage4.n;
                cn7 messagesStorage5 = mk7Var.getMessagesStorage();
                messagesStorage5.K();
                messagesStorage.G1(i5, i6, i7, messagesStorage5.s);
                if (z21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    cn7 messagesStorage6 = mk7Var.getMessagesStorage();
                    messagesStorage6.K();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    cn7 messagesStorage7 = mk7Var.getMessagesStorage();
                    messagesStorage7.K();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    cn7 messagesStorage8 = mk7Var.getMessagesStorage();
                    messagesStorage8.K();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(zkdVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(zkdVar.users.size());
                    sb.append(" chats = ");
                    sb.append(zkdVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(zkdVar.other_updates.size());
                    ug4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                mk7 mk7Var3 = (mk7) obj4;
                qk.c0(mk7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (ysd) obj, new Object[0]);
                mk7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                mk7 mk7Var4 = (mk7) obj4;
                qk.c0(mk7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (uyd) obj, new Object[0]);
                mk7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                qk.c0(((mk7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (pzd) obj, Boolean.FALSE);
                return;
            case 4:
                lga lgaVar = (lga) obj;
                if (sr0.b(((oha) obj4).currentAccount).a((b0e) obj3, (ArrayList) obj2, lgaVar)) {
                    lgaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((urb) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (ule) obj).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r10 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) fj6.M0(2131748112, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new s6f(nm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (t9f.h(t9f.w0).p()) {
                    to2 to2Var = new to2(2131230877, 0);
                    to2Var.K = 0.7f;
                    to2Var.r = nm.M(-1.33f);
                    to2Var.s = nm.M(0.0f);
                    to2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    to2 to2Var2 = new to2(2131231990, 0);
                    to2Var2.K = 0.7f;
                    to2Var2.r = nm.M(-1.33f);
                    to2Var2.s = nm.M(0.0f);
                    to2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(to2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r10.setText(spannableStringBuilder);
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
                s61[] s61VarArr = (s61[]) obj3;
                r79 r79Var = (r79) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    qz6 qz6Var = new qz6(zArr, s61VarArr, r79Var, (byte) 9);
                    SharedPreferences g1 = mk7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        qz6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = fj6.M0(2131746139, null);
                    ze zeVar2 = alertDialog$Builder.a;
                    zeVar2.V = M0;
                    zeVar2.X = fj6.M0(2131746138, null);
                    alertDialog$Builder.j(fj6.M0(2131746276, null), new n(g1, qz6Var, (byte) 11));
                    nu8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                ubf ubfVar = (ubf) obj3;
                TLObject tLObject = (TLObject) obj2;
                ubf ubfVar2 = (ubf) obj;
                if (tL_error != null) {
                    ubfVar.a(tL_error);
                    return;
                } else if (tLObject instanceof phd) {
                    ubfVar2.a((phd) tLObject);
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
                    tjd tjdVar = (tjd) tLObject2;
                    mk7.w1(hq0Var.W).o4(tjdVar.users, false);
                    hq0Var.o0 = tjdVar.next_offset;
                    arrayList3.addAll(tjdVar.boosts);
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
                    hq0Var.f0 = Math.max(0, tjdVar.count - i9);
                    hq0Var.e0 = (TextUtils.isEmpty(tjdVar.next_offset) || hq0Var.f0 <= 0) ? false : false;
                    hq0Var.r0 = tjdVar.count;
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
                    tjd tjdVar2 = (tjd) tLObject3;
                    mk7.w1(hq0Var2.W).o4(tjdVar2.users, false);
                    hq0Var2.n0 = tjdVar2.next_offset;
                    arrayList4.addAll(tjdVar2.boosts);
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
                    hq0Var2.d0 = Math.max(0, tjdVar2.count - i12);
                    hq0Var2.c0 = (TextUtils.isEmpty(tjdVar2.next_offset) || hq0Var2.d0 <= 0) ? false : false;
                    hq0Var2.s0 = tjdVar2.count;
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
                    Y = v41.b0(T);
                } else {
                    Y = v41.Y();
                }
                if (mob.d(psbVar, tLObject4)) {
                    if (arrayList5.size() == 1) {
                        X22 = nm.X2(fj6.a0(null, null, 2131753014, faf.r((k2d) arrayList5.get(0)), str2));
                    } else {
                        X22 = nm.X2(fj6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, X22, null, null).j();
                    return;
                }
                if (tL_error2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                        if (arrayList5.size() == 1) {
                            X2 = nm.X2(fj6.a0(null, null, 2131753010, faf.r((k2d) arrayList5.get(0)), str2));
                        } else {
                            X2 = nm.X2(fj6.a0(null, null, 2131753009, str2));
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
                Y.t(nm.X2(fj6.a0(null, null, 2131753008, str2)), null).j();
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
                    if (tLObject5 instanceof ajd) {
                        ajd ajdVar = (ajd) tLObject5;
                        mk7.w1(ru0.t0(ru0Var)).o4(ajdVar.users, false);
                        mk7.w1(ru0.j0(ru0Var)).h4(ajdVar.chats, false);
                        if ((ajdVar.flags & 1) != 0 && ajdVar.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, ajdVar.next_offset)) {
                            qu0Var.h = true;
                        } else {
                            qu0Var.b.addAll(ajdVar.history);
                            qu0Var.d = ajdVar.next_offset;
                            qu0Var.f = !z3;
                        }
                    } else {
                        qu0Var.h = true;
                        if (tL_error3 != null) {
                            v41.e0(tL_error3);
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
                ((w61) obj4).setLoading(false);
                if (mob.d(psbVar, (TLObject) obj3)) {
                    dz0Var.dismiss();
                    hv0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                dx0 dx0Var = (dx0) obj4;
                fx0 fx0Var = (fx0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (dx0Var.c && ((hx0Var = dx0Var.U) == null || !hx0Var.m(fx0Var))) {
                    ug4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                dx0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                j61 j61Var = (j61) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                eub eubVar = (eub) obj2;
                hx1 hx1Var = (hx1) obj;
                ArrayList arrayList6 = j61Var.b;
                if (tLObject6 instanceof eub) {
                    eub eubVar2 = (eub) tLObject6;
                    int indexOf = arrayList6.indexOf(eubVar);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, eubVar2);
                        ex7.f(j61Var.a).k(128, new Object[0]);
                        if (hx1Var != null) {
                            hx1Var.run();
                        }
                        j61Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                k81 k81Var = (k81) obj4;
                ((p8a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    k81Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                k81 k81Var2 = (k81) obj4;
                long[] jArr = (long[]) obj2;
                j81 j81Var = (j81) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    k81Var2.d.showDialog(j81Var);
                    return;
                }
                return;
            case 19:
                ((ea1) obj4).E0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((ng1) obj4).r0((ze) obj3, (TLRPC.TL_error) obj2, (iqd) obj);
                return;
            case 23:
                ((bi1) obj4).P0((Context) obj3, (k2d) obj2, (yzb) obj);
                return;
            case 24:
                yzb yzbVar = (yzb) obj4;
                nm.g(yzbVar.url);
                new v41(((dz0) obj3).H, (ule) obj2).I(2131623994, fj6.M0(2131754318, null), nm.X2(fj6.a0(null, null, 2131754319, dc.R0(yzbVar.commission_permille), faf.r((k2d) obj)))).j();
                return;
            case 25:
                hi1 hi1Var = (hi1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                ei1 ei1Var = (ei1) obj;
                ArrayList arrayList7 = hi1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    hi1Var.Q = (byte) 20;
                    tjd tjdVar3 = (tjd) tLObject7;
                    mk7.w1(hi1Var.b).o4(tjdVar3.users, false);
                    hi1Var.N = tjdVar3.next_offset;
                    arrayList7.addAll(tjdVar3.boosts);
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
                    hi1Var.s = Math.max(0, tjdVar3.count - i15);
                    hi1Var.r = (TextUtils.isEmpty(tjdVar3.next_offset) || hi1Var.s <= 0) ? false : false;
                    hi1Var.S = tjdVar3.count;
                    if (ei1Var != null) {
                        ei1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                hi1 hi1Var2 = (hi1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                ei1 ei1Var2 = (ei1) obj;
                ArrayList arrayList8 = hi1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    hi1Var2.P = (byte) 20;
                    tjd tjdVar4 = (tjd) tLObject8;
                    mk7.w1(hi1Var2.b).o4(tjdVar4.users, false);
                    hi1Var2.O = tjdVar4.next_offset;
                    arrayList8.addAll(tjdVar4.boosts);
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
                    hi1Var2.x = Math.max(0, tjdVar4.count - i18);
                    hi1Var2.w = (TextUtils.isEmpty(tjdVar4.next_offset) || hi1Var2.x <= 0) ? false : false;
                    hi1Var2.R = tjdVar4.count;
                    if (ei1Var2 != null) {
                        ei1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                yv1 yv1Var = (yv1) obj4;
                e eVar = (e) obj3;
                dc7 dc7Var2 = (dc7) obj2;
                lr5 lr5Var = (lr5) obj;
                if (eVar instanceof ax7) {
                    yv1Var.getNotificationCenter().n((ax7) eVar, 4);
                }
                yv1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", dc7Var2.k.action.channel_id);
                ((ActionBarLayout) lr5Var).b(lr5Var.getFragmentStack().size() - 1, new yv1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                yv1 yv1Var2 = (yv1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                yv0 yv0Var = (yv0) obj;
                ((mr1) obj3).c(false);
                if (tLObject9 instanceof fad) {
                    fad fadVar = (fad) tLObject9;
                    yv1Var2.getMessagesController().o4(fadVar.users, false);
                    yv1Var2.getMessagesController().h4(fadVar.chats, false);
                    long n = gj3.n(fadVar.peer);
                    if (n >= 0) {
                        k2dVar2 = yv1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                yv0Var.a(k2dVar2);
                return;
            default:
                yv1 yv1Var3 = (yv1) obj4;
                dc7 dc7Var3 = (dc7) obj3;
                ze zeVar3 = (ze) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    e5dVar = dt6.d(dc7Var3);
                } catch (Throwable th) {
                    ug4.g(th, true);
                    e5dVar = null;
                    k2dVar2 = th;
                }
                if (k2dVar2 == null && e5dVar != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                nm.h3(new jga(yv1Var3, zeVar3, zArr2, z4, dc7Var3, e5dVar));
                return;
        }
    }
}
