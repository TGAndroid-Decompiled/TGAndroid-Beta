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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ic7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ic7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override
    public final void run() {
        gg7 gg7Var;
        utd utdVar;
        boolean z;
        ConcurrentHashMap concurrentHashMap;
        boolean z2;
        s8d s8dVar;
        j41 Y;
        SpannableStringBuilder X2;
        SpannableStringBuilder X22;
        boolean z3;
        ww0 ww0Var;
        byte b = this.a;
        flb flbVar = flb.boolTrue;
        s8d s8dVar2 = null;
        boolean z4 = true;
        boolean z5 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gg7 gg7Var2 = (gg7) obj4;
                utd utdVar2 = (utd) obj3;
                bm6 bm6Var = (bm6) obj2;
                bm6 bm6Var2 = (bm6) obj;
                if (utdVar2.new_messages.isEmpty() && utdVar2.new_encrypted_messages.isEmpty()) {
                    gg7Var = gg7Var2;
                    utdVar = utdVar2;
                } else {
                    bm6 bm6Var3 = new bm6();
                    for (int i = 0; i < utdVar2.new_encrypted_messages.size(); i++) {
                        ArrayList g = gg7Var2.getSecretChatHelper().g(utdVar2.new_encrypted_messages.get(i));
                        if (g != null && !g.isEmpty()) {
                            utdVar2.new_messages.addAll(g);
                        }
                    }
                    sq5.T(utdVar2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = gg7Var2.getUserConfig().e();
                    int i2 = 0;
                    while (i2 < utdVar2.new_messages.size()) {
                        fac facVar = utdVar2.new_messages.get(i2);
                        if (!(facVar instanceof uhc)) {
                            z77.E0(facVar);
                            if (!nth.B(facVar.dialog_id)) {
                                gac gacVar = facVar.action;
                                if ((gacVar instanceof wac) && (s8dVar = (s8d) bm6Var.f(gacVar.user_id)) != null && s8dVar.bot) {
                                    facVar.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    facVar.flags |= 64;
                                }
                                gac gacVar2 = facVar.action;
                                if (!(gacVar2 instanceof ebc) && !(gacVar2 instanceof oac)) {
                                    if (facVar.out) {
                                        concurrentHashMap = gg7Var2.V;
                                    } else {
                                        concurrentHashMap = gg7Var2.U;
                                    }
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(facVar.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(gg7Var2.getMessagesStorage().W(facVar.dialog_id, facVar.out));
                                        concurrentHashMap.put(Long.valueOf(facVar.dialog_id), num);
                                    }
                                    if (num.intValue() < facVar.id) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    facVar.unread = z2;
                                    z = false;
                                } else {
                                    z = z5;
                                    facVar.unread = z;
                                    facVar.media_unread = z;
                                }
                            } else {
                                z = z5;
                            }
                            long j = facVar.dialog_id;
                            if (j == e) {
                                facVar.unread = z;
                                facVar.media_unread = z;
                                facVar.out = true;
                            }
                            boolean contains = gg7Var2.q0.contains(Long.valueOf(j));
                            z77 z77Var = new z77(gg7Var2.currentAccount, facVar, bm6Var, bm6Var2, contains, contains);
                            fac facVar2 = z77Var.k;
                            if ((!facVar2.out || facVar2.from_scheduled) && z77Var.T4()) {
                                arrayList.add(z77Var);
                            }
                            ArrayList arrayList2 = (ArrayList) bm6Var3.f(facVar.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                bm6Var3.k(facVar.dialog_id, arrayList2);
                            }
                            arrayList2.add(z77Var);
                        }
                        i2++;
                        z5 = false;
                    }
                    tq3 tq3Var = gg7Var2.getMessagesStorage().a;
                    h17 h17Var = new h17(gg7Var2, arrayList, utdVar2, bm6Var3, (byte) 7);
                    gg7Var = gg7Var2;
                    utdVar = utdVar2;
                    tq3Var.b(h17Var);
                    gg7Var.getSecretChatHelper().m();
                }
                if (!utdVar.other_updates.isEmpty()) {
                    gg7Var.c4(utdVar.other_updates, utdVar.users, utdVar.chats, true, 0);
                }
                if (utdVar instanceof vtd) {
                    gg7Var.d2 = false;
                    gg7Var.getMessagesStorage().R1(utdVar.state.seq);
                    gg7Var.getMessagesStorage().O1(utdVar.state.date);
                    gg7Var.getMessagesStorage().P1(utdVar.state.pts);
                    gg7Var.getMessagesStorage().Q1(utdVar.state.qts);
                    qe4.b("received difference: isUpdating = false");
                    gg7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i3 = 0; i3 < 3; i3++) {
                        gg7Var.e4(i3, 1);
                    }
                } else if (utdVar instanceof xtd) {
                    gg7Var.getMessagesStorage().O1(utdVar.intermediate_state.date);
                    gg7Var.getMessagesStorage().P1(utdVar.intermediate_state.pts);
                    gg7Var.getMessagesStorage().Q1(utdVar.intermediate_state.qts);
                } else if (utdVar instanceof wtd) {
                    gg7Var.d2 = false;
                    gg7Var.getMessagesStorage().R1(utdVar.seq);
                    gg7Var.getMessagesStorage().O1(utdVar.date);
                    gg7Var.getConnectionsManager().setIsUpdating(false);
                    qe4.b("received differenceEmpty: isUpdating = false");
                    for (int i4 = 0; i4 < 3; i4++) {
                        gg7Var.e4(i4, 1);
                    }
                }
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                messagesStorage2.K();
                int i5 = messagesStorage2.w;
                wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                messagesStorage3.K();
                int i6 = messagesStorage3.r;
                wi7 messagesStorage4 = gg7Var.getMessagesStorage();
                messagesStorage4.K();
                int i7 = messagesStorage4.n;
                wi7 messagesStorage5 = gg7Var.getMessagesStorage();
                messagesStorage5.K();
                messagesStorage.G1(i5, i6, i7, messagesStorage5.s);
                if (n21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    wi7 messagesStorage6 = gg7Var.getMessagesStorage();
                    messagesStorage6.K();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    wi7 messagesStorage7 = gg7Var.getMessagesStorage();
                    messagesStorage7.K();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    wi7 messagesStorage8 = gg7Var.getMessagesStorage();
                    messagesStorage8.K();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(utdVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(utdVar.users.size());
                    sb.append(" chats = ");
                    sb.append(utdVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(utdVar.other_updates.size());
                    qe4.b(sb.toString());
                    return;
                }
                return;
            case 1:
                gg7 gg7Var3 = (gg7) obj4;
                sk.c0(gg7Var3.currentAccount, (jxb) obj3, (e) obj2, (v7e) obj, new Object[0]);
                gg7Var3.getNotificationCenter().k(32, new Object[0]);
                return;
            case 2:
                gg7 gg7Var4 = (gg7) obj4;
                sk.c0(gg7Var4.currentAccount, (jxb) obj3, (e) obj2, (a2e) obj, new Object[0]);
                gg7Var4.getNotificationCenter().k(32, new Object[0]);
                return;
            case 3:
                sk.c0(((gg7) obj4).currentAccount, (jxb) obj3, (e) obj2, (q8e) obj, Boolean.FALSE);
                return;
            case 4:
                gaa gaaVar = (gaa) obj;
                if (kr0.b(((hba) obj4).currentAccount).a((c9e) obj3, (ArrayList) obj2, gaaVar)) {
                    gaaVar.run();
                    return;
                }
                return;
            case 5:
                String str = "https://t.me/addstyle/" + ((kkb) obj3).slug;
                new v((a1) obj4, (Context) obj2, str, str, (wue) obj, (byte) 0).show();
                return;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) rf6.M0(2131748112, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i8 = 0;
                while (true) {
                    if (i8 < iArr.length) {
                        if (iArr2[0] == iArr[i8]) {
                            spannableStringBuilder.append((CharSequence) strArr[i8]);
                            spannableStringBuilder.setSpan(new xef(pm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i8++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (zhf.h(zhf.w0).p()) {
                    fn2 fn2Var = new fn2(2131230877, 0);
                    fn2Var.K = 0.7f;
                    fn2Var.r = pm.M(-1.33f);
                    fn2Var.s = pm.M(0.0f);
                    fn2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    fn2 fn2Var2 = new fn2(2131231990, 0);
                    fn2Var2.K = 0.7f;
                    fn2Var2.r = pm.M(-1.33f);
                    fn2Var2.s = pm.M(0.0f);
                    fn2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(fn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                return;
            case 7:
                rk rkVar = (rk) obj4;
                va vaVar = (va) obj3;
                bf[] bfVarArr = (bf[]) obj2;
                View view = (View) obj;
                String trim = rkVar.getText().toString().trim();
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
                    bf bfVar = bfVarArr[0];
                    if (bfVar != null) {
                        bfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        return;
                    }
                    return;
                }
                pm.E3(rkVar);
                return;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                g61[] g61VarArr = (g61[]) obj3;
                i29 i29Var = (i29) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    ft6 ft6Var = new ft6(zArr, g61VarArr, i29Var, (byte) 9);
                    SharedPreferences g1 = gg7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        ft6Var.run();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    String M0 = rf6.M0(2131746139, null);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.V = M0;
                    bfVar2.X = rf6.M0(2131746138, null);
                    alertDialog$Builder.j(rf6.M0(2131746276, null), new n(g1, ft6Var, (byte) 11));
                    qp8.z(null, 2131752532, alertDialog$Builder, null);
                    return;
                }
                return;
            case 9:
                jxb jxbVar = (jxb) obj4;
                yjf yjfVar = (yjf) obj3;
                TLObject tLObject = (TLObject) obj2;
                yjf yjfVar2 = (yjf) obj;
                if (jxbVar != null) {
                    yjfVar.a(jxbVar);
                    return;
                } else if (tLObject instanceof eqd) {
                    yjfVar2.a((eqd) tLObject);
                    return;
                } else {
                    return;
                }
            case 10:
                zp0 zp0Var = (zp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                sp0 sp0Var = (sp0) obj;
                ArrayList arrayList3 = zp0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    zp0Var.p0 = (byte) 20;
                    nsd nsdVar = (nsd) tLObject2;
                    gg7.w1(zp0Var.W).o4(nsdVar.users, false);
                    zp0Var.o0 = nsdVar.next_offset;
                    arrayList3.addAll(nsdVar.boosts);
                    int size = arrayList3.size();
                    int i9 = 0;
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj5 = arrayList3.get(i10);
                        i10++;
                        int i11 = ((glb) obj5).multiplier;
                        if (i11 <= 0) {
                            i11 = 1;
                        }
                        i9 += i11;
                    }
                    zp0Var.f0 = Math.max(0, nsdVar.count - i9);
                    zp0Var.e0 = (TextUtils.isEmpty(nsdVar.next_offset) || zp0Var.f0 <= 0) ? false : false;
                    zp0Var.r0 = nsdVar.count;
                    if (sp0Var != null) {
                        sp0Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 11:
                zp0 zp0Var2 = (zp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                sp0 sp0Var2 = (sp0) obj;
                ArrayList arrayList4 = zp0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    zp0Var2.q0 = (byte) 20;
                    nsd nsdVar2 = (nsd) tLObject3;
                    gg7.w1(zp0Var2.W).o4(nsdVar2.users, false);
                    zp0Var2.n0 = nsdVar2.next_offset;
                    arrayList4.addAll(nsdVar2.boosts);
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj6 = arrayList4.get(i13);
                        i13++;
                        int i14 = ((glb) obj6).multiplier;
                        if (i14 <= 0) {
                            i14 = 1;
                        }
                        i12 += i14;
                    }
                    zp0Var2.d0 = Math.max(0, nsdVar2.count - i12);
                    zp0Var2.c0 = (TextUtils.isEmpty(nsdVar2.next_offset) || zp0Var2.d0 <= 0) ? false : false;
                    zp0Var2.s0 = nsdVar2.count;
                    if (sp0Var2 != null) {
                        sp0Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                jxb jxbVar2 = (jxb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    Y = j41.b0(T);
                } else {
                    Y = j41.Y();
                }
                if (loa.d(flbVar, tLObject4)) {
                    if (arrayList5.size() == 1) {
                        X22 = pm.X2(rf6.a0(null, null, 2131753014, iif.r((s8d) arrayList5.get(0)), str2));
                    } else {
                        X22 = pm.X2(rf6.G(arrayList5.size(), "BotInviteDoneMany", str2));
                    }
                    Y.V(arrayList5, X22, null, null).j();
                    return;
                }
                if (jxbVar2 != null) {
                    if ("BOT_INVITE_ALREADY_STARTED".equals(jxbVar2.text)) {
                        if (arrayList5.size() == 1) {
                            X2 = pm.X2(rf6.a0(null, null, 2131753010, iif.r((s8d) arrayList5.get(0)), str2));
                        } else {
                            X2 = pm.X2(rf6.a0(null, null, 2131753009, str2));
                        }
                        Y.t(X2, null).j();
                        return;
                    }
                    String str3 = jxbVar2.text;
                    if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                        Y.Z(jxbVar2).j();
                        return;
                    }
                }
                Y.t(pm.X2(rf6.a0(null, null, 2131753008, str2)), null).j();
                return;
            case 13:
                fu0 fu0Var = (fu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                jxb jxbVar3 = (jxb) obj;
                ct0 ct0Var = fu0Var.n;
                gu0 gu0Var = fu0Var.r;
                if (!gu0Var.S) {
                    fu0Var.e = false;
                    if (tLObject5 instanceof trd) {
                        trd trdVar = (trd) tLObject5;
                        gg7.w1(gu0.s0(gu0Var)).o4(trdVar.users, false);
                        gg7.w1(gu0.i0(gu0Var)).h4(trdVar.chats, false);
                        if ((trdVar.flags & 1) != 0 && trdVar.next_offset != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3 && TextUtils.equals(str4, trdVar.next_offset)) {
                            fu0Var.h = true;
                        } else {
                            fu0Var.b.addAll(trdVar.history);
                            fu0Var.d = trdVar.next_offset;
                            fu0Var.f = !z3;
                        }
                    } else {
                        fu0Var.h = true;
                        if (jxbVar3 != null) {
                            j41.c0(jxbVar3);
                        }
                    }
                    fu0Var.c.j3.O(false);
                    fu0Var.removeCallbacks(ct0Var);
                    fu0Var.post(ct0Var);
                    return;
                }
                return;
            case 14:
                sy0 sy0Var = (sy0) obj2;
                wu0 wu0Var = (wu0) obj;
                ((k61) obj4).setLoading(false);
                if (loa.d(flbVar, (TLObject) obj3)) {
                    sy0Var.dismiss();
                    wu0Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 15:
                sw0 sw0Var = (sw0) obj4;
                uw0 uw0Var = (uw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (sw0Var.c && ((ww0Var = sw0Var.U) == null || !ww0Var.m(uw0Var))) {
                    qe4.b("notifyEvent " + str5 + " dropped after document change");
                    return;
                }
                sw0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                return;
            case 16:
                x51 x51Var = (x51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                lnb lnbVar = (lnb) obj2;
                fw1 fw1Var = (fw1) obj;
                ArrayList arrayList6 = x51Var.b;
                if (tLObject6 instanceof lnb) {
                    lnb lnbVar2 = (lnb) tLObject6;
                    int indexOf = arrayList6.indexOf(lnbVar);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, lnbVar2);
                        ws7.f(x51Var.a).k(128, new Object[0]);
                        if (fw1Var != null) {
                            fw1Var.run();
                        }
                        x51Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                y71 y71Var = (y71) obj4;
                ((o2a) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    y71Var.d.I0(true);
                    return;
                }
                return;
            case 18:
                y71 y71Var2 = (y71) obj4;
                long[] jArr = (long[]) obj2;
                x71 x71Var = (x71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    y71Var2.d.showDialog(x71Var);
                    return;
                }
                return;
            case 19:
                ((q91) obj4).D0((jxb) obj3, (TLObject) obj2, (Calendar) obj);
                return;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                return;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                return;
            case 22:
                ((yf1) obj4).q0((bf) obj3, (jxb) obj2, (kzd) obj);
                return;
            case 23:
                ((mh1) obj4).P0((Context) obj3, (s8d) obj2, (iub) obj);
                return;
            case 24:
                iub iubVar = (iub) obj4;
                pm.g(iubVar.url);
                new j41(((sy0) obj3).H, (wue) obj2).I(2131623994, rf6.M0(2131754318, null), pm.X2(rf6.a0(null, null, 2131754319, fc.R0(iubVar.commission_permille), iif.r((s8d) obj)))).j();
                return;
            case 25:
                sh1 sh1Var = (sh1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                ph1 ph1Var = (ph1) obj;
                ArrayList arrayList7 = sh1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    sh1Var.Q = (byte) 20;
                    nsd nsdVar3 = (nsd) tLObject7;
                    gg7.w1(sh1Var.b).o4(nsdVar3.users, false);
                    sh1Var.N = nsdVar3.next_offset;
                    arrayList7.addAll(nsdVar3.boosts);
                    int size3 = arrayList7.size();
                    int i15 = 0;
                    int i16 = 0;
                    while (i16 < size3) {
                        Object obj7 = arrayList7.get(i16);
                        i16++;
                        int i17 = ((glb) obj7).multiplier;
                        if (i17 <= 0) {
                            i17 = 1;
                        }
                        i15 += i17;
                    }
                    sh1Var.s = Math.max(0, nsdVar3.count - i15);
                    sh1Var.r = (TextUtils.isEmpty(nsdVar3.next_offset) || sh1Var.s <= 0) ? false : false;
                    sh1Var.S = nsdVar3.count;
                    if (ph1Var != null) {
                        ph1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                sh1 sh1Var2 = (sh1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                ph1 ph1Var2 = (ph1) obj;
                ArrayList arrayList8 = sh1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    sh1Var2.P = (byte) 20;
                    nsd nsdVar4 = (nsd) tLObject8;
                    gg7.w1(sh1Var2.b).o4(nsdVar4.users, false);
                    sh1Var2.O = nsdVar4.next_offset;
                    arrayList8.addAll(nsdVar4.boosts);
                    int size4 = arrayList8.size();
                    int i18 = 0;
                    int i19 = 0;
                    while (i19 < size4) {
                        Object obj8 = arrayList8.get(i19);
                        i19++;
                        int i20 = ((glb) obj8).multiplier;
                        if (i20 <= 0) {
                            i20 = 1;
                        }
                        i18 += i20;
                    }
                    sh1Var2.x = Math.max(0, nsdVar4.count - i18);
                    sh1Var2.w = (TextUtils.isEmpty(nsdVar4.next_offset) || sh1Var2.x <= 0) ? false : false;
                    sh1Var2.R = nsdVar4.count;
                    if (ph1Var2 != null) {
                        ph1Var2.run();
                        return;
                    }
                    return;
                }
                return;
            case 27:
                wu1 wu1Var = (wu1) obj4;
                e eVar = (e) obj3;
                z77 z77Var2 = (z77) obj2;
                fo5 fo5Var = (fo5) obj;
                if (eVar instanceof ss7) {
                    wu1Var.getNotificationCenter().n((ss7) eVar, 4);
                }
                wu1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", z77Var2.k.action.channel_id);
                ((ActionBarLayout) fo5Var).b(fo5Var.getFragmentStack().size() - 1, new wu1(bundle));
                eVar.finishFragment();
                return;
            case 28:
                wu1 wu1Var2 = (wu1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                nv0 nv0Var = (nv0) obj;
                ((tq1) obj3).c(false);
                if (tLObject9 instanceof hid) {
                    hid hidVar = (hid) tLObject9;
                    wu1Var2.getMessagesController().o4(hidVar.users, false);
                    wu1Var2.getMessagesController().h4(hidVar.chats, false);
                    long n = nth.n(hidVar.peer);
                    if (n >= 0) {
                        s8dVar2 = wu1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                nv0Var.a(s8dVar2);
                return;
            default:
                wu1 wu1Var3 = (wu1) obj4;
                wi7 wi7Var = (wi7) obj;
                pnd pndVar = (pnd) ((TLObject) obj3);
                if (((jxb) obj2) == null && !pndVar.messages.isEmpty()) {
                    int i21 = pndVar.messages.get(0).id;
                    z77 z77Var3 = (z77) wu1Var3.L6[0].get(i21);
                    wi7Var.a.b(new xg7(wi7Var, i21, wu1Var3.q6, (byte) 4));
                    if (z77Var3 != null) {
                        fac facVar3 = z77Var3.k;
                        facVar3.media_unread = true;
                        facVar3.mentioned = true;
                    }
                    wu1Var3.k(i21, 0, false, 0, true, 0);
                    return;
                }
                if (pndVar != null) {
                    wu1Var3.I6 = pndVar.count;
                } else {
                    wu1Var3.I6 = 0;
                }
                wi7Var.a.b(new mh7(wi7Var, wu1Var3.b(), wu1Var3.q6, wu1Var3.I6, (byte) 1));
                int i22 = wu1Var3.I6;
                if (i22 == 0) {
                    wu1Var3.J6 = true;
                    wu1Var3.Dc(false);
                    return;
                }
                wu1Var3.C1.c(2, i22, true);
                wu1Var3.ha();
                return;
        }
    }
}
