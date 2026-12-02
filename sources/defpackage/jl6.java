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
public final class jl6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public jl6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        d03 d03Var;
        int i;
        int i2;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        zg7 zg7Var;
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
                rl6 rl6Var = (rl6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                ol6 ol6Var = rl6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (ol6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = rl6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList2.size()) {
                                    if (arrayList2.get(i6) != null && ((d03) arrayList2.get(i6)).a.equals(upperCase)) {
                                        d03Var = (d03) arrayList2.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    d03Var = null;
                                }
                            }
                            if (d03Var != null) {
                                ol6Var.setText(d03Var.c);
                                rl6Var.F = (byte) 0;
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
                co6 co6Var = (co6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    co6 co6Var2 = co6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = co6Var2.k0;
                        if (i4 < arrayList3.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList3.get(i4)).link.equals(tL_chatInviteExported.link)) {
                                un6 l0 = co6Var2.l0();
                                arrayList3.remove(i4);
                                co6Var2.n0(l0);
                                return;
                            }
                            i4++;
                        } else {
                            return;
                        }
                    }
                } else {
                    co6Var.getClass();
                    return;
                }
            case 2:
                hw6 hw6Var = (hw6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                hw6Var.R.put(str2, tL_messages_stickerSet);
                hw6Var.S.k(tL_messages_stickerSet.set.id, str2);
                hw6Var.getNotificationCenter().k(62, str2);
                return;
            case 3:
                ((hw6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 4:
                hw6 hw6Var2 = (hw6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                fu6 fu6Var = (fu6) obj;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    t87 t87Var = (t87) arrayList4.get(i7);
                    TLRPC.TL_message e0 = hw6Var2.getMessagesStorage().e0(t87Var.e1(), t87.B0(t87Var.k));
                    TLRPC.Message message = t87Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    t87Var.g6(false);
                }
                fu6Var.run();
                return;
            case 5:
                hw6 hw6Var3 = (hw6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                oj7 oj7Var = (oj7) obj;
                HashMap hashMap2 = hw6Var3.A1;
                am6 am6Var = hw6Var3.B1;
                am6 am6Var2 = hw6Var3.z1;
                if (arrayList5 != null) {
                    for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                        int intValue = ((Integer) arrayList5.get(i8)).intValue();
                        long j = intValue;
                        oj7 oj7Var2 = (oj7) am6Var.f(j);
                        if (oj7Var2 != null) {
                            hashMap2.remove(oj7Var2);
                            ArrayList arrayList6 = (ArrayList) am6Var2.f(oj7Var2.a);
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
                                    am6Var2.l(oj7Var2.a);
                                }
                            }
                            am6Var.l(j);
                            hw6Var3.getNotificationCenter().k(70, null, oj7Var2);
                        }
                    }
                    return;
                } else if (oj7Var != null) {
                    hashMap2.remove(oj7Var);
                    am6Var2.l(oj7Var.a);
                    hw6Var3.getNotificationCenter().k(70, null, oj7Var);
                    return;
                } else {
                    return;
                }
            case 6:
                hw6 hw6Var4 = (hw6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z5 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    hs9 hs9Var = hw6Var4.A0;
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
                int i10 = 3;
                hw6 hw6Var5 = (hw6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = hw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = hw6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        hw6Var5.getMessagesStorage().b.beginTransaction();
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
                        hw6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = hw6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    ol.d3(new xt6(hw6Var5, str3, (byte) 4));
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 8:
                s37 s37Var = (s37) obj;
                dc3 dc3Var = ((xx6) obj3).c;
                te9 f = ((gs5) obj2).f();
                qp qpVar = dc3Var.d;
                t84 t84Var = dc3Var.h;
                t84Var.getClass();
                qpVar.b = js5.q(f);
                if (!f.isEmpty()) {
                    qpVar.e = (s37) f.get(0);
                    s37Var.getClass();
                    qpVar.f = s37Var;
                }
                if (((s37) qpVar.d) == null) {
                    qpVar.d = qp.e(t84Var, (js5) qpVar.b, (s37) qpVar.e, (uxb) qpVar.a);
                }
                qpVar.s(t84Var.y0());
                return;
            case 9:
                v17 v17Var = (v17) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                is6 is6Var = v17Var.u;
                if (is6Var != null) {
                    v17Var.t.p0(is6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    v17Var.h.n0();
                    v17Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 10:
                s17 s17Var = (s17) obj3;
                u07 u07Var = (u07) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                v17 v17Var2 = s17Var.b;
                if (v17Var2.h(u07Var)) {
                    v17Var2.a(keyEvent, false, false);
                } else {
                    n27 n27Var = v17Var2.h;
                    o27 o27Var = u07Var.a;
                    o27Var.getClass();
                    n27Var.getClass();
                    n27Var.g0(1, new z17(n27Var, (byte) 9), o27Var, true);
                }
                s17Var.a = null;
                return;
            case 11:
                v17 v17Var3 = (v17) obj3;
                v07 v07Var = (v07) obj;
                if (!v17Var3.i()) {
                    v17Var3.t();
                    k0f.b(v17Var3.t, v07Var);
                    return;
                }
                return;
            case 12:
                Pair pair = (Pair) obj2;
                ((c47) obj3).b.i.N(((Integer) pair.first).intValue(), (s37) pair.second, (gl2) obj);
                return;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((c47) obj3).b.i.h(((Integer) pair2.first).intValue(), (s37) pair2.second, (Exception) obj);
                return;
            case 14:
                p57 p57Var = (p57) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                p57Var.F0 = 0;
                if (str4.equals(p57Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = p57Var.B0;
                    if (arrayList7 != null) {
                        i = arrayList7.size();
                    } else {
                        i = 0;
                    }
                    p57Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = p57Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    if (!p57Var.p0 && (arrayList = p57Var.B0) != null && !arrayList.isEmpty()) {
                        p57Var.H();
                        u57 u57Var = p57Var.W;
                        if (p57Var.K() > 0) {
                            z4 = true;
                        }
                        u57Var.a(z4);
                        p57Var.p0 = true;
                    }
                    if (i != i2) {
                        p57Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                p57 p57Var2 = (p57) obj3;
                p57Var2.q0 = null;
                p57Var2.W((am6) obj, (ArrayList) obj2, true);
                return;
            case 16:
                x97 x97Var = (x97) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                stb stbVar = x97Var.c;
                TextView textView = x97Var.f;
                TextView textView2 = x97Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(pf6.M0(2131746907, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        x97Var.F = true;
                        textView2.setText(pf6.M0(2131746911, null));
                        textView.setText(pf6.M0(2131746909, null));
                    } else {
                        textView2.setText(pf6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new b41(m21.a(x97Var.getContext()), stbVar).g0(tL_error, false);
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
                            str = pf6.a0(null, null, 2131746908, pf6.D0().o0().format(new Date(j2)));
                        } else if (i16 + 1 == i14 && i15 == i17) {
                            str = pf6.a0(null, null, 2131746906, pf6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = pf6.a0(null, null, 2131746910, pf6.D0().p0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2)));
                        } else {
                            str = pf6.a0(null, null, 2131746910, pf6.D0().B0().format(new Date(j2)), pf6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        ve4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = x97Var.d.animate().alpha(1.0f);
                j63 j63Var = j63.h;
                op8.t(alpha, j63Var, 320L);
                x97Var.h.animate().alpha(0.0f).setInterpolator(j63Var).setDuration(320L).start();
                if (x97Var.F) {
                    int i18 = xtb.i6;
                    eg0 Y = xtb.Y(xtb.v0(i18, stbVar), 6, 0);
                    rub M = vub.M(i18);
                    x97Var.setBackground(Y);
                    vub.j(x97Var, Y, null, M, stbVar);
                    x97Var.setOnClickListener(new ne5(x97Var, (byte) 27));
                    return;
                }
                x97Var.setBackground(null);
                x97Var.setOnClickListener(null);
                return;
            case 17:
                zg7 zg7Var2 = (zg7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i19 = (int) jArr[1];
                zg7Var2.getSendMessagesHelper().c0(i19);
                zg7Var2.getSendMessagesHelper().h0(i19, false);
                es7 notificationCenter = zg7Var2.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i19);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                zg7Var2.getNotificationCenter().k(22, Integer.valueOf(i19), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 18:
                zg7 zg7Var3 = (zg7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                am6 am6Var3 = zg7Var3.T4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i20 = 0;
                    z = false;
                    while (i20 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i20)).longValue();
                        if (arrayList10.get(i20) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i20);
                            z = z;
                            if (!mhc.d((TL_account.RequirementToContact) am6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    am6Var3.k(longValue, requirementToContact);
                                } else {
                                    am6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = zg7Var3.Y1(longValue);
                            if (Y1 != null) {
                                if (mhc.a(Y1, requirementToContact)) {
                                    zg7Var3.getMessagesStorage().l2(Y1, true);
                                }
                            } else {
                                pj7 messagesStorage = zg7Var3.getMessagesStorage();
                                messagesStorage.a.c(new zt6(messagesStorage, longValue, requirementToContact, (byte) 8));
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
                    zg7Var3.getNotificationCenter().k(206, new Object[0]);
                    return;
                }
                return;
            case 19:
                pd[] pdVarArr = (pd[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                pd pdVar = pdVarArr[0];
                if (pdVar != null) {
                    pdVar.setOnCancelListener(new bp1(zArr, (byte) 4));
                    eVar.showDialog(pdVarArr[0]);
                    return;
                }
                return;
            case 20:
                zg7 zg7Var4 = (zg7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                am6 am6Var4 = zg7Var4.R;
                ArrayList arrayList11 = zg7Var4.y;
                if (longSparseIntArray != null) {
                    int i21 = 0;
                    z2 = false;
                    while (i21 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i21);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) am6Var4.f(keyAt);
                        int i22 = i3;
                        if (dialog == null) {
                            int i23 = 0;
                            while (true) {
                                if (i23 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                        am6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i23);
                                    } else {
                                        i23++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z6 = d21.a;
                            zg7Var4.b0.put(keyAt, longSparseIntArray.valueAt(i21));
                        } else {
                            int i24 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i21);
                            dialog.unread_count = valueAt;
                            boolean z7 = d21.a;
                            if (i24 != 0) {
                                if (valueAt == 0) {
                                    zg7Var = zg7Var4;
                                    zg7Var.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = zg7Var.l0();
                                    }
                                    zg7Var4 = zg7Var;
                                }
                            } else {
                                zg7Var = zg7Var4;
                                if (!dialog.unread_mark && valueAt != 0) {
                                    zg7Var.p2(keyAt, 0L, null);
                                    zg7Var4 = zg7Var;
                                    if (!z2) {
                                        z2 = zg7Var4.l0();
                                    }
                                }
                                zg7Var4 = zg7Var;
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
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) am6Var4.f(longSparseIntArray2.keyAt(i26));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i26);
                            if (zg7Var4.n0.contains(Long.valueOf(dialog2.id))) {
                                es7 notificationCenter2 = zg7Var4.getNotificationCenter();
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
                                    fg7[] fg7VarArr = zg7Var4.N;
                                    if (i27 < fg7VarArr.length) {
                                        fg7 fg7Var = fg7VarArr[i27];
                                        if (fg7Var != null && (fg7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i27++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = zg7Var4.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    zg7Var4.g5(null);
                    zg7Var4.getNotificationCenter().k(3, new Object[0]);
                }
                zg7Var4.getNotificationCenter().k(i25, 256);
                if (longSparseIntArray != null) {
                    zg7Var4.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 21:
                ((zg7) obj3).getNotificationCenter().k(183, (wtb) obj2, (vtb) obj);
                return;
            case 22:
                ((zg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (ce7) obj);
                return;
            case 23:
                ((zg7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (oj3) obj);
                return;
            case 24:
                zg7 zg7Var5 = (zg7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                zg7Var5.i4(updates.users, false);
                zg7Var5.b4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 25:
                zg7 zg7Var6 = (zg7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    ol.d3(new nb7(zg7Var6, arrayList12, (byte) 6));
                }
                zg7Var6.getMessagesStorage().k1(updates_channeldifference.new_messages, true, false, false, zg7Var6.getDownloadController().l(), false, 0, 0L);
                return;
            case 26:
                ((zg7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            case 27:
                zg7 zg7Var7 = (zg7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                zg7Var7.getMessagesStorage().P1(chatFull, false);
                es7 notificationCenter3 = zg7Var7.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(31, chatFull, 0, bool2, bool2);
                return;
            case 28:
                ug7 ug7Var = (ug7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = ug7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (ug7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((t87) arrayList14.get(0)).F0() != null && !arrayList13.isEmpty() && ((t87) arrayList13.get(0)).F0() != null && ((t87) arrayList14.get(0)).F0().id == ((t87) arrayList13.get(0)).F0().id) {
                            arrayList13.remove(0);
                        } else {
                            arrayList14.clear();
                        }
                    }
                    ug7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    if (arrayList14.size() >= ug7Var.d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    ug7Var.e = z3;
                }
                ug7Var.f = false;
                es7.f(ug7Var.a).k(247, ug7Var);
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
                    long n = uh3.n(ephemeralMessage.peer_id);
                    long n2 = uh3.n(ephemeralMessage.from_id);
                    int i28 = ephemeralMessage.anchor_msg_id;
                    zo3 zo3Var = pj7Var.o0;
                    int i29 = ephemeralMessage.id;
                    am6 am6Var5 = (am6) zo3Var.b;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) am6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        am6Var5.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i28, i29);
                    TLRPC.Message c0 = pj7Var.c0(n, i28);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                pj7Var.h1(arrayList15, true);
                pb7Var.run();
                return;
        }
    }

    public jl6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
