package defpackage;

import android.util.Pair;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class kl6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kl6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        e03 e03Var;
        int i;
        int i2;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        ah7 ah7Var;
        boolean z3;
        SparseIntArray sparseIntArray;
        byte b = this.a;
        int i3 = 2;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i4 = 0;
        int i5 = 0;
        boolean z4 = false;
        switch (b) {
            case 0:
                sl6 sl6Var = (sl6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                pl6 pl6Var = sl6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (pl6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = sl6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList2.size()) {
                                    if (arrayList2.get(i6) != null && ((e03) arrayList2.get(i6)).a.equals(upperCase)) {
                                        e03Var = (e03) arrayList2.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    e03Var = null;
                                }
                            }
                            if (e03Var != null) {
                                pl6Var.setText(e03Var.c);
                                sl6Var.F = (byte) 0;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                do6 do6Var = (do6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    do6 do6Var2 = do6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = do6Var2.k0;
                        if (i4 < arrayList3.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList3.get(i4)).link.equals(tL_chatInviteExported.link)) {
                                vn6 l0 = do6Var2.l0();
                                arrayList3.remove(i4);
                                do6Var2.n0(l0);
                                return;
                            }
                            i4++;
                        } else {
                            return;
                        }
                    }
                } else {
                    do6Var.getClass();
                    return;
                }
            case 2:
                iw6 iw6Var = (iw6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                iw6Var.R.put(str2, tL_messages_stickerSet);
                iw6Var.S.k(tL_messages_stickerSet.set.id, str2);
                iw6Var.getNotificationCenter().k(62, str2);
                return;
            case 3:
                ((iw6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 4:
                iw6 iw6Var2 = (iw6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                gu6 gu6Var = (gu6) obj;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    u87 u87Var = (u87) arrayList4.get(i7);
                    TLRPC.TL_message e0 = iw6Var2.getMessagesStorage().e0(u87Var.f1(), u87.B0(u87Var.k));
                    TLRPC.Message message = u87Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    u87Var.h6(false);
                }
                gu6Var.run();
                return;
            case 5:
                iw6 iw6Var3 = (iw6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                oj7 oj7Var = (oj7) obj;
                HashMap hashMap2 = iw6Var3.A1;
                bm6 bm6Var = iw6Var3.B1;
                bm6 bm6Var2 = iw6Var3.z1;
                if (arrayList5 != null) {
                    for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                        int intValue = ((Integer) arrayList5.get(i8)).intValue();
                        long j = intValue;
                        oj7 oj7Var2 = (oj7) bm6Var.f(j);
                        if (oj7Var2 != null) {
                            hashMap2.remove(oj7Var2);
                            ArrayList arrayList6 = (ArrayList) bm6Var2.f(oj7Var2.a);
                            if (arrayList6 != null) {
                                int i9 = 0;
                                while (i9 < arrayList6.size()) {
                                    TLRPC.Message message2 = (TLRPC.Message) arrayList6.get(i9);
                                    if (message2 == null || message2.id == intValue) {
                                        arrayList6.remove(i9);
                                        i9--;
                                    }
                                    i9++;
                                }
                                if (arrayList6.isEmpty()) {
                                    bm6Var2.l(oj7Var2.a);
                                }
                            }
                            bm6Var.l(j);
                            iw6Var3.getNotificationCenter().k(70, null, oj7Var2);
                        }
                    }
                    return;
                } else if (oj7Var != null) {
                    hashMap2.remove(oj7Var);
                    bm6Var2.l(oj7Var.a);
                    iw6Var3.getNotificationCenter().k(70, null, oj7Var);
                    return;
                } else {
                    return;
                }
            case 6:
                iw6 iw6Var4 = (iw6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z5 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    hs9 hs9Var = iw6Var4.A0;
                    if (z5) {
                        hs9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        return;
                    } else {
                        hs9Var.a(document);
                        return;
                    }
                }
                return;
            case 7:
                iw6 iw6Var5 = (iw6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = iw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = iw6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        iw6Var5.getMessagesStorage().b.beginTransaction();
                        int size = tL_emojiKeywordsDifference.keywords.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i10);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size2 = tL_emojiKeyword.emoticons.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(3, tL_emojiKeyword.emoticons.get(i11));
                                    executeFast.step();
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size3 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i12 = 0; i12 < size3; i12++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i12));
                                    executeFast2.step();
                                }
                            }
                        }
                        iw6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = iw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    pl.e3(new yt6(iw6Var5, str3, (byte) 4));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 8:
                t37 t37Var = (t37) obj;
                ec3 ec3Var = ((yx6) obj3).c;
                te9 f = ((hs5) obj2).f();
                rp rpVar = ec3Var.d;
                u84 u84Var = ec3Var.h;
                u84Var.getClass();
                rpVar.b = ks5.q(f);
                if (!f.isEmpty()) {
                    rpVar.e = (t37) f.get(0);
                    t37Var.getClass();
                    rpVar.f = t37Var;
                }
                if (((t37) rpVar.d) == null) {
                    rpVar.d = rp.e(u84Var, (ks5) rpVar.b, (t37) rpVar.e, (txb) rpVar.a);
                }
                rpVar.s(u84Var.y0());
                return;
            case 9:
                w17 w17Var = (w17) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                js6 js6Var = w17Var.u;
                if (js6Var != null) {
                    w17Var.t.p0(js6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    w17Var.h.n0();
                    w17Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 10:
                t17 t17Var = (t17) obj3;
                u07 u07Var = (u07) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                w17 w17Var2 = t17Var.b;
                if (w17Var2.h(u07Var)) {
                    w17Var2.a(keyEvent, false, false);
                } else {
                    o27 o27Var = w17Var2.h;
                    p27 p27Var = u07Var.a;
                    p27Var.getClass();
                    o27Var.getClass();
                    o27Var.g0(1, new a27(o27Var, (byte) 9), p27Var, true);
                }
                t17Var.a = null;
                return;
            case 11:
                w17 w17Var3 = (w17) obj3;
                v07 v07Var = (v07) obj;
                if (!w17Var3.i()) {
                    w17Var3.t();
                    j0f.b(w17Var3.t, v07Var);
                    return;
                }
                return;
            case 12:
                Pair pair = (Pair) obj2;
                ((d47) obj3).b.i.N(((Integer) pair.first).intValue(), (t37) pair.second, (hl2) obj);
                return;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((d47) obj3).b.i.h(((Integer) pair2.first).intValue(), (t37) pair2.second, (Exception) obj);
                return;
            case 14:
                q57 q57Var = (q57) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                q57Var.F0 = 0;
                if (str4.equals(q57Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = q57Var.B0;
                    if (arrayList7 != null) {
                        i = arrayList7.size();
                    } else {
                        i = 0;
                    }
                    q57Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = q57Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    if (!q57Var.p0 && (arrayList = q57Var.B0) != null && !arrayList.isEmpty()) {
                        q57Var.H();
                        v57 v57Var = q57Var.W;
                        if (q57Var.K() > 0) {
                            z4 = true;
                        }
                        v57Var.a(z4);
                        q57Var.p0 = true;
                    }
                    if (i != i2) {
                        q57Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                q57 q57Var2 = (q57) obj3;
                q57Var2.q0 = null;
                q57Var2.W((bm6) obj, (ArrayList) obj2, true);
                return;
            case 16:
                y97 y97Var = (y97) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                stb stbVar = y97Var.c;
                TextView textView = y97Var.f;
                TextView textView2 = y97Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(qf6.M0(2131746907, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        y97Var.F = true;
                        textView2.setText(qf6.M0(2131746911, null));
                        textView.setText(qf6.M0(2131746909, null));
                    } else {
                        textView2.setText(qf6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new c41(n21.a(y97Var.getContext()), stbVar).g0(tL_error, false);
                    }
                } else if (tLObject4 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject4).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i13 = calendar.get(6);
                        int i14 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i15 = calendar.get(6);
                        int i16 = calendar.get(1);
                        if (i15 == i13 && i14 == i16) {
                            str = qf6.a0(null, null, 2131746908, qf6.D0().o0().format(new Date(j2)));
                        } else if (i15 + 1 == i13 && i14 == i16) {
                            str = qf6.a0(null, null, 2131746906, qf6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = qf6.a0(null, null, 2131746910, qf6.D0().p0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2)));
                        } else {
                            str = qf6.a0(null, null, 2131746910, qf6.D0().B0().format(new Date(j2)), qf6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = y97Var.d.animate().alpha(1.0f);
                k63 k63Var = k63.h;
                op8.t(alpha, k63Var, 320L);
                y97Var.h.animate().alpha(0.0f).setInterpolator(k63Var).setDuration(320L).start();
                if (y97Var.F) {
                    int i17 = wtb.i6;
                    fg0 Y = wtb.Y(wtb.v0(i17, stbVar), 6, 0);
                    qub M = uub.M(i17);
                    y97Var.setBackground(Y);
                    uub.j(y97Var, Y, null, M, stbVar);
                    y97Var.setOnClickListener(new oe5(y97Var, (byte) 27));
                    return;
                }
                y97Var.setBackground(null);
                y97Var.setOnClickListener(null);
                return;
            case 17:
                ah7 ah7Var2 = (ah7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                bm6 bm6Var3 = ah7Var2.V4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i18 = 0;
                    z = false;
                    while (i18 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i18)).longValue();
                        if (arrayList10.get(i18) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i18);
                            z = z;
                            if (!mhc.d((TL_account.RequirementToContact) bm6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    bm6Var3.k(longValue, requirementToContact);
                                } else {
                                    bm6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = ah7Var2.Y1(longValue);
                            if (Y1 != null) {
                                if (mhc.a(Y1, requirementToContact)) {
                                    ah7Var2.getMessagesStorage().m2(Y1, true);
                                }
                            } else {
                                pj7 messagesStorage = ah7Var2.getMessagesStorage();
                                messagesStorage.a.b(new au6(messagesStorage, longValue, requirementToContact, (byte) 8));
                            }
                            z = true;
                        }
                        i18++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    ah7Var2.getNotificationCenter().k(206, new Object[0]);
                    return;
                }
                return;
            case 18:
                ah7 ah7Var3 = (ah7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i19 = (int) jArr[1];
                ah7Var3.getSendMessagesHelper().c0(i19);
                ah7Var3.getSendMessagesHelper().h0(i19, false);
                es7 notificationCenter = ah7Var3.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i19);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                ah7Var3.getNotificationCenter().k(22, Integer.valueOf(i19), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 19:
                qd[] qdVarArr = (qd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                qd qdVar = qdVarArr[0];
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new dp1(zArr, (byte) 4));
                    eVar.showDialog(qdVarArr[0]);
                    return;
                }
                return;
            case 20:
                ah7 ah7Var4 = (ah7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                bm6 bm6Var4 = ah7Var4.T;
                ArrayList arrayList11 = ah7Var4.y;
                if (longSparseIntArray != null) {
                    int i20 = 0;
                    z2 = false;
                    while (i20 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i20);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bm6Var4.f(keyAt);
                        int i21 = i3;
                        if (dialog == null) {
                            int i22 = 0;
                            while (true) {
                                if (i22 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i22)).id == keyAt) {
                                        bm6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i22));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i22);
                                    } else {
                                        i22++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z6 = e21.a;
                            ah7Var4.d0.put(keyAt, longSparseIntArray.valueAt(i20));
                        } else {
                            int i23 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i20);
                            dialog.unread_count = valueAt;
                            boolean z7 = e21.a;
                            if (i23 != 0) {
                                if (valueAt == 0) {
                                    ah7Var = ah7Var4;
                                    ah7Var.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = ah7Var.l0();
                                    }
                                    ah7Var4 = ah7Var;
                                }
                            } else {
                                ah7Var = ah7Var4;
                                if (!dialog.unread_mark && valueAt != 0) {
                                    ah7Var.p2(keyAt, 0L, null);
                                    ah7Var4 = ah7Var;
                                    if (!z2) {
                                        z2 = ah7Var4.l0();
                                    }
                                }
                                ah7Var4 = ah7Var;
                            }
                        }
                        i20++;
                        i3 = i21;
                    }
                } else {
                    z2 = false;
                }
                int i24 = i3;
                if (longSparseIntArray2 != null) {
                    for (int i25 = 0; i25 < longSparseIntArray2.size(); i25++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) bm6Var4.f(longSparseIntArray2.keyAt(i25));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i25);
                            if (ah7Var4.p0.contains(Long.valueOf(dialog2.id))) {
                                es7 notificationCenter2 = ah7Var4.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i24] = valueOf5;
                                notificationCenter2.k(94, objArr);
                            }
                            if (!z2) {
                                int i26 = 0;
                                while (true) {
                                    gg7[] gg7VarArr = ah7Var4.N;
                                    if (i26 < gg7VarArr.length) {
                                        gg7 gg7Var = gg7VarArr[i26];
                                        if (gg7Var != null && (gg7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i26++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = ah7Var4.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    ah7Var4.i5(null);
                    ah7Var4.getNotificationCenter().k(3, new Object[0]);
                }
                ah7Var4.getNotificationCenter().k(i24, 256);
                if (longSparseIntArray != null) {
                    ah7Var4.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 21:
                ((ah7) obj3).getNotificationCenter().k(183, (vtb) obj2, (utb) obj);
                return;
            case 22:
                ah7 ah7Var5 = (ah7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                ah7Var5.k4(updates.users, false);
                ah7Var5.d4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 23:
                ((ah7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (fe7) obj);
                return;
            case 24:
                ((ah7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (pj3) obj);
                return;
            case 25:
                ah7 ah7Var6 = (ah7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    pl.e3(new nb7(ah7Var6, arrayList12, (byte) 7));
                }
                ah7Var6.getMessagesStorage().l1(updates_channeldifference.new_messages, true, false, false, ah7Var6.getDownloadController().l(), false, 0, 0L);
                return;
            case 26:
                ((ah7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            case 27:
                ah7 ah7Var7 = (ah7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                ah7Var7.getMessagesStorage().Q1(chatFull, false);
                es7 notificationCenter3 = ah7Var7.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(31, chatFull, 0, bool2, bool2);
                return;
            case 28:
                vg7 vg7Var = (vg7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = vg7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (vg7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((u87) arrayList14.get(0)).F0() != null && !arrayList13.isEmpty() && ((u87) arrayList13.get(0)).F0() != null && ((u87) arrayList14.get(0)).F0().id == ((u87) arrayList13.get(0)).F0().id) {
                            arrayList13.remove(0);
                        } else {
                            arrayList14.clear();
                        }
                    }
                    vg7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    if (arrayList14.size() >= vg7Var.d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    vg7Var.e = z3;
                }
                vg7Var.f = false;
                es7.f(vg7Var.a).k(247, vg7Var);
                return;
            default:
                pj7 pj7Var = (pj7) obj3;
                ArrayList arrayList15 = (ArrayList) obj2;
                pb7 pb7Var = (pb7) obj;
                pj7Var.getClass();
                int size4 = arrayList15.size();
                while (i5 < size4) {
                    Object obj4 = arrayList15.get(i5);
                    i5++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj4;
                    long n = vh3.n(ephemeralMessage.peer_id);
                    long n2 = vh3.n(ephemeralMessage.from_id);
                    int i27 = ephemeralMessage.anchor_msg_id;
                    ap3 ap3Var = pj7Var.o0;
                    int i28 = ephemeralMessage.id;
                    bm6 bm6Var5 = (bm6) ap3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) bm6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        bm6Var5.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i27, i28);
                    TLRPC.Message c0 = pj7Var.c0(n, i27);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                pj7Var.i1(arrayList15, true);
                pb7Var.run();
                return;
        }
    }

    public kl6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
