package defpackage;

import android.util.Pair;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class un6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public un6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        e eVar;
        int i;
        x03 x03Var;
        int i2;
        int i3;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        byte b = this.a;
        int i4 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i5 = 0;
        boolean z3 = false;
        switch (b) {
            case 0:
                vn6 vn6Var = (vn6) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                o61 o61Var = vn6Var.b;
                lo6 lo6Var = vn6Var.w;
                vn6Var.s = -1;
                if (tLObject instanceof TLRPC.auth_SentCode) {
                    vn6Var.f = false;
                    o61Var.setLoading(false);
                    gr5 parentLayout = lo6Var.getParentLayout();
                    if (parentLayout != null && parentLayout.getFragmentStack() != null) {
                        List fragmentStack = parentLayout.getFragmentStack();
                        if (fragmentStack.isEmpty()) {
                            eVar = null;
                        } else {
                            eVar = (e) ds1.p(1, fragmentStack);
                        }
                        ArrayList arrayList2 = new ArrayList(fragmentStack);
                        int size = arrayList2.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj4 = arrayList2.get(i6);
                            i6++;
                            e eVar2 = (e) obj4;
                            if ((eVar2 instanceof p) && eVar2 != eVar) {
                                eVar2.removeSelfFromStack();
                            }
                        }
                        if (eVar instanceof p) {
                            ((ActionBarLayout) parentLayout).j(true, false);
                        }
                    }
                    lo6Var.r1(vn6Var.d, (TLRPC.auth_SentCode) tLObject, true);
                    return;
                } else if (tL_error != null) {
                    String str2 = tL_error.text;
                    if (str2 != null && str2.startsWith("FLOOD_WAIT_")) {
                        bm.g3(new qn6(vn6Var, (byte) 0), Integer.parseInt(tL_error.text.substring(11)) * 1000);
                        return;
                    }
                    String str3 = tL_error.text;
                    if (str3 != null && "PHONE_CODE_EXPIRED".equalsIgnoreCase(str3)) {
                        lo6Var.L1(0, true, null, true);
                        lo6Var.A1(ii6.M0(2131745710, null), ii6.M0(2131751980, null));
                        return;
                    }
                    vn6Var.e = tL_error.text;
                    vn6Var.f = false;
                    o61Var.setLoading(false);
                    new m41(lo6Var.a0, null).H(2131624012, ii6.a0(null, null, 2131743436, tL_error.text));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj2;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) obj;
                lo6 lo6Var2 = ((vn6) obj3).w;
                lo6Var2.e = true;
                lo6 lo6Var3 = (lo6) LaunchActivity.M();
                if (lo6Var3 == null) {
                    i = ((e) lo6Var2).currentAccount;
                    lo6Var3 = new lo6(i);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(lo6Var3);
                    }
                }
                lo6Var3.H1(tL_inputStorePaymentAuthCode.phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 2:
                ko6 ko6Var = (ko6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                io6 io6Var = ko6Var.a;
                if (tLObject2 != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject2;
                    if (io6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList3 = ko6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList3 != null) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < arrayList3.size()) {
                                    if (arrayList3.get(i7) != null && ((x03) arrayList3.get(i7)).a.equals(upperCase)) {
                                        x03Var = (x03) arrayList3.get(i7);
                                    } else {
                                        i7++;
                                    }
                                } else {
                                    x03Var = null;
                                }
                            }
                            if (x03Var != null) {
                                io6Var.setText(x03Var.c);
                                ko6Var.F = (byte) 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wq6 wq6Var = (wq6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj2;
                if (((TLRPC.TL_error) obj) == null) {
                    wq6 wq6Var2 = wq6Var.t0.a;
                    while (true) {
                        ArrayList arrayList4 = wq6Var2.k0;
                        if (i5 < arrayList4.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList4.get(i5)).link.equals(tL_chatInviteExported.link)) {
                                oq6 m0 = wq6Var2.m0();
                                arrayList4.remove(i5);
                                wq6Var2.o0(m0);
                                return;
                            }
                            i5++;
                        } else {
                            return;
                        }
                    }
                } else {
                    wq6Var.getClass();
                    return;
                }
            case 4:
                qy6 qy6Var = (qy6) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                qy6Var.R.put(str4, tL_messages_stickerSet);
                qy6Var.S.k(tL_messages_stickerSet.set.id, str4);
                qy6Var.getNotificationCenter().k(64, str4);
                return;
            case 5:
                ((qy6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 6:
                qy6 qy6Var2 = (qy6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ow6 ow6Var = (ow6) obj;
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    bb7 bb7Var = (bb7) arrayList5.get(i8);
                    TLRPC.TL_message e0 = qy6Var2.getMessagesStorage().e0(bb7Var.f1(), bb7.B0(bb7Var.k));
                    TLRPC.Message message = bb7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    bb7Var.k6(false);
                }
                ow6Var.run();
                return;
            case 7:
                qy6 qy6Var3 = (qy6) obj3;
                ArrayList arrayList6 = (ArrayList) obj2;
                zl7 zl7Var = (zl7) obj;
                HashMap hashMap2 = qy6Var3.A1;
                uo6 uo6Var = qy6Var3.B1;
                uo6 uo6Var2 = qy6Var3.z1;
                if (arrayList6 != null) {
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        int intValue = ((Integer) arrayList6.get(i9)).intValue();
                        long j = intValue;
                        zl7 zl7Var2 = (zl7) uo6Var.f(j);
                        if (zl7Var2 != null) {
                            hashMap2.remove(zl7Var2);
                            ArrayList arrayList7 = (ArrayList) uo6Var2.f(zl7Var2.a);
                            if (arrayList7 != null) {
                                int i10 = 0;
                                while (i10 < arrayList7.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList7.get(i10);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList7.remove(i10);
                                        i10--;
                                    }
                                    i10++;
                                }
                                if (arrayList7.isEmpty()) {
                                    uo6Var2.l(zl7Var2.a);
                                }
                            }
                            uo6Var.l(j);
                            qy6Var3.getNotificationCenter().k(72, null, zl7Var2);
                        }
                    }
                    return;
                } else if (zl7Var != null) {
                    hashMap2.remove(zl7Var);
                    uo6Var2.l(zl7Var.a);
                    qy6Var3.getNotificationCenter().k(72, null, zl7Var);
                    return;
                } else {
                    return;
                }
            case 8:
                qy6 qy6Var4 = (qy6) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject3 != null) {
                    boolean z4 = tLObject3 instanceof TL_account.TL_savedRingtoneConverted;
                    uv9 uv9Var = qy6Var4.A0;
                    if (z4) {
                        uv9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject3).document);
                        return;
                    } else {
                        uv9Var.a(document);
                        return;
                    }
                }
                return;
            case 9:
                int i11 = 3;
                qy6 qy6Var5 = (qy6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str5 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = qy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = qy6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        qy6Var5.getMessagesStorage().b.beginTransaction();
                        int size2 = tL_emojiKeywordsDifference.keywords.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i12);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size3 = tL_emojiKeyword.emoticons.size();
                                int i13 = 0;
                                while (i13 < size3) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i11, tL_emojiKeyword.emoticons.get(i13));
                                    executeFast.step();
                                    i13++;
                                    i11 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size4 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i14 = 0; i14 < size4; i14++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i14));
                                    executeFast2.step();
                                }
                            }
                            i12++;
                            i11 = 3;
                        }
                        qy6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = qy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str5);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    bm.f3(new gw6(qy6Var5, str5, (byte) 4));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 10:
                a67 a67Var = (a67) obj;
                zc3 zc3Var = ((g07) obj3).c;
                ji9 f = ((wu5) obj2).f();
                eq eqVar = zc3Var.d;
                r94 r94Var = zc3Var.h;
                r94Var.getClass();
                eqVar.b = zu5.q(f);
                if (!f.isEmpty()) {
                    eqVar.e = (a67) f.get(0);
                    a67Var.getClass();
                    eqVar.f = a67Var;
                }
                if (((a67) eqVar.d) == null) {
                    eqVar.d = eq.e(r94Var, (zu5) eqVar.b, (a67) eqVar.e, (g2c) eqVar.a);
                }
                eqVar.s(r94Var.y0());
                return;
            case 11:
                e47 e47Var = (e47) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                qu6 qu6Var = e47Var.u;
                if (qu6Var != null) {
                    e47Var.t.p0(qu6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    e47Var.h.n0();
                    e47Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 12:
                b47 b47Var = (b47) obj3;
                b37 b37Var = (b37) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                e47 e47Var2 = b47Var.b;
                if (e47Var2.h(b37Var)) {
                    e47Var2.a(keyEvent, false, false);
                } else {
                    v47 v47Var = e47Var2.h;
                    w47 w47Var = b37Var.a;
                    w47Var.getClass();
                    v47Var.getClass();
                    v47Var.g0(1, new i47(v47Var, (byte) 9), w47Var, true);
                }
                b47Var.a = null;
                return;
            case 13:
                e47 e47Var3 = (e47) obj3;
                c37 c37Var = (c37) obj;
                if (!e47Var3.i()) {
                    e47Var3.t();
                    y4f.b(e47Var3.t, c37Var);
                    return;
                }
                return;
            case 14:
                Pair pair = (Pair) obj2;
                ((k67) obj3).b.i.N(((Integer) pair.first).intValue(), (a67) pair.second, (bm2) obj);
                return;
            case 15:
                Pair pair2 = (Pair) obj2;
                ((k67) obj3).b.i.a(((Integer) pair2.first).intValue(), (a67) pair2.second, (Exception) obj);
                return;
            case 16:
                x77 x77Var = (x77) obj3;
                String str6 = (String) obj;
                TLObject tLObject4 = (TLObject) obj2;
                x77Var.F0 = 0;
                if (str6.equals(x77Var.E0) && (tLObject4 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject4;
                    ArrayList arrayList8 = x77Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    x77Var.F("sticker_search_".concat(str6), tL_messages_stickers.stickers);
                    ArrayList arrayList9 = x77Var.B0;
                    if (arrayList9 != null) {
                        i3 = arrayList9.size();
                    } else {
                        i3 = 0;
                    }
                    if (!x77Var.p0 && (arrayList = x77Var.B0) != null && !arrayList.isEmpty()) {
                        x77Var.H();
                        c87 c87Var = x77Var.W;
                        if (x77Var.K() > 0) {
                            z3 = true;
                        }
                        c87Var.a(z3);
                        x77Var.p0 = true;
                    }
                    if (i2 != i3) {
                        x77Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 17:
                x77 x77Var2 = (x77) obj3;
                x77Var2.q0 = null;
                x77Var2.W((uo6) obj, (ArrayList) obj2, true);
                return;
            case 18:
                gc7 gc7Var = (gc7) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                TLObject tLObject5 = (TLObject) obj2;
                ayb aybVar = gc7Var.c;
                TextView textView = gc7Var.f;
                TextView textView2 = gc7Var.e;
                if (tL_error2 != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        textView2.setText(ii6.M0(2131746835, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error2.text)) {
                        gc7Var.F = true;
                        textView2.setText(ii6.M0(2131746839, null));
                        textView.setText(ii6.M0(2131746837, null));
                    } else {
                        textView2.setText(ii6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new m41(x21.a(gc7Var.getContext()), aybVar).g0(tL_error2, false);
                    }
                } else if (tLObject5 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject5).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i15 = calendar.get(6);
                        int i16 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i17 = calendar.get(6);
                        int i18 = calendar.get(1);
                        if (i17 == i15 && i16 == i18) {
                            str = ii6.a0(null, null, 2131746836, ii6.D0().o0().format(new Date(j2)));
                        } else if (i17 + 1 == i15 && i16 == i18) {
                            str = ii6.a0(null, null, 2131746834, ii6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = ii6.a0(null, null, 2131746838, ii6.D0().p0().format(new Date(j2)), ii6.D0().o0().format(new Date(j2)));
                        } else {
                            str = ii6.a0(null, null, 2131746838, ii6.D0().B0().format(new Date(j2)), ii6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = gc7Var.d.animate().alpha(1.0f);
                f73 f73Var = f73.h;
                dt8.u(alpha, f73Var, 320L);
                gc7Var.h.animate().alpha(0.0f).setInterpolator(f73Var).setDuration(320L).start();
                if (gc7Var.F) {
                    int i19 = eyb.c6;
                    xv9 V = eyb.V(eyb.u0(i19, aybVar), 6, 0);
                    czb M = gzb.M(i19);
                    gc7Var.setBackground(V);
                    gzb.j(gc7Var, V, null, M, aybVar);
                    gc7Var.setOnClickListener(new ec7(gc7Var, (byte) 0));
                    return;
                }
                gc7Var.setBackground(null);
                gc7Var.setOnClickListener(null);
                return;
            case 19:
                mj7 mj7Var = (mj7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                uo6 uo6Var3 = mj7Var.X4;
                if (tLObject6 instanceof Vector) {
                    ArrayList<T> arrayList11 = ((Vector) tLObject6).objects;
                    int i20 = 0;
                    z = false;
                    while (i20 < Math.min(arrayList10.size(), arrayList11.size())) {
                        long longValue = ((Long) arrayList10.get(i20)).longValue();
                        if (arrayList11.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList11.get(i20);
                            z = z;
                            if (!tlc.d((TL_account.RequirementToContact) uo6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    uo6Var3.k(longValue, requirementToContact);
                                } else {
                                    uo6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = mj7Var.Y1(longValue);
                            if (Y1 != null) {
                                if (tlc.a(Y1, requirementToContact)) {
                                    mj7Var.getMessagesStorage().p2(Y1, true);
                                }
                            } else {
                                am7 messagesStorage = mj7Var.getMessagesStorage();
                                messagesStorage.a.b(new iw6(messagesStorage, longValue, requirementToContact, (byte) 8));
                            }
                            z = true;
                        }
                        i20++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    mj7Var.getNotificationCenter().k(208, new Object[0]);
                    return;
                }
                return;
            case 20:
                mj7 mj7Var2 = (mj7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i21 = (int) jArr[1];
                mj7Var2.getSendMessagesHelper().c0(i21);
                mj7Var2.getSendMessagesHelper().h0(i21, false);
                sv7 notificationCenter = mj7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i21);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                mj7Var2.getNotificationCenter().k(22, Integer.valueOf(i21), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 21:
                ((mj7) obj3).getNotificationCenter().k(185, (dyb) obj2, (cyb) obj);
                return;
            case 22:
                de[] deVarArr = (de[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar3 = (e) obj;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new jp1(zArr, (byte) 4));
                    eVar3.showDialog(deVarArr[0]);
                    return;
                }
                return;
            case 23:
                mj7 mj7Var3 = (mj7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                uo6 uo6Var4 = mj7Var3.T;
                ArrayList arrayList12 = mj7Var3.y;
                if (longSparseIntArray != null) {
                    int i22 = 0;
                    z2 = false;
                    while (i22 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i22);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) uo6Var4.f(keyAt);
                        int i23 = i4;
                        if (dialog == null) {
                            int i24 = 0;
                            while (true) {
                                if (i24 < arrayList12.size()) {
                                    if (((TLRPC.Dialog) arrayList12.get(i24)).id == keyAt) {
                                        uo6Var4.k(keyAt, (TLRPC.Dialog) arrayList12.get(i24));
                                        dialog = (TLRPC.Dialog) arrayList12.get(i24);
                                    } else {
                                        i24++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z5 = o21.a;
                            mj7Var3.d0.put(keyAt, longSparseIntArray.valueAt(i22));
                        } else {
                            int i25 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i22);
                            dialog.unread_count = valueAt;
                            boolean z6 = o21.a;
                            if (i25 != 0) {
                                if (valueAt == 0) {
                                    mj7Var3.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = mj7Var3.l0();
                                    }
                                }
                            } else if (!dialog.unread_mark && valueAt != 0) {
                                mj7Var3.p2(keyAt, 0L, null);
                                if (!z2) {
                                    z2 = mj7Var3.l0();
                                }
                            }
                        }
                        i22++;
                        i4 = i23;
                    }
                } else {
                    z2 = false;
                }
                int i26 = i4;
                if (longSparseIntArray2 != null) {
                    for (int i27 = 0; i27 < longSparseIntArray2.size(); i27++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) uo6Var4.f(longSparseIntArray2.keyAt(i27));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i27);
                            if (mj7Var3.p0.contains(Long.valueOf(dialog2.id))) {
                                sv7 notificationCenter2 = mj7Var3.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i26] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i28 = 0;
                                while (true) {
                                    ri7[] ri7VarArr = mj7Var3.N;
                                    if (i28 < ri7VarArr.length) {
                                        ri7 ri7Var = ri7VarArr[i28];
                                        if (ri7Var != null && (ri7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i28++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = mj7Var3.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    mj7Var3.i5(null);
                    mj7Var3.getNotificationCenter().k(3, new Object[0]);
                }
                mj7Var3.getNotificationCenter().k(i26, 256);
                if (longSparseIntArray != null) {
                    mj7Var3.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 24:
                ((mj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (pg7) obj);
                return;
            case 25:
                ((mj7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (lk3) obj);
                return;
            case 26:
                mj7 mj7Var4 = (mj7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                mj7Var4.k4(updates.users, false);
                mj7Var4.d4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 27:
                mj7 mj7Var5 = (mj7) obj3;
                ArrayList arrayList13 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList13.isEmpty()) {
                    bm.f3(new ae7(mj7Var5, arrayList13, (byte) 6));
                }
                mj7Var5.getMessagesStorage().n1(updates_channeldifference.new_messages, true, false, false, mj7Var5.getDownloadController().l(), false, 0, 0L);
                return;
            case 28:
                ((mj7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            default:
                mj7 mj7Var6 = (mj7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                mj7Var6.getMessagesStorage().S1(chatFull, false);
                sv7 notificationCenter3 = mj7Var6.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                return;
        }
    }

    public un6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
