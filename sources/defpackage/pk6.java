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
public final class pk6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pk6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        kz2 kz2Var;
        int i;
        int i2;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        fg7 fg7Var;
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
                xk6 xk6Var = (xk6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                uk6 uk6Var = xk6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (uk6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = xk6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList2.size()) {
                                    if (arrayList2.get(i6) != null && ((kz2) arrayList2.get(i6)).a.equals(upperCase)) {
                                        kz2Var = (kz2) arrayList2.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    kz2Var = null;
                                }
                            }
                            if (kz2Var != null) {
                                uk6Var.setText(kz2Var.c);
                                xk6Var.F = (byte) 0;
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
                jn6 jn6Var = (jn6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    jn6 jn6Var2 = jn6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = jn6Var2.k0;
                        if (i4 < arrayList3.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList3.get(i4)).link.equals(tL_chatInviteExported.link)) {
                                bn6 k0 = jn6Var2.k0();
                                arrayList3.remove(i4);
                                jn6Var2.m0(k0);
                                return;
                            }
                            i4++;
                        } else {
                            return;
                        }
                    }
                } else {
                    jn6Var.getClass();
                    return;
                }
            case 2:
                ov6 ov6Var = (ov6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ov6Var.R.put(str2, tL_messages_stickerSet);
                ov6Var.S.k(tL_messages_stickerSet.set.id, str2);
                ov6Var.getNotificationCenter().k(62, str2);
                return;
            case 3:
                ((ov6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 4:
                ov6 ov6Var2 = (ov6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                mt6 mt6Var = (mt6) obj;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    a87 a87Var = (a87) arrayList4.get(i7);
                    TLRPC.TL_message e0 = ov6Var2.getMessagesStorage().e0(a87Var.e1(), a87.B0(a87Var.k));
                    TLRPC.Message message = a87Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    a87Var.f6(false);
                }
                mt6Var.run();
                return;
            case 5:
                ov6 ov6Var3 = (ov6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ui7 ui7Var = (ui7) obj;
                HashMap hashMap2 = ov6Var3.A1;
                gl6 gl6Var = ov6Var3.B1;
                gl6 gl6Var2 = ov6Var3.z1;
                if (arrayList5 != null) {
                    for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                        int intValue = ((Integer) arrayList5.get(i8)).intValue();
                        long j = intValue;
                        ui7 ui7Var2 = (ui7) gl6Var.f(j);
                        if (ui7Var2 != null) {
                            hashMap2.remove(ui7Var2);
                            ArrayList arrayList6 = (ArrayList) gl6Var2.f(ui7Var2.a);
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
                                    gl6Var2.l(ui7Var2.a);
                                }
                            }
                            gl6Var.l(j);
                            ov6Var3.getNotificationCenter().k(70, null, ui7Var2);
                        }
                    }
                    return;
                } else if (ui7Var != null) {
                    hashMap2.remove(ui7Var);
                    gl6Var2.l(ui7Var.a);
                    ov6Var3.getNotificationCenter().k(70, null, ui7Var);
                    return;
                } else {
                    return;
                }
            case 6:
                ov6 ov6Var4 = (ov6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z5 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    qr9 qr9Var = ov6Var4.A0;
                    if (z5) {
                        qr9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        return;
                    } else {
                        qr9Var.a(document);
                        return;
                    }
                }
                return;
            case 7:
                int i10 = 3;
                ov6 ov6Var5 = (ov6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = ov6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = ov6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        ov6Var5.getMessagesStorage().b.beginTransaction();
                        int size = tL_emojiKeywordsDifference.keywords.size();
                        int i11 = 0;
                        while (i11 < size) {
                            TLRPC.EmojiKeyword emojiKeyword = tL_emojiKeywordsDifference.keywords.get(i11);
                            if (emojiKeyword instanceof TLRPC.TL_emojiKeyword) {
                                TLRPC.TL_emojiKeyword tL_emojiKeyword = (TLRPC.TL_emojiKeyword) emojiKeyword;
                                String lowerCase = tL_emojiKeyword.keyword.toLowerCase();
                                int size2 = tL_emojiKeyword.emoticons.size();
                                int i12 = 0;
                                while (i12 < size2) {
                                    executeFast.requery();
                                    executeFast.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast.bindString(2, lowerCase);
                                    executeFast.bindString(i10, tL_emojiKeyword.emoticons.get(i12));
                                    executeFast.step();
                                    i12++;
                                    i10 = 3;
                                }
                            } else if (emojiKeyword instanceof TLRPC.TL_emojiKeywordDeleted) {
                                TLRPC.TL_emojiKeywordDeleted tL_emojiKeywordDeleted = (TLRPC.TL_emojiKeywordDeleted) emojiKeyword;
                                String lowerCase2 = tL_emojiKeywordDeleted.keyword.toLowerCase();
                                int size3 = tL_emojiKeywordDeleted.emoticons.size();
                                for (int i13 = 0; i13 < size3; i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tL_emojiKeywordsDifference.lang_code);
                                    executeFast2.bindString(2, lowerCase2);
                                    executeFast2.bindString(3, tL_emojiKeywordDeleted.emoticons.get(i13));
                                    executeFast2.step();
                                }
                            }
                            i11++;
                            i10 = 3;
                        }
                        ov6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = ov6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    gl.d3(new et6(ov6Var5, str3, (byte) 4));
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 8:
                z27 z27Var = (z27) obj;
                kb3 kb3Var = ((fx6) obj3).c;
                ce9 f = ((mr5) obj2).f();
                dp dpVar = kb3Var.d;
                z74 z74Var = kb3Var.h;
                z74Var.getClass();
                dpVar.b = pr5.q(f);
                if (!f.isEmpty()) {
                    dpVar.e = (z27) f.get(0);
                    z27Var.getClass();
                    dpVar.f = z27Var;
                }
                if (((z27) dpVar.d) == null) {
                    dpVar.d = dp.e(z74Var, (pr5) dpVar.b, (z27) dpVar.e, (zwb) dpVar.a);
                }
                dpVar.s(z74Var.y0());
                return;
            case 9:
                c17 c17Var = (c17) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                pr6 pr6Var = c17Var.u;
                if (pr6Var != null) {
                    c17Var.t.p0(pr6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    c17Var.h.n0();
                    c17Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 10:
                z07 z07Var = (z07) obj3;
                b07 b07Var = (b07) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                c17 c17Var2 = z07Var.b;
                if (c17Var2.h(b07Var)) {
                    c17Var2.a(keyEvent, false, false);
                } else {
                    u17 u17Var = c17Var2.h;
                    v17 v17Var = b07Var.a;
                    v17Var.getClass();
                    u17Var.getClass();
                    u17Var.g0(1, new g17(u17Var, (byte) 9), v17Var, true);
                }
                z07Var.a = null;
                return;
            case 11:
                c17 c17Var3 = (c17) obj3;
                c07 c07Var = (c07) obj;
                if (!c17Var3.i()) {
                    c17Var3.t();
                    lze.b(c17Var3.t, c07Var);
                    return;
                }
                return;
            case 12:
                Pair pair = (Pair) obj2;
                ((j37) obj3).b.i.N(((Integer) pair.first).intValue(), (z27) pair.second, (tk2) obj);
                return;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((j37) obj3).b.i.h(((Integer) pair2.first).intValue(), (z27) pair2.second, (Exception) obj);
                return;
            case 14:
                w47 w47Var = (w47) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                w47Var.F0 = 0;
                if (str4.equals(w47Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = w47Var.B0;
                    if (arrayList7 != null) {
                        i = arrayList7.size();
                    } else {
                        i = 0;
                    }
                    w47Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = w47Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    if (!w47Var.p0 && (arrayList = w47Var.B0) != null && !arrayList.isEmpty()) {
                        w47Var.H();
                        b57 b57Var = w47Var.W;
                        if (w47Var.K() > 0) {
                            z4 = true;
                        }
                        b57Var.a(z4);
                        w47Var.p0 = true;
                    }
                    if (i != i2) {
                        w47Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                w47 w47Var2 = (w47) obj3;
                w47Var2.q0 = null;
                w47Var2.W((gl6) obj, (ArrayList) obj2, true);
                return;
            case 16:
                e97 e97Var = (e97) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                ysb ysbVar = e97Var.c;
                TextView textView = e97Var.f;
                TextView textView2 = e97Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(ve6.M0(2131746912, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        e97Var.F = true;
                        textView2.setText(ve6.M0(2131746916, null));
                        textView.setText(ve6.M0(2131746914, null));
                    } else {
                        textView2.setText(ve6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new p31(a21.a(e97Var.getContext()), ysbVar).g0(tL_error, false);
                    }
                } else if (tLObject4 instanceof TLRPC.TL_outboxReadDate) {
                    long j2 = ((TLRPC.TL_outboxReadDate) tLObject4).date * 1000;
                    try {
                        Calendar calendar = Calendar.getInstance();
                        int i14 = calendar.get(6);
                        int i15 = calendar.get(1);
                        calendar.setTimeInMillis(j2);
                        int i16 = calendar.get(6);
                        int i17 = calendar.get(1);
                        if (i16 == i14 && i15 == i17) {
                            str = ve6.a0(null, null, 2131746913, ve6.D0().o0().format(new Date(j2)));
                        } else if (i16 + 1 == i14 && i15 == i17) {
                            str = ve6.a0(null, null, 2131746911, ve6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = ve6.a0(null, null, 2131746915, ve6.D0().p0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2)));
                        } else {
                            str = ve6.a0(null, null, 2131746915, ve6.D0().B0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = e97Var.d.animate().alpha(1.0f);
                q53 q53Var = q53.h;
                yo8.t(alpha, q53Var, 320L);
                e97Var.h.animate().alpha(0.0f).setInterpolator(q53Var).setDuration(320L).start();
                if (e97Var.F) {
                    int i18 = ctb.i6;
                    rf0 Y = ctb.Y(ctb.v0(i18, ysbVar), 6, 0);
                    wtb M = aub.M(i18);
                    e97Var.setBackground(Y);
                    aub.j(e97Var, Y, null, M, ysbVar);
                    e97Var.setOnClickListener(new td5(e97Var, (byte) 27));
                    return;
                }
                e97Var.setBackground(null);
                e97Var.setOnClickListener(null);
                return;
            case 17:
                fg7 fg7Var2 = (fg7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i19 = (int) jArr[1];
                fg7Var2.getSendMessagesHelper().c0(i19);
                fg7Var2.getSendMessagesHelper().h0(i19, false);
                nr7 notificationCenter = fg7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i19);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                fg7Var2.getNotificationCenter().k(22, Integer.valueOf(i19), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 18:
                fg7 fg7Var3 = (fg7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                gl6 gl6Var3 = fg7Var3.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i20 = 0;
                    z = false;
                    while (i20 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i20)).longValue();
                        if (arrayList10.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i20);
                            z = z;
                            if (!ogc.d((TL_account.RequirementToContact) gl6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    gl6Var3.k(longValue, requirementToContact);
                                } else {
                                    gl6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = fg7Var3.Y1(longValue);
                            if (Y1 != null) {
                                if (ogc.a(Y1, requirementToContact)) {
                                    fg7Var3.getMessagesStorage().l2(Y1, true);
                                }
                            } else {
                                vi7 messagesStorage = fg7Var3.getMessagesStorage();
                                messagesStorage.a.c(new gt6(messagesStorage, longValue, requirementToContact, (byte) 8));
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
                    fg7Var3.getNotificationCenter().k(206, new Object[0]);
                    return;
                }
                return;
            case 19:
                hd[] hdVarArr = (hd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                hd hdVar = hdVarArr[0];
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new oo1(zArr, (byte) 4));
                    eVar.showDialog(hdVarArr[0]);
                    return;
                }
                return;
            case 20:
                fg7 fg7Var4 = (fg7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                gl6 gl6Var4 = fg7Var4.R;
                ArrayList arrayList11 = fg7Var4.y;
                if (longSparseIntArray != null) {
                    int i21 = 0;
                    z2 = false;
                    while (i21 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i21);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) gl6Var4.f(keyAt);
                        int i22 = i3;
                        if (dialog == null) {
                            int i23 = 0;
                            while (true) {
                                if (i23 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                        gl6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i23);
                                    } else {
                                        i23++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z6 = r11.a;
                            fg7Var4.b0.put(keyAt, longSparseIntArray.valueAt(i21));
                        } else {
                            int i24 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i21);
                            dialog.unread_count = valueAt;
                            boolean z7 = r11.a;
                            if (i24 != 0) {
                                if (valueAt == 0) {
                                    fg7Var = fg7Var4;
                                    fg7Var.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = fg7Var.l0();
                                    }
                                    fg7Var4 = fg7Var;
                                }
                            } else {
                                fg7Var = fg7Var4;
                                if (!dialog.unread_mark && valueAt != 0) {
                                    fg7Var.p2(keyAt, 0L, null);
                                    fg7Var4 = fg7Var;
                                    if (!z2) {
                                        z2 = fg7Var4.l0();
                                    }
                                }
                                fg7Var4 = fg7Var;
                            }
                        }
                        i21++;
                        i3 = i22;
                    }
                } else {
                    z2 = false;
                }
                int i25 = i3;
                if (longSparseIntArray2 != null) {
                    for (int i26 = 0; i26 < longSparseIntArray2.size(); i26++) {
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) gl6Var4.f(longSparseIntArray2.keyAt(i26));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i26);
                            if (fg7Var4.n0.contains(Long.valueOf(dialog2.id))) {
                                nr7 notificationCenter2 = fg7Var4.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i25] = valueOf5;
                                notificationCenter2.k(94, objArr);
                            }
                            if (!z2) {
                                int i27 = 0;
                                while (true) {
                                    lf7[] lf7VarArr = fg7Var4.N;
                                    if (i27 < lf7VarArr.length) {
                                        lf7 lf7Var = lf7VarArr[i27];
                                        if (lf7Var != null && (lf7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i27++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = fg7Var4.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    fg7Var4.h5(null);
                    fg7Var4.getNotificationCenter().k(3, new Object[0]);
                }
                fg7Var4.getNotificationCenter().k(i25, 256);
                if (longSparseIntArray != null) {
                    fg7Var4.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 21:
                ((fg7) obj3).getNotificationCenter().k(183, (btb) obj2, (atb) obj);
                return;
            case 22:
                ((fg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (jd7) obj);
                return;
            case 23:
                ((fg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (vi3) obj);
                return;
            case 24:
                fg7 fg7Var5 = (fg7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                fg7Var5.j4(updates.users, false);
                fg7Var5.c4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 25:
                fg7 fg7Var6 = (fg7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    gl.d3(new ua7(fg7Var6, arrayList12, (byte) 6));
                }
                fg7Var6.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, fg7Var6.getDownloadController().l(), false, 0, 0L);
                return;
            case 26:
                ((fg7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            case 27:
                fg7 fg7Var7 = (fg7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                fg7Var7.getMessagesStorage().P1(chatFull, false);
                nr7 notificationCenter3 = fg7Var7.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(31, chatFull, 0, bool2, bool2);
                return;
            case 28:
                ag7 ag7Var = (ag7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = ag7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (ag7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((a87) arrayList14.get(0)).F0() != null && !arrayList13.isEmpty() && ((a87) arrayList13.get(0)).F0() != null && ((a87) arrayList14.get(0)).F0().id == ((a87) arrayList13.get(0)).F0().id) {
                            arrayList13.remove(0);
                        } else {
                            arrayList14.clear();
                        }
                    }
                    ag7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    if (arrayList14.size() >= ag7Var.d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ag7Var.e = z3;
                }
                ag7Var.f = false;
                nr7.f(ag7Var.a).k(247, ag7Var);
                return;
            default:
                vi7 vi7Var = (vi7) obj3;
                ArrayList arrayList15 = (ArrayList) obj2;
                wa7 wa7Var = (wa7) obj;
                vi7Var.getClass();
                int size4 = arrayList15.size();
                while (i5 < size4) {
                    Object obj4 = arrayList15.get(i5);
                    i5++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj4;
                    long n = bh3.n(ephemeralMessage.peer_id);
                    long n2 = bh3.n(ephemeralMessage.from_id);
                    int i28 = ephemeralMessage.anchor_msg_id;
                    fo3 fo3Var = vi7Var.o0;
                    int i29 = ephemeralMessage.id;
                    gl6 gl6Var5 = (gl6) fo3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) gl6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        gl6Var5.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i28, i29);
                    TLRPC.Message c0 = vi7Var.c0(n, i28);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                vi7Var.h1(arrayList15, true);
                wa7Var.run();
                return;
        }
    }

    public pk6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
