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
public final class nba implements Runnable {
    public final byte a = 4;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public nba(bi2 bi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = bi2Var;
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
        zl6 zl6Var;
        int i3;
        final s87 s87Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        cda cdaVar;
        zl6 zl6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String J1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        zl6 zl6Var3;
        zl6 zl6Var4;
        SparseArray sparseArray2;
        zl6 zl6Var5;
        byte b;
        gx4[] gx4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                cda cdaVar2 = (cda) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    zl6 zl6Var6 = new zl6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    zl6 zl6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            zl6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            zl6Var2 = zl6Var6;
                            arrayList4 = arrayList8;
                            cdaVar = cdaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            cda cdaVar3 = cdaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.c(new raa(cdaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                zl6 zl6Var8 = zl6Var6;
                                cdaVar = cdaVar3;
                                zl6Var2 = zl6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = q64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    zl6 zl6Var9 = zl6Var6;
                                    cdaVar = cdaVar3;
                                    zl6Var2 = zl6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    zl6 zl6Var10 = zl6Var7;
                                    long S1 = yg7.S1(tL_updateNewChannelMessage);
                                    yg7 messagesController = cdaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (zl6Var10 == null) {
                                            zl6Var3 = new zl6();
                                        } else {
                                            zl6Var3 = zl6Var10;
                                        }
                                        long B0 = s87.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) zl6Var3.f(B0);
                                        zl6Var4 = zl6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            zl6Var3.k(B0, sparseArray2);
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
                                            zl6Var5 = zl6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            zl6Var5 = zl6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        zl6Var4 = zl6Var6;
                                        b = 1;
                                        zl6Var5 = zl6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.c(new saa(cdaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        cdaVar = cdaVar3;
                                        zl6Var2 = zl6Var4;
                                        Utilities.d.c(new taa(cdaVar, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        cdaVar = cdaVar3;
                                        arrayList4 = arrayList8;
                                        zl6Var2 = zl6Var4;
                                    }
                                    i9 = i11;
                                    zl6Var7 = zl6Var5;
                                } else {
                                    zl6 zl6Var11 = zl6Var6;
                                    cdaVar = cdaVar3;
                                    zl6Var2 = zl6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    zl6 zl6Var12 = zl6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        zl6Var7 = zl6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        k69 f = k69.f(cdaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            J1 = null;
                                        } else {
                                            i4 = 0;
                                            J1 = s87.J1(((s87) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(s87.I1(((s87) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, J1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        zl6Var7 = zl6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        zl6Var7 = zl6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        cdaVar2 = cdaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        zl6Var6 = zl6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    zl6 zl6Var13 = zl6Var6;
                    ArrayList arrayList12 = arrayList9;
                    cda cdaVar4 = cdaVar2;
                    zl6 zl6Var14 = zl6Var7;
                    if (!arrayList12.isEmpty()) {
                        cdaVar4.getMessagesStorage().g1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (zl6Var14 != null) {
                        cdaVar4.getMessagesStorage().b1(null, null, zl6Var14, i12);
                        ds7 notificationCenter = cdaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = zl6Var14;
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
                        s87 s87Var2 = (s87) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = s87Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final cda cdaVar5 = cdaVar4;
                        Integer num = (Integer) zl6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            s87.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = s87Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                s87Var = s87Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                zl6Var = zl6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                cdaVar5.y0((s87) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                zl6Var = zl6Var13;
                                i3 = i13;
                                s87Var = s87Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                cdaVar5.y0(s87Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int o1 = s87Var.o1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) cdaVar5.getMessagesController().Q.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(cdaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    cdaVar5.getMessagesController().Q.put(Long.valueOf(message3.dialog_id), num2);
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
                            cdaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ds7 notificationCenter2 = cdaVar5.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i14);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(o1);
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
                            ds7 notificationCenter3 = cdaVar5.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i14);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(o1);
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
                            cdaVar5.getMessagesStorage().a.c(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.aca.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            cdaVar4 = cdaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            zl6Var13 = zl6Var;
                            arrayList7 = arrayList;
                        } else {
                            cdaVar2 = cdaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.c(new uaa(cdaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    cdaVar2 = cdaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.c(new uaa(cdaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    qj.c0(cdaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        s87 s87Var3 = (s87) arrayList6.get(i16);
                        TLRPC.Message message11 = s87Var3.k;
                        cdaVar2.getMessagesStorage().N0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            b3b.v(cdaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = b3b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            b3b.v(cdaVar2.currentAccount, false).e0(Arrays.asList(s87Var3));
                            cdaVar2.getMessagesStorage().Z1(s87.B0(message11), message11);
                        }
                        cdaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        cdaVar2.c0(message11.id);
                        cdaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                cda cdaVar6 = (cda) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                s87 s87Var4 = (s87) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    cdaVar6.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, 0, 0L);
                    p4c p4cVar = cdaVar6.getMessagesController().h4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) p4cVar.e.f(p4c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        p4cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.c(new oaa(cdaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                qj.c0(cdaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                cdaVar6.h0(message12.id, z9);
                cdaVar6.k0(s87Var4);
                return;
            case 2:
                ((bi2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                hx4 hx4Var = (hx4) this.b;
                dx4 dx4Var = (dx4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                dx4 dx4Var2 = (dx4) this.f;
                gx4[] gx4VarArr2 = (gx4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = hx4Var.c;
                hx4Var.f = false;
                if (dx4Var != null && (z10 || iArr4.length > 0)) {
                    if (dx4Var2 != null) {
                        hx4Var.d = dx4Var;
                    }
                    for (int i18 = 0; i18 < gx4VarArr2.length; i18++) {
                        if (arrayList18.contains(gx4VarArr2[i18])) {
                            gx4 gx4Var = gx4VarArr2[i18];
                            Object obj = objArr4[i18];
                            gx4Var.a(dx4Var, iArr4);
                        }
                    }
                    for (gx4 gx4Var2 : (gx4[]) arrayList18.toArray(new gx4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < gx4VarArr2.length) {
                                if (gx4VarArr2[i19] != gx4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(gx4Var2)) {
                            gx4Var2.a(dx4Var, iArr4);
                        }
                    }
                }
                hx4Var.e();
                return;
            case 4:
                b57 b57Var = (b57) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = b57Var.k;
                ArrayList arrayList19 = b57Var.e;
                e eVar = b57Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            yg7.s1(i20).d3(0, tL_updates.chats.get(0).id, true);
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
                        u47 u47Var = b57Var.f;
                        b57 b57Var2 = u47Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = b57Var2.c;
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
                            u47Var.s((!u47Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                u47Var.s(1);
                            }
                        }
                        b57Var.f(b57Var.t, false, true);
                        if (z11) {
                            f31 f31Var = new f31(eVar.getParentActivity(), eVar.getResourceProvider());
                            af0 af0Var = f31Var.a;
                            af0Var.setRoundRadius(ol.M(15.0f));
                            af0Var.g(user, new oc0(0, user));
                            String k = lhc.k(user, true);
                            if (b57Var.a) {
                                a0 = of6.a0("HasBeenAddedToChannel", null, 2131749110, k);
                            } else {
                                a0 = of6.a0("HasBeenAddedToGroup", null, 2131749109, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new ydc(ol.o()), indexOf, k.length() + indexOf, 18);
                            f31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                t31.g(eVar, f31Var, 2750).j();
                            } else {
                                t31.f(b57Var.h, f31Var, 2750).j();
                            }
                        }
                        r6 w = eVar.getActionBar().w();
                        if (TextUtils.isEmpty(b57Var.t) && b57Var.l) {
                            r7 j2 = w.j(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            j2.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    qj.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                bw1 bw1Var = (bw1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new ks6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), bw1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                oy2 e = oy2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((odc) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public nba(hx4 hx4Var, dx4 dx4Var, boolean z, int[] iArr, dx4 dx4Var2, gx4[] gx4VarArr, dx4 dx4Var3, Object[] objArr) {
        this.b = hx4Var;
        this.c = dx4Var;
        this.e = z;
        this.d = iArr;
        this.f = dx4Var2;
        this.h = gx4VarArr;
        this.n = objArr;
    }

    public nba(b57 b57Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = b57Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public nba(cda cdaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = cdaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public nba(cda cdaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s87 s87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = cdaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = s87Var;
        this.e = z;
        this.f = tLObject2;
    }

    public nba(odc odcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = odcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public nba(File file, ArrayList arrayList, e eVar, bw1 bw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = bw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
