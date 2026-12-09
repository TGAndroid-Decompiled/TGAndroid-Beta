package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class bea implements Runnable {
    public final byte a = 3;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public bea(ki2 ki2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = ki2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = iArr;
        this.h = arrayList;
        this.e = z;
        this.n = user;
    }

    @Override
    public final void run() {
        int i;
        boolean z;
        ?? r3;
        String str;
        int i2;
        boolean z2;
        TLRPC.Message message;
        char c;
        wn6 wn6Var;
        int i3;
        final pa7 pa7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        qfa qfaVar;
        wn6 wn6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        wn6 wn6Var3;
        wn6 wn6Var4;
        SparseArray sparseArray2;
        wn6 wn6Var5;
        byte b;
        ay4[] ay4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                qfa qfaVar2 = (qfa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    wn6 wn6Var6 = new wn6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    wn6 wn6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            wn6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            wn6Var2 = wn6Var6;
                            arrayList4 = arrayList8;
                            qfaVar = qfaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            qfa qfaVar3 = qfaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.b(new fda(qfaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                wn6 wn6Var8 = wn6Var6;
                                qfaVar = qfaVar3;
                                wn6Var2 = wn6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = y64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    wn6 wn6Var9 = wn6Var6;
                                    qfaVar = qfaVar3;
                                    wn6Var2 = wn6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    wn6 wn6Var10 = wn6Var7;
                                    long S1 = xi7.S1(tL_updateNewChannelMessage);
                                    xi7 messagesController = qfaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (wn6Var10 == null) {
                                            wn6Var3 = new wn6();
                                        } else {
                                            wn6Var3 = wn6Var10;
                                        }
                                        long B0 = pa7.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) wn6Var3.f(B0);
                                        wn6Var4 = wn6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            wn6Var3.k(B0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray2.get(i10);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray2.put(i10, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            wn6Var5 = wn6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            wn6Var5 = wn6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        wn6Var4 = wn6Var6;
                                        b = 1;
                                        wn6Var5 = wn6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new gda(qfaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        qfaVar = qfaVar3;
                                        wn6Var2 = wn6Var4;
                                        Utilities.d.b(new hda(qfaVar, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        qfaVar = qfaVar3;
                                        arrayList4 = arrayList8;
                                        wn6Var2 = wn6Var4;
                                    }
                                    i9 = i11;
                                    wn6Var7 = wn6Var5;
                                } else {
                                    wn6 wn6Var11 = wn6Var6;
                                    qfaVar = qfaVar3;
                                    wn6Var2 = wn6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    wn6 wn6Var12 = wn6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        wn6Var7 = wn6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        i99 f = i99.f(qfaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = pa7.K1(((pa7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(pa7.J1(((pa7) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, K1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        wn6Var7 = wn6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        wn6Var7 = wn6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        qfaVar2 = qfaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        wn6Var6 = wn6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    wn6 wn6Var13 = wn6Var6;
                    ArrayList arrayList12 = arrayList9;
                    qfa qfaVar4 = qfaVar2;
                    wn6 wn6Var14 = wn6Var7;
                    if (!arrayList12.isEmpty()) {
                        qfaVar4.getMessagesStorage().h1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (wn6Var14 != null) {
                        qfaVar4.getMessagesStorage().c1(null, null, wn6Var14, i12);
                        dv7 notificationCenter = qfaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = wn6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i13 = 0;
                    while (i13 < arrayList6.size()) {
                        pa7 pa7Var2 = (pa7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = pa7Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final qfa qfaVar5 = qfaVar4;
                        Integer num = (Integer) wn6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            pa7.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = pa7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                pa7Var = pa7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                wn6Var = wn6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                qfaVar5.y0((pa7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                wn6Var = wn6Var13;
                                i3 = i13;
                                pa7Var = pa7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                qfaVar5.y0(pa7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = pa7Var.p1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) qfaVar5.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(qfaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    qfaVar5.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                if (num2.intValue() < message3.id) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                message3.unread = z3;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i14));
                            qfaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            dv7 notificationCenter2 = qfaVar5.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i14);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(p1);
                            Boolean valueOf7 = Boolean.valueOf(z6);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf2;
                            objArr2[1] = valueOf3;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf4;
                            objArr2[c] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            notificationCenter2.k(21, objArr2);
                            dv7 notificationCenter3 = qfaVar5.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i14);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(p1);
                            Boolean valueOf13 = Boolean.valueOf(z6);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf8;
                            objArr3[1] = valueOf9;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf10;
                            objArr3[c] = valueOf11;
                            objArr3[5] = valueOf12;
                            objArr3[6] = valueOf13;
                            notificationCenter3.k(22, objArr3);
                            final TLRPC.Message message10 = message2;
                            arrayList13 = arrayList2;
                            qfaVar5.getMessagesStorage().a.b(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.pea.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            qfaVar4 = qfaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            wn6Var13 = wn6Var;
                            arrayList7 = arrayList;
                        } else {
                            qfaVar2 = qfaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.b(new ida(qfaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    qfaVar2 = qfaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.b(new ida(qfaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    dk.c0(qfaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        pa7 pa7Var3 = (pa7) arrayList6.get(i16);
                        TLRPC.Message message11 = pa7Var3.k;
                        qfaVar2.getMessagesStorage().O0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            s5b.v(qfaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = s5b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            s5b.v(qfaVar2.currentAccount, false).e0(Arrays.asList(pa7Var3));
                            qfaVar2.getMessagesStorage().a2(pa7.B0(message11), message11);
                        }
                        qfaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        qfaVar2.c0(message11.id);
                        qfaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                qfa qfaVar6 = (qfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                pa7 pa7Var4 = (pa7) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    qfaVar6.getMessagesStorage().l1(arrayList17, false, true, false, 0, false, 0, 0L);
                    f7c f7cVar = qfaVar6.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) f7cVar.e.f(f7c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        f7cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new cda(qfaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                dk.c0(qfaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                qfaVar6.h0(message12.id, z9);
                qfaVar6.k0(pa7Var4);
                return;
            case 2:
                ((ki2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                by4 by4Var = (by4) this.b;
                xx4 xx4Var = (xx4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                xx4 xx4Var2 = (xx4) this.f;
                ay4[] ay4VarArr2 = (ay4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = by4Var.c;
                by4Var.f = false;
                if (xx4Var != null && (z10 || iArr4.length > 0)) {
                    if (xx4Var2 != null) {
                        by4Var.d = xx4Var;
                    }
                    for (int i18 = 0; i18 < ay4VarArr2.length; i18++) {
                        if (arrayList18.contains(ay4VarArr2[i18])) {
                            ay4 ay4Var = ay4VarArr2[i18];
                            Object obj = objArr4[i18];
                            ay4Var.a(xx4Var, iArr4);
                        }
                    }
                    for (ay4 ay4Var2 : (ay4[]) arrayList18.toArray(new ay4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < ay4VarArr2.length) {
                                if (ay4VarArr2[i19] != ay4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(ay4Var2)) {
                            ay4Var2.a(xx4Var, iArr4);
                        }
                    }
                }
                by4Var.e();
                return;
            case 4:
                x67 x67Var = (x67) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = x67Var.k;
                ArrayList arrayList19 = x67Var.e;
                e eVar = x67Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            xi7.s1(i20).e3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList19.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList19.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList19.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        q67 q67Var = x67Var.f;
                        x67 x67Var2 = q67Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = x67Var2.c;
                            if (i22 < arrayList5.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                    i6 = i22;
                                } else {
                                    i22++;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            q67Var.s((!q67Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                q67Var.s(1);
                            }
                        }
                        x67Var.f(x67Var.t, false, true);
                        if (z11) {
                            q31 q31Var = new q31(eVar.getParentActivity(), eVar.getResourceProvider());
                            lf0 lf0Var = q31Var.a;
                            lf0Var.setRoundRadius(bm.M(15.0f));
                            lf0Var.g(user, new zc0(0, user));
                            String k = bkc.k(user, true);
                            if (x67Var.a) {
                                a0 = kh6.a0("HasBeenAddedToChannel", null, 2131749102, k);
                            } else {
                                a0 = kh6.a0("HasBeenAddedToGroup", null, 2131749101, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new pgc(bm.o()), indexOf, k.length() + indexOf, 18);
                            q31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                e41.g(eVar, q31Var, 2750).j();
                            } else {
                                e41.f(x67Var.h, q31Var, 2750).j();
                            }
                        }
                        s6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(x67Var.t) && x67Var.l) {
                            t7 j2 = x.j(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            j2.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    dk.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                kw1 kw1Var = (kw1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new hu6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), kw1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                yy2 e = yy2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((fgc) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public bea(by4 by4Var, xx4 xx4Var, boolean z, int[] iArr, xx4 xx4Var2, ay4[] ay4VarArr, xx4 xx4Var3, Object[] objArr) {
        this.b = by4Var;
        this.c = xx4Var;
        this.e = z;
        this.d = iArr;
        this.f = xx4Var2;
        this.h = ay4VarArr;
        this.n = objArr;
    }

    public bea(x67 x67Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = x67Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public bea(qfa qfaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = qfaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public bea(qfa qfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, pa7 pa7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = qfaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = pa7Var;
        this.e = z;
        this.f = tLObject2;
    }

    public bea(fgc fgcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = fgcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public bea(File file, ArrayList arrayList, e eVar, kw1 kw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = kw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
