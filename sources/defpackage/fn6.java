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
public final class fn6 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fn6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        n03 n03Var;
        int i;
        int i2;
        ArrayList arrayList;
        String str;
        boolean z;
        boolean z2;
        xi7 xi7Var;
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
                mn6 mn6Var = (mn6) obj3;
                TLObject tLObject = (TLObject) obj2;
                HashMap hashMap = (HashMap) obj;
                kn6 kn6Var = mn6Var.a;
                if (tLObject != null) {
                    TLRPC.TL_nearestDc tL_nearestDc = (TLRPC.TL_nearestDc) tLObject;
                    if (kn6Var.length() == 0) {
                        String upperCase = tL_nearestDc.country.toUpperCase();
                        ArrayList arrayList2 = mn6Var.H;
                        if (((String) hashMap.get(upperCase)) != null && arrayList2 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < arrayList2.size()) {
                                    if (arrayList2.get(i6) != null && ((n03) arrayList2.get(i6)).a.equals(upperCase)) {
                                        n03Var = (n03) arrayList2.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    n03Var = null;
                                }
                            }
                            if (n03Var != null) {
                                kn6Var.setText(n03Var.c);
                                mn6Var.F = (byte) 0;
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
                aq6 aq6Var = (aq6) obj3;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) obj;
                if (((TLRPC.TL_error) obj2) == null) {
                    aq6 aq6Var2 = aq6Var.t0.a;
                    while (true) {
                        ArrayList arrayList3 = aq6Var2.k0;
                        if (i4 < arrayList3.size()) {
                            if (((TLRPC.TL_chatInviteExported) arrayList3.get(i4)).link.equals(tL_chatInviteExported.link)) {
                                sp6 l0 = aq6Var2.l0();
                                arrayList3.remove(i4);
                                aq6Var2.n0(l0);
                                return;
                            }
                            i4++;
                        } else {
                            return;
                        }
                    }
                } else {
                    aq6Var.getClass();
                    return;
                }
            case 2:
                dy6 dy6Var = (dy6) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                dy6Var.R.put(str2, tL_messages_stickerSet);
                dy6Var.S.k(tL_messages_stickerSet.set.id, str2);
                dy6Var.getNotificationCenter().k(64, str2);
                return;
            case 3:
                ((dy6) obj3).r2((TLRPC.Message) obj2, (String) obj);
                return;
            case 4:
                dy6 dy6Var2 = (dy6) obj3;
                ArrayList arrayList4 = (ArrayList) obj2;
                bw6 bw6Var = (bw6) obj;
                for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                    pa7 pa7Var = (pa7) arrayList4.get(i7);
                    TLRPC.TL_message e0 = dy6Var2.getMessagesStorage().e0(pa7Var.f1(), pa7.B0(pa7Var.k));
                    TLRPC.Message message = pa7Var.k;
                    message.translatedToLanguage = e0.translatedToLanguage;
                    message.translatedText = e0.translatedText;
                    pa7Var.h6(false);
                }
                bw6Var.run();
                return;
            case 5:
                dy6 dy6Var3 = (dy6) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                ll7 ll7Var = (ll7) obj;
                HashMap hashMap2 = dy6Var3.A1;
                wn6 wn6Var = dy6Var3.B1;
                wn6 wn6Var2 = dy6Var3.z1;
                if (arrayList5 != null) {
                    for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                        int intValue = ((Integer) arrayList5.get(i8)).intValue();
                        long j = intValue;
                        ll7 ll7Var2 = (ll7) wn6Var.f(j);
                        if (ll7Var2 != null) {
                            hashMap2.remove(ll7Var2);
                            ArrayList arrayList6 = (ArrayList) wn6Var2.f(ll7Var2.a);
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
                                    wn6Var2.l(ll7Var2.a);
                                }
                            }
                            wn6Var.l(j);
                            dy6Var3.getNotificationCenter().k(72, null, ll7Var2);
                        }
                    }
                    return;
                } else if (ll7Var != null) {
                    hashMap2.remove(ll7Var);
                    wn6Var2.l(ll7Var.a);
                    dy6Var3.getNotificationCenter().k(72, null, ll7Var);
                    return;
                } else {
                    return;
                }
            case 6:
                dy6 dy6Var4 = (dy6) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                if (tLObject2 != null) {
                    boolean z5 = tLObject2 instanceof TL_account.TL_savedRingtoneConverted;
                    tu9 tu9Var = dy6Var4.A0;
                    if (z5) {
                        tu9Var.a(((TL_account.TL_savedRingtoneConverted) tLObject2).document);
                        return;
                    } else {
                        tu9Var.a(document);
                        return;
                    }
                }
                return;
            case 7:
                int i10 = 3;
                dy6 dy6Var5 = (dy6) obj3;
                TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) obj2;
                String str3 = (String) obj;
                try {
                    if (!tL_emojiKeywordsDifference.keywords.isEmpty()) {
                        SQLitePreparedStatement executeFast = dy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_v2 VALUES(?, ?, ?)");
                        SQLitePreparedStatement executeFast2 = dy6Var5.getMessagesStorage().b.executeFast("DELETE FROM emoji_keywords_v2 WHERE lang = ? AND keyword = ? AND emoji = ?");
                        dy6Var5.getMessagesStorage().b.beginTransaction();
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
                        dy6Var5.getMessagesStorage().b.commitTransaction();
                        executeFast.dispose();
                        executeFast2.dispose();
                    }
                    SQLitePreparedStatement executeFast3 = dy6Var5.getMessagesStorage().b.executeFast("REPLACE INTO emoji_keywords_info_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.bindString(1, str3);
                    executeFast3.bindString(2, tL_emojiKeywordsDifference.lang_code);
                    executeFast3.bindInteger(3, tL_emojiKeywordsDifference.version);
                    executeFast3.bindLong(4, System.currentTimeMillis());
                    executeFast3.step();
                    executeFast3.dispose();
                    bm.f3(new tv6(dy6Var5, str3, (byte) 4));
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 8:
                n57 n57Var = (n57) obj;
                nc3 nc3Var = ((tz6) obj3).c;
                mh9 f = ((zt5) obj2).f();
                dq dqVar = nc3Var.d;
                b94 b94Var = nc3Var.h;
                b94Var.getClass();
                dqVar.b = cu5.q(f);
                if (!f.isEmpty()) {
                    dqVar.e = (n57) f.get(0);
                    n57Var.getClass();
                    dqVar.f = n57Var;
                }
                if (((n57) dqVar.d) == null) {
                    dqVar.d = dq.e(b94Var, (cu5) dqVar.b, (n57) dqVar.e, (l0c) dqVar.a);
                }
                dqVar.s(b94Var.y0());
                return;
            case 9:
                q37 q37Var = (q37) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                eu6 eu6Var = q37Var.u;
                if (eu6Var != null) {
                    q37Var.t.p0(eu6Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    q37Var.h.n0();
                    q37Var.g.T();
                }
                countDownLatch.countDown();
                return;
            case 10:
                n37 n37Var = (n37) obj3;
                p27 p27Var = (p27) obj2;
                KeyEvent keyEvent = (KeyEvent) obj;
                q37 q37Var2 = n37Var.b;
                if (q37Var2.h(p27Var)) {
                    q37Var2.a(keyEvent, false, false);
                } else {
                    i47 i47Var = q37Var2.h;
                    j47 j47Var = p27Var.a;
                    j47Var.getClass();
                    i47Var.getClass();
                    i47Var.g0(1, new u37(i47Var, (byte) 9), j47Var, true);
                }
                n37Var.a = null;
                return;
            case 11:
                q37 q37Var3 = (q37) obj3;
                q27 q27Var = (q27) obj;
                if (!q37Var3.i()) {
                    q37Var3.t();
                    z2f.b(q37Var3.t, q27Var);
                    return;
                }
                return;
            case 12:
                Pair pair = (Pair) obj2;
                ((x57) obj3).b.i.N(((Integer) pair.first).intValue(), (n57) pair.second, (pl2) obj);
                return;
            case 13:
                Pair pair2 = (Pair) obj2;
                ((x57) obj3).b.i.a(((Integer) pair2.first).intValue(), (n57) pair2.second, (Exception) obj);
                return;
            case 14:
                k77 k77Var = (k77) obj3;
                String str4 = (String) obj;
                TLObject tLObject3 = (TLObject) obj2;
                k77Var.F0 = 0;
                if (str4.equals(k77Var.E0) && (tLObject3 instanceof TLRPC.TL_messages_stickers)) {
                    TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject3;
                    ArrayList arrayList7 = k77Var.B0;
                    if (arrayList7 != null) {
                        i = arrayList7.size();
                    } else {
                        i = 0;
                    }
                    k77Var.F("sticker_search_".concat(str4), tL_messages_stickers.stickers);
                    ArrayList arrayList8 = k77Var.B0;
                    if (arrayList8 != null) {
                        i2 = arrayList8.size();
                    } else {
                        i2 = 0;
                    }
                    if (!k77Var.p0 && (arrayList = k77Var.B0) != null && !arrayList.isEmpty()) {
                        k77Var.H();
                        p77 p77Var = k77Var.W;
                        if (k77Var.K() > 0) {
                            z4 = true;
                        }
                        p77Var.a(z4);
                        k77Var.p0 = true;
                    }
                    if (i != i2) {
                        k77Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 15:
                k77 k77Var2 = (k77) obj3;
                k77Var2.q0 = null;
                k77Var2.W((wn6) obj, (ArrayList) obj2, true);
                return;
            case 16:
                tb7 tb7Var = (tb7) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                TLObject tLObject4 = (TLObject) obj2;
                iwb iwbVar = tb7Var.c;
                TextView textView = tb7Var.f;
                TextView textView2 = tb7Var.e;
                if (tL_error != null) {
                    if ("USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        textView2.setText(kh6.M0(2131746859, null));
                        textView.setVisibility(8);
                    } else if ("YOUR_PRIVACY_RESTRICTED".equals(tL_error.text)) {
                        tb7Var.F = true;
                        textView2.setText(kh6.M0(2131746863, null));
                        textView.setText(kh6.M0(2131746861, null));
                    } else {
                        textView2.setText(kh6.N0("UnknownError"));
                        textView.setVisibility(8);
                        new m41(x21.a(tb7Var.getContext()), iwbVar).g0(tL_error, false);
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
                            str = kh6.a0(null, null, 2131746860, kh6.D0().o0().format(new Date(j2)));
                        } else if (i16 + 1 == i14 && i15 == i17) {
                            str = kh6.a0(null, null, 2131746858, kh6.D0().o0().format(new Date(j2)));
                        } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                            str = kh6.a0(null, null, 2131746862, kh6.D0().p0().format(new Date(j2)), kh6.D0().o0().format(new Date(j2)));
                        } else {
                            str = kh6.a0(null, null, 2131746862, kh6.D0().B0().format(new Date(j2)), kh6.D0().o0().format(new Date(j2)));
                        }
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        str = "LOC_ERR";
                    }
                    textView2.setText(str);
                    textView.setVisibility(8);
                }
                ViewPropertyAnimator alpha = tb7Var.d.animate().alpha(1.0f);
                t63 t63Var = t63.h;
                js8.t(alpha, t63Var, 320L);
                tb7Var.h.animate().alpha(0.0f).setInterpolator(t63Var).setDuration(320L).start();
                if (tb7Var.F) {
                    int i18 = nwb.i6;
                    pg0 Y = nwb.Y(nwb.w0(i18, iwbVar), 6, 0);
                    hxb M = lxb.M(i18);
                    tb7Var.setBackground(Y);
                    lxb.j(tb7Var, Y, null, M, iwbVar);
                    tb7Var.setOnClickListener(new tf5(tb7Var, (byte) 29));
                    return;
                }
                tb7Var.setBackground(null);
                tb7Var.setOnClickListener(null);
                return;
            case 17:
                xi7 xi7Var2 = (xi7) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                ArrayList arrayList9 = (ArrayList) obj;
                wn6 wn6Var3 = xi7Var2.X4;
                if (tLObject5 instanceof Vector) {
                    ArrayList<T> arrayList10 = ((Vector) tLObject5).objects;
                    int i19 = 0;
                    z = false;
                    while (i19 < Math.min(arrayList9.size(), arrayList10.size())) {
                        long longValue = ((Long) arrayList9.get(i19)).longValue();
                        if (arrayList10.get(i19) instanceof TL_account.RequirementToContact) {
                            TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) arrayList10.get(i19);
                            z = z;
                            if (!bkc.d((TL_account.RequirementToContact) wn6Var3.f(longValue), requirementToContact)) {
                                if (requirementToContact != null && !(requirementToContact instanceof TL_account.requirementToContactEmpty)) {
                                    wn6Var3.k(longValue, requirementToContact);
                                } else {
                                    wn6Var3.l(longValue);
                                }
                                z = true;
                            }
                            TLRPC.UserFull Y1 = xi7Var2.Y1(longValue);
                            if (Y1 != null) {
                                if (bkc.a(Y1, requirementToContact)) {
                                    xi7Var2.getMessagesStorage().m2(Y1, true);
                                }
                            } else {
                                ml7 messagesStorage = xi7Var2.getMessagesStorage();
                                messagesStorage.a.b(new vv6(messagesStorage, longValue, requirementToContact, (byte) 8));
                            }
                            z = true;
                        }
                        i19++;
                        z = z;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    xi7Var2.getNotificationCenter().k(208, new Object[0]);
                    return;
                }
                return;
            case 18:
                xi7 xi7Var3 = (xi7) obj3;
                long[] jArr = (long[]) obj2;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                int i20 = (int) jArr[1];
                xi7Var3.getSendMessagesHelper().c0(i20);
                xi7Var3.getSendMessagesHelper().h0(i20, false);
                dv7 notificationCenter = xi7Var3.getNotificationCenter();
                Integer valueOf = Integer.valueOf(i20);
                Integer valueOf2 = Integer.valueOf(tL_updateMessageID.id);
                Long valueOf3 = Long.valueOf(jArr[0]);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, null, valueOf3, 0L, -1, bool);
                xi7Var3.getNotificationCenter().k(22, Integer.valueOf(i20), Integer.valueOf(tL_updateMessageID.id), null, Long.valueOf(jArr[0]), 0L, -1, bool);
                return;
            case 19:
                ((xi7) obj3).getNotificationCenter().k(185, (mwb) obj2, (lwb) obj);
                return;
            case 20:
                de[] deVarArr = (de[]) obj3;
                boolean[] zArr = (boolean[]) obj2;
                e eVar = (e) obj;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new mp1(zArr, (byte) 4));
                    eVar.showDialog(deVarArr[0]);
                    return;
                }
                return;
            case 21:
                xi7 xi7Var4 = (xi7) obj3;
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj2;
                LongSparseIntArray longSparseIntArray2 = (LongSparseIntArray) obj;
                wn6 wn6Var4 = xi7Var4.T;
                ArrayList arrayList11 = xi7Var4.y;
                if (longSparseIntArray != null) {
                    int i21 = 0;
                    z2 = false;
                    while (i21 < longSparseIntArray.size()) {
                        long keyAt = longSparseIntArray.keyAt(i21);
                        TLRPC.Dialog dialog = (TLRPC.Dialog) wn6Var4.f(keyAt);
                        int i22 = i3;
                        if (dialog == null) {
                            int i23 = 0;
                            while (true) {
                                if (i23 < arrayList11.size()) {
                                    if (((TLRPC.Dialog) arrayList11.get(i23)).id == keyAt) {
                                        wn6Var4.k(keyAt, (TLRPC.Dialog) arrayList11.get(i23));
                                        dialog = (TLRPC.Dialog) arrayList11.get(i23);
                                    } else {
                                        i23++;
                                    }
                                }
                            }
                        }
                        if (dialog == null) {
                            boolean z6 = o21.a;
                            xi7Var4.d0.put(keyAt, longSparseIntArray.valueAt(i21));
                        } else {
                            int i24 = dialog.unread_count;
                            int valueAt = longSparseIntArray.valueAt(i21);
                            dialog.unread_count = valueAt;
                            boolean z7 = o21.a;
                            if (i24 != 0) {
                                if (valueAt == 0) {
                                    xi7Var = xi7Var4;
                                    xi7Var.p2(keyAt, 0L, null);
                                    if (!z2) {
                                        z2 = xi7Var.l0();
                                    }
                                    xi7Var4 = xi7Var;
                                }
                            } else {
                                xi7Var = xi7Var4;
                                if (!dialog.unread_mark && valueAt != 0) {
                                    xi7Var.p2(keyAt, 0L, null);
                                    xi7Var4 = xi7Var;
                                    if (!z2) {
                                        z2 = xi7Var4.l0();
                                    }
                                }
                                xi7Var4 = xi7Var;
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
                        TLRPC.Dialog dialog2 = (TLRPC.Dialog) wn6Var4.f(longSparseIntArray2.keyAt(i26));
                        if (dialog2 != null) {
                            dialog2.unread_mentions_count = longSparseIntArray2.valueAt(i26);
                            if (xi7Var4.p0.contains(Long.valueOf(dialog2.id))) {
                                dv7 notificationCenter2 = xi7Var4.getNotificationCenter();
                                Long valueOf4 = Long.valueOf(dialog2.id);
                                Integer valueOf5 = Integer.valueOf(dialog2.unread_mentions_count);
                                Object[] objArr = new Object[3];
                                objArr[0] = valueOf4;
                                objArr[1] = 0L;
                                objArr[i25] = valueOf5;
                                notificationCenter2.k(96, objArr);
                            }
                            if (!z2) {
                                int i27 = 0;
                                while (true) {
                                    di7[] di7VarArr = xi7Var4.N;
                                    if (i27 < di7VarArr.length) {
                                        di7 di7Var = di7VarArr[i27];
                                        if (di7Var != null && (di7Var.g & 32) != 0) {
                                            z2 = true;
                                        } else {
                                            i27++;
                                        }
                                    }
                                }
                                if (!z2) {
                                    z2 = xi7Var4.l0();
                                }
                            }
                        }
                    }
                }
                if (z2) {
                    xi7Var4.i5(null);
                    xi7Var4.getNotificationCenter().k(3, new Object[0]);
                }
                xi7Var4.getNotificationCenter().k(i25, 256);
                if (longSparseIntArray != null) {
                    xi7Var4.getNotificationsController().J(longSparseIntArray);
                    return;
                }
                return;
            case 22:
                ((xi7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_channels_editAdmin) obj2, (ag7) obj);
                return;
            case 23:
                ((xi7) obj3).getConnectionsManager().sendRequest((TLRPC.TL_messages_editChatAdmin) obj2, (yj3) obj);
                return;
            case 24:
                xi7 xi7Var5 = (xi7) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj2;
                xi7Var5.k4(updates.users, false);
                xi7Var5.d4(updates.chats, false);
                ((Runnable) obj).run();
                return;
            case 25:
                xi7 xi7Var6 = (xi7) obj3;
                ArrayList arrayList12 = (ArrayList) obj2;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj;
                if (!arrayList12.isEmpty()) {
                    bm.f3(new ld7(xi7Var6, arrayList12, (byte) 6));
                }
                xi7Var6.getMessagesStorage().l1(updates_channeldifference.new_messages, true, false, false, xi7Var6.getDownloadController().l(), false, 0, 0L);
                return;
            case 26:
                ((xi7) obj3).getNotificationsController().K((ArrayList) obj2, !(((TLRPC.updates_Difference) obj) instanceof TLRPC.TL_updates_differenceSlice), false, null);
                return;
            case 27:
                xi7 xi7Var7 = (xi7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                chatFull.about = (String) obj;
                xi7Var7.getMessagesStorage().Q1(chatFull, false);
                dv7 notificationCenter3 = xi7Var7.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter3.k(33, chatFull, 0, bool2, bool2);
                return;
            case 28:
                si7 si7Var = (si7) obj3;
                TLObject tLObject6 = (TLObject) obj2;
                ArrayList arrayList13 = (ArrayList) obj;
                ArrayList arrayList14 = si7Var.c;
                if (tLObject6 instanceof TLRPC.TL_savedMusic) {
                    TLRPC.TL_savedMusic tL_savedMusic = (TLRPC.TL_savedMusic) tLObject6;
                    if (si7Var.d <= 0 && arrayList14.size() == 1) {
                        if (((pa7) arrayList14.get(0)).F0() != null && !arrayList13.isEmpty() && ((pa7) arrayList13.get(0)).F0() != null && ((pa7) arrayList14.get(0)).F0().id == ((pa7) arrayList13.get(0)).F0().id) {
                            arrayList13.remove(0);
                        } else {
                            arrayList14.clear();
                        }
                    }
                    si7Var.d = tL_savedMusic.count;
                    arrayList14.addAll(arrayList13);
                    if (arrayList14.size() >= si7Var.d) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    si7Var.e = z3;
                }
                si7Var.f = false;
                dv7.f(si7Var.a).k(249, si7Var);
                return;
            default:
                ml7 ml7Var = (ml7) obj3;
                ArrayList arrayList15 = (ArrayList) obj2;
                nd7 nd7Var = (nd7) obj;
                ml7Var.getClass();
                int size4 = arrayList15.size();
                while (i5 < size4) {
                    Object obj4 = arrayList15.get(i5);
                    i5++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj4;
                    long n = gi3.n(ephemeralMessage.peer_id);
                    long n2 = gi3.n(ephemeralMessage.from_id);
                    int i28 = ephemeralMessage.anchor_msg_id;
                    oo6 oo6Var = ml7Var.o0;
                    int i29 = ephemeralMessage.id;
                    wn6 wn6Var5 = (wn6) oo6Var.a;
                    SparseIntArray sparseIntArray2 = (SparseIntArray) wn6Var5.f(n);
                    if (sparseIntArray2 == null) {
                        sparseIntArray = new SparseIntArray();
                        wn6Var5.k(n, sparseIntArray);
                    } else {
                        sparseIntArray = sparseIntArray2;
                    }
                    sparseIntArray.put(i28, i29);
                    TLRPC.Message c0 = ml7Var.c0(n, i28);
                    if (c0 != null) {
                        ephemeralMessage.peer_id = c0.peer_id;
                        ephemeralMessage.from_id = c0.from_id;
                        ephemeralMessage.out = c0.out;
                        if (n2 > 0) {
                            ephemeralMessage.via_bot_id = n2;
                        }
                    }
                }
                ml7Var.i1(arrayList15, true);
                nd7Var.run();
                return;
        }
    }

    public fn6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
