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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public final class pna implements Runnable {
    public final byte a = 4;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public pna(bl2 bl2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = bl2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    @Override
    public final void run() {
        ?? r8;
        int i;
        boolean z;
        String str;
        int i2;
        boolean z2;
        TLRPC.Message message;
        char c;
        final int i3;
        int i4;
        final qh7 qh7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        boolean z4;
        jv6 jv6Var;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i5;
        String N1;
        Integer valueOf;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        jv6 jv6Var2;
        byte b;
        u35[] u35VarArr;
        ArrayList arrayList5;
        int i7;
        int i8;
        String a0;
        String str2;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i9 = 1;
        switch (this.a) {
            case 0:
                epa epaVar = (epa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    jv6 jv6Var3 = new jv6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5;
                    i = 2;
                    int i10 = 0;
                    jv6 jv6Var4 = null;
                    while (i10 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i10);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            jv6Var3.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i10);
                            i10--;
                            z4 = z5;
                            jv6Var = jv6Var3;
                            arrayList4 = arrayList8;
                            epaVar = epaVar;
                            i6 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            epa epaVar2 = epaVar;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray2.put(message4.id, message4);
                                z4 = z5;
                                Utilities.d.b(new wma(epaVar2, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i10);
                                i10--;
                                epaVar = epaVar2;
                                jv6Var = jv6Var3;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z4 = z5;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = ob4.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray2.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i10);
                                    i10--;
                                    epaVar = epaVar2;
                                    jv6Var = jv6Var3;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long W1 = cq7.W1(tL_updateNewChannelMessage);
                                    TLRPC.Chat O0 = epaVar2.getMessagesController().O0(Long.valueOf(W1));
                                    if ((O0 == null || O0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (jv6Var4 == null) {
                                            jv6Var4 = new jv6();
                                        }
                                        long E0 = qh7.E0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) jv6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            jv6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i11 = messageReplyHeader2.reply_to_top_id;
                                        if (i11 == 0) {
                                            i11 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i11);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i11, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            jv6Var2 = jv6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            jv6Var2 = jv6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        jv6Var2 = jv6Var3;
                                        b = 1;
                                    }
                                    jv6 jv6Var5 = jv6Var4;
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new xma(epaVar2, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i10);
                                    int i12 = i10 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        jv6Var = jv6Var2;
                                        arrayList3 = arrayList9;
                                        epaVar = epaVar2;
                                        Utilities.d.b(new yma(epaVar2, tL_updateNewChannelMessage, W1, (byte) 1));
                                    } else {
                                        epaVar = epaVar2;
                                        arrayList4 = arrayList8;
                                        jv6Var = jv6Var2;
                                        arrayList3 = arrayList9;
                                    }
                                    jv6Var4 = jv6Var5;
                                    i10 = i12;
                                } else {
                                    epaVar = epaVar2;
                                    jv6Var = jv6Var3;
                                    ArrayList<TLRPC.Update> arrayList10 = arrayList8;
                                    arrayList3 = arrayList9;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList10.remove(i10);
                                        i10--;
                                        arrayList4 = arrayList10;
                                        i6 = 1;
                                        z6 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        vh9 f = vh9.f(epaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            N1 = null;
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            N1 = qh7.N1(((qh7) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(qh7.M1(((qh7) arrayList6.get(i5)).k));
                                        }
                                        f.j(update, N1, valueOf.intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList10.remove(i10);
                                        i10--;
                                        arrayList4 = arrayList10;
                                    } else {
                                        arrayList4 = arrayList10;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z6 = false;
                        }
                        i10 += i6;
                        i9 = i6;
                        jv6Var3 = jv6Var;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        z5 = z4;
                    }
                    final boolean z7 = z5;
                    int i13 = i9;
                    jv6 jv6Var6 = jv6Var3;
                    ArrayList arrayList11 = arrayList9;
                    if (!arrayList11.isEmpty()) {
                        epaVar.getMessagesStorage().j1(arrayList11, i13);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (jv6Var4 != null) {
                        epaVar.getMessagesStorage().e1(null, null, jv6Var4, i13);
                        v28 notificationCenter = epaVar.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i13] = null;
                        objArr[2] = jv6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i13];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i14 = 0;
                    while (i14 < arrayList6.size()) {
                        qh7 qh7Var2 = (qh7) arrayList6.get(i14);
                        String str3 = (String) arrayList7.get(i14);
                        TLRPC.Message message8 = qh7Var2.k;
                        int i15 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final epa epaVar3 = epaVar;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) jv6Var6.f(message8.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray2.get(num.intValue())) != null) {
                            qh7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = qh7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                qh7Var = qh7Var2;
                                ArrayList arrayList14 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i15;
                                i4 = i14;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                epaVar3.y0((qh7) arrayList6.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i15;
                                i4 = i14;
                                qh7Var = qh7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                epaVar3.y0(qh7Var, message3, message3.id, Collections.singletonList(str3), false, -1, message3.params);
                            }
                            final int s1 = qh7Var.s1();
                            message2.id = message3.id;
                            int i16 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i16;
                            if (i16 != 0) {
                                message2.flags |= 1073741824;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) epaVar3.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(epaVar3.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    epaVar3.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                if (num2.intValue() < message3.id) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                message3.unread = z3;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            epaVar3.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            v28 notificationCenter2 = epaVar3.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i3);
                            Integer valueOf3 = Integer.valueOf(message2.id);
                            Long valueOf4 = Long.valueOf(message2.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(s1);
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
                            v28 notificationCenter3 = epaVar3.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i3);
                            Integer valueOf9 = Integer.valueOf(message2.id);
                            Long valueOf10 = Long.valueOf(message2.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(s1);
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
                            nv3 nv3Var = epaVar3.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            arrayList12 = arrayList2;
                            Runnable runnable = new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.ioa.run():void");
                                }
                            };
                            epaVar = epaVar3;
                            nv3Var.b(runnable);
                            i14 = i4 + 1;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c3 = c;
                            arrayList7 = arrayList;
                            jv6Var6 = jv6Var6;
                        } else {
                            epaVar = epaVar3;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new zma(epaVar, updates, (byte) 1));
                            r8 = z2;
                        }
                    }
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new zma(epaVar, updates, (byte) 1));
                    r8 = z2;
                } else {
                    r8 = z5;
                    i = 2;
                    el.c0(epaVar.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                }
                if (z) {
                    int i17 = 0;
                    while (i17 < arrayList6.size()) {
                        qh7 qh7Var3 = (qh7) arrayList6.get(i17);
                        TLRPC.Message message11 = qh7Var3.k;
                        epaVar.getMessagesStorage().Q0(r8, message11);
                        int i18 = i;
                        message11.send_state = i18;
                        if (r8 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            zfb.v(epaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = zfb.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            zfb.v(epaVar.currentAccount, false).e0(Arrays.asList(qh7Var3));
                            epaVar.getMessagesStorage().c2(qh7.E0(message11), message11);
                        }
                        epaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        epaVar.c0(message11.id);
                        epaVar.h0(message11.id, r8);
                        i17++;
                        i = i18;
                    }
                    return;
                }
                return;
            case 1:
                epa epaVar4 = (epa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                qh7 qh7Var4 = (qh7) this.n;
                boolean z8 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str4 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    epaVar4.getMessagesStorage().n1(arrayList16, false, true, false, 0, false, 0, 0L);
                    gic gicVar = epaVar4.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) gicVar.e.f(gic.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        gicVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new moa(epaVar4, updates2, message12, z8, (byte) 0));
                    return;
                }
                el.c0(epaVar4.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                epaVar4.h0(message12.id, z8);
                epaVar4.k0(qh7Var4);
                return;
            case 2:
                ((bl2) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                return;
            case 3:
                v35 v35Var = (v35) this.b;
                r35 r35Var = (r35) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                r35 r35Var2 = (r35) this.h;
                u35[] u35VarArr2 = (u35[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = v35Var.c;
                v35Var.f = false;
                if (r35Var != null && (z9 || iArr4.length > 0)) {
                    if (r35Var2 != null) {
                        v35Var.d = r35Var;
                    }
                    for (int i19 = 0; i19 < u35VarArr2.length; i19++) {
                        if (arrayList17.contains(u35VarArr2[i19])) {
                            u35 u35Var = u35VarArr2[i19];
                            Object obj = objArr4[i19];
                            u35Var.a(r35Var, iArr4);
                        }
                    }
                    for (u35 u35Var2 : (u35[]) arrayList17.toArray(new u35[0])) {
                        int i20 = 0;
                        while (true) {
                            if (i20 < u35VarArr2.length) {
                                if (u35VarArr2[i20] != u35Var2) {
                                    i20++;
                                }
                            } else {
                                i20 = -1;
                            }
                        }
                        if (i20 < 0 && arrayList17.contains(u35Var2)) {
                            u35Var2.a(r35Var, iArr4);
                        }
                    }
                }
                v35Var.e();
                return;
            case 4:
                be7 be7Var = (be7) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.f;
                int i21 = be7Var.k;
                ArrayList arrayList18 = be7Var.e;
                e eVar = be7Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            cq7.w1(i21).j3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i22 = 0;
                        while (true) {
                            if (i22 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i22);
                                } else {
                                    i22++;
                                }
                            }
                        }
                        ud7 ud7Var = be7Var.f;
                        be7 be7Var2 = ud7Var.c;
                        int i23 = 0;
                        while (true) {
                            arrayList5 = be7Var2.c;
                            if (i23 < arrayList5.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i23)).user_id == tL_chatInviteImporter.user_id) {
                                    i7 = i23;
                                } else {
                                    i23++;
                                }
                            } else {
                                i7 = -1;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList5.remove(i7);
                            ud7Var.s((!ud7Var.c.B ? 1 : 0) + i7);
                            if (arrayList5.isEmpty()) {
                                ud7Var.s(1);
                            }
                        }
                        be7Var.f(be7Var.t, false, true);
                        if (z10) {
                            g51 g51Var = new g51(eVar.getParentActivity(), eVar.getResourceProvider());
                            yg0 yg0Var = g51Var.a;
                            yg0Var.setRoundRadius(cn.M(15.0f));
                            yg0Var.g(user, new le0(0, user));
                            String k = lvc.k(user, true);
                            if (be7Var.a) {
                                a0 = uo6.a0("HasBeenAddedToChannel", null, 2131749006, k);
                            } else {
                                a0 = uo6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new vrc(cn.o()), indexOf, k.length() + indexOf, 18);
                            g51Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                u51.g(eVar, g51Var, 2750).j();
                            } else {
                                u51.f(be7Var.h, g51Var, 2750).j();
                            }
                        }
                        s6 z11 = eVar.getActionBar().z();
                        if (TextUtils.isEmpty(be7Var.t) && be7Var.l) {
                            t7 i24 = z11.i(0);
                            if (arrayList18.isEmpty()) {
                                i8 = 8;
                            } else {
                                i8 = 0;
                            }
                            i24.setVisibility(i8);
                            return;
                        }
                        return;
                    }
                    el.c0(i21, tL_error3, eVar, tLMethod_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 5:
                k3b k3bVar = (k3b) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                yw9 yw9Var = (yw9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z12 = this.e;
                String str5 = (String) this.f;
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new qwa(k3bVar, inputsimstatus.matched_subscription_id, (TLRPC.Updates) tLObject4, "none", (byte) 5));
                    yw9Var.a("ok");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                } else {
                    str2 = null;
                }
                k3bVar.v("confirmSimBindNative error " + str2);
                Utilities.d.b(new pxa((Object) k3bVar, (Object) tL_error4, "none", (byte) 7));
                if ("SIM_BIND_STORE_FAILED".equals(str2) && z12) {
                    k3bVar.u(null);
                    Utilities.d.c(new r59(k3bVar, str5, inputsimstatus, yw9Var), 2000L);
                    return;
                } else if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str2)) {
                    yw9Var.a("strong_primary");
                    return;
                } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str2) && !"SIM_BIND_UNAVAILABLE".equals(str2)) {
                    if (str2 == null) {
                        str2 = "error";
                    }
                    yw9Var.a(str2);
                    return;
                } else {
                    yw9Var.a("fallback");
                    return;
                }
            case 6:
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                wx1 wx1Var = (wx1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.n;
                boolean z13 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new l17(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().p1(arrayList19, 0, 11, false, new Object(), wx1Var);
                PhotoViewer r0 = PhotoViewer.r0();
                if (z13) {
                    document = document2;
                } else {
                    document = null;
                }
                r0.V(document2, document, false, null);
                n13 e = n13.e();
                if (z13) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((lrc) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                return;
        }
    }

    public pna(v35 v35Var, r35 r35Var, boolean z, int[] iArr, r35 r35Var2, u35[] u35VarArr, r35 r35Var3, Object[] objArr) {
        this.b = v35Var;
        this.c = r35Var;
        this.e = z;
        this.d = iArr;
        this.h = r35Var2;
        this.n = u35VarArr;
        this.f = objArr;
    }

    public pna(be7 be7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = be7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public pna(epa epaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public pna(epa epaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = qh7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public pna(k3b k3bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, yw9 yw9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = k3bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = yw9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public pna(lrc lrcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = lrcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public pna(File file, ArrayList arrayList, e eVar, wx1 wx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = wx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
