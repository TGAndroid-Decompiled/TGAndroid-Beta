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
public final class ok6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ok6(byte b, Object obj, Object obj2, TLObject tLObject) {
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
                wk6 wk6Var = (wk6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                tk6 tk6Var = wk6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (tk6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = wk6Var.H;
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
                                tk6Var.setText(kz2Var.c);
                                wk6Var.F = (byte) 0;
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
                in6 in6Var = (in6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    in6 in6Var2 = in6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = in6Var2.k0;
                        if (i4 < arrayList3.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList3.get(i4)).link.equals(tL_chatInviteExported.link)) {
                                an6 l0 = in6Var2.l0();
                                arrayList3.remove(i4);
                                in6Var2.n0(l0);
                                return;
                            }
                            i4++;
                        } else {
                            return;
                        }
                    }
                } else {
                    in6Var.getClass();
                    return;
                }
            case 2:
                nv6 nv6Var = (nv6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                nv6Var.R.put(str2, tL_messages_stickerSet);
                nv6Var.S.k(tL_messages_stickerSet.set.id, str2);
                nv6Var.getNotificationCenter().k(62, str2);
                return;
            case 3:
                ((nv6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 4:
                nv6 nv6Var2 = (nv6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                lt6 lt6Var = (lt6) obj;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    z77 z77Var = (z77) arrayList4.get(i7);
                    TLRPC.TL_message e0 = nv6Var2.getMessagesStorage().e0(z77Var.e1(), z77.B0(z77Var.k));
                    TLRPC.Message message = z77Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    z77Var.f6(false);
                }
                lt6Var.run();
                return;
            case 5:
                nv6 nv6Var3 = (nv6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ui7 ui7Var = (ui7) obj;
                HashMap hashMap2 = nv6Var3.A1;
                fl6 fl6Var = nv6Var3.B1;
                fl6 fl6Var2 = nv6Var3.z1;
                if (arrayList5 != null) {
                    for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                        int intValue = ((Integer) arrayList5.get(i8)).intValue();
                        long j = intValue;
                        ui7 ui7Var2 = (ui7) fl6Var.f(j);
                        if (ui7Var2 != null) {
                            hashMap2.remove(ui7Var2);
                            ArrayList arrayList6 = (ArrayList) fl6Var2.f(ui7Var2.a);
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
                                    fl6Var2.l(ui7Var2.a);
                                }
                            }
                            fl6Var.l(j);
                            nv6Var3.getNotificationCenter().k(70, null, ui7Var2);
                        }
                    }
                    return;
                } else if (ui7Var != null) {
                    hashMap2.remove(ui7Var);
                    fl6Var2.l(ui7Var.a);
                    nv6Var3.getNotificationCenter().k(70, null, ui7Var);
                    return;
                } else {
                    return;
                }
            case 6:
                nv6 nv6Var4 = (nv6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z5 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    rr9 rr9Var = nv6Var4.A0;
                    if (z5) {
                        rr9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        return;
                    } else {
                        rr9Var.a(document);
                        return;
                    }
                }
                return;
            case 7:
                int i10 = 3;
                nv6 nv6Var5 = (nv6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = nv6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = nv6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        nv6Var5.getMessagesStorage().b.beginTransaction();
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
                        nv6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = nv6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    gl.d3(new dt6(nv6Var5, str3, (byte) 4));
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 8:
                y27 y27Var = (y27) obj;
                kb3 kb3Var = ((ex6) obj3).c;
                de9 f = ((lr5) obj2).f();
                dp dpVar = kb3Var.d;
                y74 y74Var = kb3Var.h;
                y74Var.getClass();
                dpVar.b = or5.q(f);
                if (!f.isEmpty()) {
                    dpVar.e = (y27) f.get(0);
                    y27Var.getClass();
                    dpVar.f = y27Var;
                }
                if (((y27) dpVar.d) == null) {
                    dpVar.d = dp.e(y74Var, (or5) dpVar.b, (y27) dpVar.e, (bxb) dpVar.a);
                }
                dpVar.s(y74Var.y0());
                return;
            case 9:
                b17 b17Var = (b17) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                or6 or6Var = b17Var.u;
                if (or6Var != null) {
                    b17Var.t.p0(or6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    b17Var.h.n0();
                    b17Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 10:
                y07 y07Var = (y07) obj3;
                a07 a07Var = (a07) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                b17 b17Var2 = y07Var.b;
                if (b17Var2.h(a07Var)) {
                    b17Var2.a(keyEvent, false, false);
                } else {
                    t17 t17Var = b17Var2.h;
                    u17 u17Var = a07Var.a;
                    u17Var.getClass();
                    t17Var.getClass();
                    t17Var.g0(1, new f17(t17Var, (byte) 9), u17Var, true);
                }
                y07Var.a = null;
                return;
            case 11:
                b17 b17Var3 = (b17) obj3;
                b07 b07Var = (b07) obj;
                if (!b17Var3.i()) {
                    b17Var3.t();
                    mze.b(b17Var3.t, b07Var);
                    return;
                }
                return;
            case 12:
                Pair pair = (Pair) obj2;
                ((i37) obj3).b.i.N(((Integer) pair.first).intValue(), (y27) pair.second, (tk2) obj);
                return;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((i37) obj3).b.i.h(((Integer) pair2.first).intValue(), (y27) pair2.second, (Exception) obj);
                return;
            case 14:
                v47 v47Var = (v47) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                v47Var.F0 = 0;
                if (str4.equals(v47Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = v47Var.B0;
                    if (arrayList7 != null) {
                        i = arrayList7.size();
                    } else {
                        i = 0;
                    }
                    v47Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = v47Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    if (!v47Var.p0 && (arrayList = v47Var.B0) != null && !arrayList.isEmpty()) {
                        v47Var.H();
                        a57 a57Var = v47Var.W;
                        if (v47Var.K() > 0) {
                            z4 = true;
                        }
                        a57Var.a(z4);
                        v47Var.p0 = true;
                    }
                    if (i != i2) {
                        v47Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                v47 v47Var2 = (v47) obj3;
                v47Var2.q0 = null;
                v47Var2.W((fl6) obj, (ArrayList) obj2, true);
                return;
            case 16:
                d97 d97Var = (d97) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                atb atbVar = d97Var.c;
                TextView textView = d97Var.f;
                TextView textView2 = d97Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(ue6.M0(2131746907, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        d97Var.F = true;
                        textView2.setText(ue6.M0(2131746911, null));
                        textView.setText(ue6.M0(2131746909, null));
                    } else {
                        textView2.setText(ue6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new p31(a21.a(d97Var.getContext()), atbVar).g0(tL_error, false);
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
                            str = ue6.a0(null, null, 2131746908, ue6.D0().o0().format(new Date(j2)));
                        } else if (i16 + 1 == i14 && i15 == i17) {
                            str = ue6.a0(null, null, 2131746906, ue6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = ue6.a0(null, null, 2131746910, ue6.D0().p0().format(new Date(j2)), ue6.D0().o0().format(new Date(j2)));
                        } else {
                            str = ue6.a0(null, null, 2131746910, ue6.D0().B0().format(new Date(j2)), ue6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = d97Var.d.animate().alpha(1.0f);
                q53 q53Var = q53.h;
                zo8.t(alpha, q53Var, 320L);
                d97Var.h.animate().alpha(0.0f).setInterpolator(q53Var).setDuration(320L).start();
                if (d97Var.F) {
                    int i18 = etb.i6;
                    rf0 Y = etb.Y(etb.v0(i18, atbVar), 6, 0);
                    ytb M = cub.M(i18);
                    d97Var.setBackground(Y);
                    cub.j(d97Var, Y, null, M, atbVar);
                    d97Var.setOnClickListener(new sd5(d97Var, (byte) 27));
                    return;
                }
                d97Var.setBackground(null);
                d97Var.setOnClickListener(null);
                return;
            case 17:
                fg7 fg7Var2 = (fg7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i19 = (int) jArr[1];
                fg7Var2.getSendMessagesHelper().c0(i19);
                fg7Var2.getSendMessagesHelper().h0(i19, false);
                or7 notificationCenter = fg7Var2.getNotificationCenter();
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
                fl6 fl6Var3 = fg7Var3.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i20 = 0;
                    z = false;
                    while (i20 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i20)).longValue();
                        if (arrayList10.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i20);
                            z = z;
                            if (!rgc.d((TL_account.RequirementToContact) fl6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    fl6Var3.k(longValue, requirementToContact);
                                } else {
                                    fl6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = fg7Var3.Y1(longValue);
                            if (Y1 != null) {
                                if (rgc.a(Y1, requirementToContact)) {
                                    fg7Var3.getMessagesStorage().l2(Y1, true);
                                }
                            } else {
                                vi7 messagesStorage = fg7Var3.getMessagesStorage();
                                messagesStorage.a.c(new ft6(messagesStorage, longValue, requirementToContact, (byte) 8));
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
                fl6 fl6Var4 = fg7Var4.R;
                ArrayList arrayList11 = fg7Var4.y;
                if (longSparseIntArray != null) {
                    int i21 = 0;
                    z2 = false;
                    while (i21 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i21);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) fl6Var4.f(keyAt);
                        int i22 = i3;
                        if (dialog == null) {
                            int i23 = 0;
                            while (true) {
                                if (i23 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                        fl6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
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
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) fl6Var4.f(longSparseIntArray2.keyAt(i26));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i26);
                            if (fg7Var4.n0.contains(Long.valueOf(dialog2.id))) {
                                or7 notificationCenter2 = fg7Var4.getNotificationCenter();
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
                ((fg7) obj3).getNotificationCenter().k(183, (dtb) obj2, (ctb) obj);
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
                or7 notificationCenter3 = fg7Var7.getNotificationCenter();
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
                        if (((z77) arrayList14.get(0)).F0() != null && !arrayList13.isEmpty() && ((z77) arrayList13.get(0)).F0() != null && ((z77) arrayList14.get(0)).F0().id == ((z77) arrayList13.get(0)).F0().id) {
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
                or7.f(ag7Var.a).k(247, ag7Var);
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
                    eo3 eo3Var = vi7Var.o0;
                    int i29 = ephemeralMessage.id;
                    fl6 fl6Var5 = (fl6) eo3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) fl6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        fl6Var5.k(n, sparseIntArray);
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

    public ok6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
