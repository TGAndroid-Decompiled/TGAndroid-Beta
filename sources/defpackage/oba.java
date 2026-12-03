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
public final class oba implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public oba(ci2 ci2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = ci2Var;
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
        bm6 bm6Var;
        int i3;
        final u87 u87Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        dda ddaVar;
        bm6 bm6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        bm6 bm6Var3;
        bm6 bm6Var4;
        SparseArray sparseArray2;
        bm6 bm6Var5;
        byte b;
        ix4[] ix4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                dda ddaVar2 = (dda) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    bm6 bm6Var6 = new bm6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    bm6 bm6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            bm6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            bm6Var2 = bm6Var6;
                            arrayList4 = arrayList8;
                            ddaVar = ddaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            dda ddaVar3 = ddaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.b(new saa(ddaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                bm6 bm6Var8 = bm6Var6;
                                ddaVar = ddaVar3;
                                bm6Var2 = bm6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = r64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    bm6 bm6Var9 = bm6Var6;
                                    ddaVar = ddaVar3;
                                    bm6Var2 = bm6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    bm6 bm6Var10 = bm6Var7;
                                    long S1 = ah7.S1(tL_updateNewChannelMessage);
                                    ah7 messagesController = ddaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (bm6Var10 == null) {
                                            bm6Var3 = new bm6();
                                        } else {
                                            bm6Var3 = bm6Var10;
                                        }
                                        long B0 = u87.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) bm6Var3.f(B0);
                                        bm6Var4 = bm6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            bm6Var3.k(B0, sparseArray2);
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
                                            bm6Var5 = bm6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            bm6Var5 = bm6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        bm6Var4 = bm6Var6;
                                        b = 1;
                                        bm6Var5 = bm6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new taa(ddaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ddaVar = ddaVar3;
                                        bm6Var2 = bm6Var4;
                                        Utilities.d.b(new uaa(ddaVar, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ddaVar = ddaVar3;
                                        arrayList4 = arrayList8;
                                        bm6Var2 = bm6Var4;
                                    }
                                    i9 = i11;
                                    bm6Var7 = bm6Var5;
                                } else {
                                    bm6 bm6Var11 = bm6Var6;
                                    ddaVar = ddaVar3;
                                    bm6Var2 = bm6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    bm6 bm6Var12 = bm6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        bm6Var7 = bm6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        l69 f = l69.f(ddaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = u87.K1(((u87) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(u87.J1(((u87) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, K1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        bm6Var7 = bm6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        bm6Var7 = bm6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        ddaVar2 = ddaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        bm6Var6 = bm6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    bm6 bm6Var13 = bm6Var6;
                    ArrayList arrayList12 = arrayList9;
                    dda ddaVar4 = ddaVar2;
                    bm6 bm6Var14 = bm6Var7;
                    if (!arrayList12.isEmpty()) {
                        ddaVar4.getMessagesStorage().h1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (bm6Var14 != null) {
                        ddaVar4.getMessagesStorage().c1(null, null, bm6Var14, i12);
                        es7 notificationCenter = ddaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = bm6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(78, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i13 = 0;
                    while (i13 < arrayList6.size()) {
                        u87 u87Var2 = (u87) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = u87Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final dda ddaVar5 = ddaVar4;
                        Integer num = (Integer) bm6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            u87.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = u87Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                u87Var = u87Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                bm6Var = bm6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ddaVar5.y0((u87) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                bm6Var = bm6Var13;
                                i3 = i13;
                                u87Var = u87Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ddaVar5.y0(u87Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = u87Var.p1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) ddaVar5.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ddaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ddaVar5.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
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
                            ddaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            es7 notificationCenter2 = ddaVar5.getNotificationCenter();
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
                            es7 notificationCenter3 = ddaVar5.getNotificationCenter();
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
                            ddaVar5.getMessagesStorage().a.b(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.bca.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            ddaVar4 = ddaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            bm6Var13 = bm6Var;
                            arrayList7 = arrayList;
                        } else {
                            ddaVar2 = ddaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.b(new vaa(ddaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    ddaVar2 = ddaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.b(new vaa(ddaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    rj.c0(ddaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        u87 u87Var3 = (u87) arrayList6.get(i16);
                        TLRPC.Message message11 = u87Var3.k;
                        ddaVar2.getMessagesStorage().O0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            c3b.v(ddaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = c3b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            c3b.v(ddaVar2.currentAccount, false).e0(Arrays.asList(u87Var3));
                            ddaVar2.getMessagesStorage().a2(u87.B0(message11), message11);
                        }
                        ddaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ddaVar2.c0(message11.id);
                        ddaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                dda ddaVar6 = (dda) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                u87 u87Var4 = (u87) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ddaVar6.getMessagesStorage().l1(arrayList17, false, true, false, 0, false, 0, 0L);
                    q4c q4cVar = ddaVar6.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) q4cVar.e.f(q4c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        q4cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new paa(ddaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                rj.c0(ddaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                ddaVar6.h0(message12.id, z9);
                ddaVar6.k0(u87Var4);
                return;
            case 2:
                ((ci2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                jx4 jx4Var = (jx4) this.b;
                fx4 fx4Var = (fx4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                fx4 fx4Var2 = (fx4) this.f;
                ix4[] ix4VarArr2 = (ix4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = jx4Var.c;
                jx4Var.f = false;
                if (fx4Var != null && (z10 || iArr4.length > 0)) {
                    if (fx4Var2 != null) {
                        jx4Var.d = fx4Var;
                    }
                    for (int i18 = 0; i18 < ix4VarArr2.length; i18++) {
                        if (arrayList18.contains(ix4VarArr2[i18])) {
                            ix4 ix4Var = ix4VarArr2[i18];
                            Object obj = objArr4[i18];
                            ix4Var.a(fx4Var, iArr4);
                        }
                    }
                    for (ix4 ix4Var2 : (ix4[]) arrayList18.toArray(new ix4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < ix4VarArr2.length) {
                                if (ix4VarArr2[i19] != ix4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(ix4Var2)) {
                            ix4Var2.a(fx4Var, iArr4);
                        }
                    }
                }
                jx4Var.e();
                return;
            case 4:
                d57 d57Var = (d57) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = d57Var.k;
                ArrayList arrayList19 = d57Var.e;
                e eVar = d57Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            ah7.s1(i20).e3(0, tL_updates.chats.get(0).id, true);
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
                        w47 w47Var = d57Var.f;
                        d57 d57Var2 = w47Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = d57Var2.c;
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
                            w47Var.s((!w47Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                w47Var.s(1);
                            }
                        }
                        d57Var.f(d57Var.t, false, true);
                        if (z11) {
                            g31 g31Var = new g31(eVar.getParentActivity(), eVar.getResourceProvider());
                            bf0 bf0Var = g31Var.a;
                            bf0Var.setRoundRadius(pl.M(15.0f));
                            bf0Var.g(user, new pc0(0, user));
                            String k = mhc.k(user, true);
                            if (d57Var.a) {
                                a0 = qf6.a0("HasBeenAddedToChannel", null, 2131749110, k);
                            } else {
                                a0 = qf6.a0("HasBeenAddedToGroup", null, 2131749109, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new zdc(pl.o()), indexOf, k.length() + indexOf, 18);
                            g31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                u31.g(eVar, g31Var, 2750).j();
                            } else {
                                u31.f(d57Var.h, g31Var, 2750).j();
                            }
                        }
                        r6 w = eVar.getActionBar().w();
                        if (TextUtils.isEmpty(d57Var.t) && d57Var.l) {
                            r7 j2 = w.j(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            j2.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    rj.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                cw1 cw1Var = (cw1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new ms6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), cw1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                py2 e = py2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((pdc) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public oba(jx4 jx4Var, fx4 fx4Var, boolean z, int[] iArr, fx4 fx4Var2, ix4[] ix4VarArr, fx4 fx4Var3, Object[] objArr) {
        this.b = jx4Var;
        this.c = fx4Var;
        this.e = z;
        this.d = iArr;
        this.f = fx4Var2;
        this.h = ix4VarArr;
        this.n = objArr;
    }

    public oba(d57 d57Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = d57Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public oba(dda ddaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ddaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public oba(dda ddaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, u87 u87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ddaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = u87Var;
        this.e = z;
        this.f = tLObject2;
    }

    public oba(pdc pdcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = pdcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public oba(File file, ArrayList arrayList, e eVar, cw1 cw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = cw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
