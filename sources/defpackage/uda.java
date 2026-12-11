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
public final class uda implements Runnable {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public uda(ki2 ki2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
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
        vn6 vn6Var;
        int i3;
        final ca7 ca7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        ifa ifaVar;
        vn6 vn6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        vn6 vn6Var3;
        vn6 vn6Var4;
        SparseArray sparseArray2;
        vn6 vn6Var5;
        byte b;
        yx4[] yx4VarArr;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 0;
        int i8 = 1;
        switch (this.a) {
            case 0:
                ifa ifaVar2 = (ifa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    vn6 vn6Var6 = new vn6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i9 = 0;
                    i = 2;
                    vn6 vn6Var7 = null;
                    boolean z7 = z5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            vn6Var6.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z4 = z7;
                            vn6Var2 = vn6Var6;
                            arrayList4 = arrayList8;
                            ifaVar = ifaVar2;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            ifa ifaVar3 = ifaVar2;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z4 = z7;
                                Utilities.d.b(new yca(ifaVar3, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                vn6 vn6Var8 = vn6Var6;
                                ifaVar = ifaVar3;
                                vn6Var2 = vn6Var8;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z7;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = x64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    vn6 vn6Var9 = vn6Var6;
                                    ifaVar = ifaVar3;
                                    vn6Var2 = vn6Var9;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    vn6 vn6Var10 = vn6Var7;
                                    long S1 = li7.S1(tL_updateNewChannelMessage);
                                    li7 messagesController = ifaVar3.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (vn6Var10 == null) {
                                            vn6Var3 = new vn6();
                                        } else {
                                            vn6Var3 = vn6Var10;
                                        }
                                        long B0 = ca7.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) vn6Var3.f(B0);
                                        vn6Var4 = vn6Var6;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            vn6Var3.k(B0, sparseArray2);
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
                                            vn6Var5 = vn6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            vn6Var5 = vn6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        vn6Var4 = vn6Var6;
                                        b = 1;
                                        vn6Var5 = vn6Var10;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new zca(ifaVar3, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ifaVar = ifaVar3;
                                        vn6Var2 = vn6Var4;
                                        Utilities.d.b(new ada(ifaVar, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ifaVar = ifaVar3;
                                        arrayList4 = arrayList8;
                                        vn6Var2 = vn6Var4;
                                    }
                                    i9 = i11;
                                    vn6Var7 = vn6Var5;
                                } else {
                                    vn6 vn6Var11 = vn6Var6;
                                    ifaVar = ifaVar3;
                                    vn6Var2 = vn6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    vn6 vn6Var12 = vn6Var7;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        vn6Var7 = vn6Var12;
                                        i5 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        z89 f = z89.f(ifaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = ca7.K1(((ca7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(ca7.J1(((ca7) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, K1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList11;
                                        vn6Var7 = vn6Var12;
                                        z4 = z4;
                                    } else {
                                        arrayList4 = arrayList11;
                                        vn6Var7 = vn6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z6 = false;
                        }
                        i9 += i5;
                        i8 = i5;
                        ifaVar2 = ifaVar;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        vn6Var6 = vn6Var2;
                        z7 = z4;
                    }
                    final boolean z8 = z7;
                    int i12 = i8;
                    vn6 vn6Var13 = vn6Var6;
                    ArrayList arrayList12 = arrayList9;
                    ifa ifaVar4 = ifaVar2;
                    vn6 vn6Var14 = vn6Var7;
                    if (!arrayList12.isEmpty()) {
                        ifaVar4.getMessagesStorage().h1(arrayList12, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (vn6Var14 != null) {
                        ifaVar4.getMessagesStorage().c1(null, null, vn6Var14, i12);
                        ru7 notificationCenter = ifaVar4.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = vn6Var14;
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
                        ca7 ca7Var2 = (ca7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = ca7Var2.k;
                        final int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final ifa ifaVar5 = ifaVar4;
                        Integer num = (Integer) vn6Var13.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray3.get(num.intValue())) != null) {
                            ca7.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = ca7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                ca7Var = ca7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                vn6Var = vn6Var13;
                                i3 = i13;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ifaVar5.y0((ca7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                vn6Var = vn6Var13;
                                i3 = i13;
                                ca7Var = ca7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ifaVar5.y0(ca7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = ca7Var.p1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) ifaVar5.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ifaVar5.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ifaVar5.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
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
                            ifaVar5.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ru7 notificationCenter2 = ifaVar5.getNotificationCenter();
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
                            ru7 notificationCenter3 = ifaVar5.getNotificationCenter();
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
                            ifaVar5.getMessagesStorage().a.b(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.run():void");
                                }
                            });
                            i13 = i3 + 1;
                            ifaVar4 = ifaVar5;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            vn6Var13 = vn6Var;
                            arrayList7 = arrayList;
                        } else {
                            ifaVar2 = ifaVar5;
                            z2 = z8;
                            z = true;
                            Utilities.d.b(new bda(ifaVar2, updates, (byte) 1));
                            r3 = z2;
                        }
                    }
                    ifaVar2 = ifaVar4;
                    z2 = z8;
                    z = false;
                    Utilities.d.b(new bda(ifaVar2, updates, (byte) 1));
                    r3 = z2;
                } else {
                    i = 2;
                    ck.c0(ifaVar2.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        ca7 ca7Var3 = (ca7) arrayList6.get(i16);
                        TLRPC.Message message11 = ca7Var3.k;
                        ifaVar2.getMessagesStorage().O0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            o5b.v(ifaVar2.currentAccount, false);
                            message11.errorAllowedPriceStars = o5b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            o5b.v(ifaVar2.currentAccount, false).e0(Arrays.asList(ca7Var3));
                            ifaVar2.getMessagesStorage().a2(ca7.B0(message11), message11);
                        }
                        ifaVar2.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ifaVar2.c0(message11.id);
                        ifaVar2.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    return;
                }
                return;
            case 1:
                ifa ifaVar6 = (ifa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                ca7 ca7Var4 = (ca7) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ifaVar6.getMessagesStorage().l1(arrayList17, false, true, false, 0, false, 0, 0L);
                    z6c z6cVar = ifaVar6.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) z6cVar.e.f(z6c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        z6cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new vca(ifaVar6, updates2, message12, z9, (byte) 0));
                    return;
                }
                ck.c0(ifaVar6.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                ifaVar6.h0(message12.id, z9);
                ifaVar6.k0(ca7Var4);
                return;
            case 2:
                ((ki2) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                zx4 zx4Var = (zx4) this.b;
                vx4 vx4Var = (vx4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                vx4 vx4Var2 = (vx4) this.f;
                yx4[] yx4VarArr2 = (yx4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = zx4Var.c;
                zx4Var.f = false;
                if (vx4Var != null && (z10 || iArr4.length > 0)) {
                    if (vx4Var2 != null) {
                        zx4Var.d = vx4Var;
                    }
                    for (int i18 = 0; i18 < yx4VarArr2.length; i18++) {
                        if (arrayList18.contains(yx4VarArr2[i18])) {
                            yx4 yx4Var = yx4VarArr2[i18];
                            Object obj = objArr4[i18];
                            yx4Var.a(vx4Var, iArr4);
                        }
                    }
                    for (yx4 yx4Var2 : (yx4[]) arrayList18.toArray(new yx4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 < yx4VarArr2.length) {
                                if (yx4VarArr2[i19] != yx4Var2) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 < 0 && arrayList18.contains(yx4Var2)) {
                            yx4Var2.a(vx4Var, iArr4);
                        }
                    }
                }
                zx4Var.e();
                return;
            case 4:
                l67 l67Var = (l67) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z11 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i20 = l67Var.k;
                ArrayList arrayList19 = l67Var.e;
                e eVar = l67Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            li7.s1(i20).e3(0, tL_updates.chats.get(0).id, true);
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
                        e67 e67Var = l67Var.f;
                        l67 l67Var2 = e67Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = l67Var2.c;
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
                            e67Var.r((!e67Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                e67Var.r(1);
                            }
                        }
                        l67Var.f(l67Var.t, false, true);
                        if (z11) {
                            q31 q31Var = new q31(eVar.getParentActivity(), eVar.getResourceProvider());
                            lf0 lf0Var = q31Var.a;
                            lf0Var.setRoundRadius(am.M(15.0f));
                            lf0Var.g(user, new zc0(0, user));
                            String k = rjc.k(user, true);
                            if (l67Var.a) {
                                a0 = jh6.a0("HasBeenAddedToChannel", null, 2131749094, k);
                            } else {
                                a0 = jh6.a0("HasBeenAddedToGroup", null, 2131749093, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, k.length() + indexOf, 18);
                            q31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                e41.g(eVar, q31Var, 2750).j();
                            } else {
                                e41.f(l67Var.h, q31Var, 2750).j();
                            }
                        }
                        s6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(l67Var.t) && l67Var.l) {
                            t7 i23 = x.i(0);
                            if (arrayList19.isEmpty()) {
                                i7 = 8;
                            }
                            i23.setVisibility(i7);
                            return;
                        }
                        return;
                    }
                    ck.c0(i20, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                hw1 hw1Var = (hw1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new vt6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new Object(), hw1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z12) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                vy2 e = vy2.e();
                if (z12) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((tfc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public uda(zx4 zx4Var, vx4 vx4Var, boolean z, int[] iArr, vx4 vx4Var2, yx4[] yx4VarArr, vx4 vx4Var3, Object[] objArr) {
        this.b = zx4Var;
        this.c = vx4Var;
        this.e = z;
        this.d = iArr;
        this.f = vx4Var2;
        this.h = yx4VarArr;
        this.n = objArr;
    }

    public uda(l67 l67Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = l67Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public uda(ifa ifaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ifaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public uda(ifa ifaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ca7 ca7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ifaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = ca7Var;
        this.e = z;
        this.f = tLObject2;
    }

    public uda(tfc tfcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = tfcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public uda(File file, ArrayList arrayList, e eVar, hw1 hw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = hw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
