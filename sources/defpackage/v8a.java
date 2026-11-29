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
public final class v8a implements Runnable {
    public final byte a = 4;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public v8a(sh2 sh2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = sh2Var;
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
        zj6 zj6Var;
        int i3;
        final s67 s67Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        jaa jaaVar;
        zj6 zj6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String J1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        zj6 zj6Var3;
        zj6 zj6Var4;
        SparseArray sparseArray2;
        zj6 zj6Var5;
        byte b;
        qv4[] qv4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                jaa jaaVar2 = (jaa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    zj6 zj6Var6 = new zj6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    zj6 zj6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            zj6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            zj6Var2 = zj6Var6;
                            arrayList4 = arrayList8;
                            jaaVar = jaaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            jaa jaaVar3 = jaaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.c(new z7a(jaaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                zj6 zj6Var8 = zj6Var6;
                                jaaVar = jaaVar3;
                                zj6Var2 = zj6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = t54.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    zj6 zj6Var9 = zj6Var6;
                                    jaaVar = jaaVar3;
                                    zj6Var2 = zj6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    zj6 zj6Var10 = zj6Var7;
                                    long T1 = ye7.T1(tL_updateNewChannelMessage);
                                    ye7 messagesController = jaaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat N0 = messagesController.N0(Long.valueOf(T1));
                                    if ((N0 == null || N0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (zj6Var10 == null) {
                                            zj6Var3 = new zj6();
                                        } else {
                                            zj6Var3 = zj6Var10;
                                        }
                                        long B0 = s67.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) zj6Var3.f(B0);
                                        zj6Var4 = zj6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            zj6Var3.k(B0, sparseArray2);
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
                                            zj6Var5 = zj6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            zj6Var5 = zj6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        zj6Var4 = zj6Var6;
                                        b = 1;
                                        zj6Var5 = zj6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.c(new a8a(jaaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        jaaVar = jaaVar3;
                                        zj6Var2 = zj6Var4;
                                        Utilities.d.c(new b8a(jaaVar, tL_updateNewChannelMessage, T1, (byte) 1));
                                    } else {
                                        jaaVar = jaaVar3;
                                        arrayList4 = arrayList8;
                                        zj6Var2 = zj6Var4;
                                    }
                                    i9 = i11;
                                    zj6Var7 = zj6Var5;
                                } else {
                                    zj6 zj6Var11 = zj6Var6;
                                    jaaVar = jaaVar3;
                                    zj6Var2 = zj6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    zj6 zj6Var12 = zj6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        zj6Var7 = zj6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        q39 f = q39.f(jaaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            J1 = null;
                                        } else {
                                            i4 = 0;
                                            J1 = s67.J1(((s67) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(s67.I1(((s67) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, J1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        zj6Var7 = zj6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        zj6Var7 = zj6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        jaaVar2 = jaaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        zj6Var6 = zj6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    zj6 zj6Var13 = zj6Var6;
                    ArrayList arrayList12 = arrayList9;
                    jaa jaaVar4 = jaaVar2;
                    zj6 zj6Var14 = zj6Var7;
                    if (!arrayList12.isEmpty()) {
                        jaaVar4.getMessagesStorage().g1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (zj6Var14 != null) {
                        jaaVar4.getMessagesStorage().b1(null, null, zj6Var14, i12);
                        op7 notificationCenter = jaaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = zj6Var14;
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
                        s67 s67Var2 = (s67) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = s67Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final jaa jaaVar5 = jaaVar4;
                        Integer num = (Integer) zj6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            s67.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = s67Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                s67Var = s67Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                zj6Var = zj6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                jaaVar5.y0((s67) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                zj6Var = zj6Var13;
                                i3 = i13;
                                s67Var = s67Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                jaaVar5.y0(s67Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int o1 = s67Var.o1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) jaaVar5.getMessagesController().Q.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(jaaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    jaaVar5.getMessagesController().Q.put(Long.valueOf(message3.dialog_id), num2);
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
                            jaaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            op7 notificationCenter2 = jaaVar5.getNotificationCenter();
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
                            op7 notificationCenter3 = jaaVar5.getNotificationCenter();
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
                            jaaVar5.getMessagesStorage().a.c(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.i9a.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            jaaVar4 = jaaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            zj6Var13 = zj6Var;
                            arrayList7 = arrayList;
                        } else {
                            jaaVar2 = jaaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.c(new c8a(jaaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    jaaVar2 = jaaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.c(new c8a(jaaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    jk.c0(jaaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        s67 s67Var3 = (s67) arrayList6.get(i16);
                        TLRPC.Message message11 = s67Var3.k;
                        jaaVar2.getMessagesStorage().N0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            e0b.v(jaaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = e0b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            e0b.v(jaaVar2.currentAccount, false).e0(Arrays.asList(s67Var3));
                            jaaVar2.getMessagesStorage().Z1(s67.B0(message11), message11);
                        }
                        jaaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        jaaVar2.c0(message11.id);
                        jaaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                jaa jaaVar6 = (jaa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                s67 s67Var4 = (s67) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    jaaVar6.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, 0, 0L);
                    s1c s1cVar = jaaVar6.getMessagesController().h4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) s1cVar.e.f(s1c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        s1cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.c(new w7a(jaaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                jk.c0(jaaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                jaaVar6.h0(message12.id, z9);
                jaaVar6.k0(s67Var4);
                return;
            case 2:
                ((sh2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                rv4 rv4Var = (rv4) this.b;
                nv4 nv4Var = (nv4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                nv4 nv4Var2 = (nv4) this.f;
                qv4[] qv4VarArr2 = (qv4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = rv4Var.c;
                rv4Var.f = false;
                if (nv4Var != null && (z10 || iArr4.length > 0)) {
                    if (nv4Var2 != null) {
                        rv4Var.d = nv4Var;
                    }
                    for (int i18 = 0; i18 < qv4VarArr2.length; i18++) {
                        if (arrayList18.contains(qv4VarArr2[i18])) {
                            qv4 qv4Var = qv4VarArr2[i18];
                            Object obj = objArr4[i18];
                            qv4Var.a(nv4Var, iArr4);
                        }
                    }
                    for (qv4 qv4Var2 : (qv4[]) arrayList18.toArray(new qv4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < qv4VarArr2.length) {
                                if (qv4VarArr2[i19] != qv4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(qv4Var2)) {
                            qv4Var2.a(nv4Var, iArr4);
                        }
                    }
                }
                rv4Var.e();
                return;
            case 4:
                c37 c37Var = (c37) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = c37Var.k;
                ArrayList arrayList19 = c37Var.e;
                e eVar = c37Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            ye7.t1(i20).f3(0, tL_updates.chats.get(0).id, true);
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
                        v27 v27Var = c37Var.f;
                        c37 c37Var2 = v27Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = c37Var2.c;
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
                            v27Var.s((!v27Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                v27Var.s(1);
                            }
                        }
                        c37Var.f(c37Var.t, false, true);
                        if (z11) {
                            h31 h31Var = new h31(eVar.getParentActivity(), eVar.getResourceProvider());
                            df0 df0Var = h31Var.a;
                            df0Var.setRoundRadius(hm.L(15.0f));
                            df0Var.g(user, new rc0(0, user));
                            String k = nec.k(user, true);
                            if (c37Var.a) {
                                a0 = nd6.a0("HasBeenAddedToChannel", null, 2131749086, k);
                            } else {
                                a0 = nd6.a0("HasBeenAddedToGroup", null, 2131749085, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new bbc(hm.o()), indexOf, k.length() + indexOf, 18);
                            h31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                v31.g(eVar, h31Var, 2750).j();
                            } else {
                                v31.f(c37Var.h, h31Var, 2750).j();
                            }
                        }
                        r6 u = eVar.getActionBar().u();
                        if (TextUtils.isEmpty(c37Var.t) && c37Var.l) {
                            r7 j2 = u.j(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            j2.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    jk.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                zv1 zv1Var = (zv1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new lq6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), zv1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.U(document2, document, false, null);
                xx2 e = xx2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((rac) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public v8a(rv4 rv4Var, nv4 nv4Var, boolean z, int[] iArr, nv4 nv4Var2, qv4[] qv4VarArr, nv4 nv4Var3, Object[] objArr) {
        this.b = rv4Var;
        this.c = nv4Var;
        this.e = z;
        this.d = iArr;
        this.f = nv4Var2;
        this.h = qv4VarArr;
        this.n = objArr;
    }

    public v8a(c37 c37Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = c37Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public v8a(jaa jaaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = jaaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public v8a(jaa jaaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s67 s67Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = jaaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = s67Var;
        this.e = z;
        this.f = tLObject2;
    }

    public v8a(rac racVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = racVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public v8a(File file, ArrayList arrayList, e eVar, zv1 zv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = zv1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
