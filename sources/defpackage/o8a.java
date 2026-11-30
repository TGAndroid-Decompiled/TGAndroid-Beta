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
public final class o8a implements Runnable {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public final Object d;
    public final boolean e;
    public final Object f;
    public final Object h;
    public final Object n;

    public o8a(vg2 vg2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = vg2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = iArr;
        this.h = arrayList;
        this.e = z;
        this.n = user;
    }

    @Override
    public final void run() {
        ?? r4;
        int i;
        boolean z;
        String str;
        int i2;
        boolean z2;
        boolean z3;
        TLRPC.Message message;
        ej6 ej6Var;
        int i3;
        final y57 y57Var;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        char c;
        boolean z4;
        boolean z5;
        ej6 ej6Var2;
        ArrayList<TLRPC.Update> arrayList3;
        ArrayList arrayList4;
        int i4;
        String J1;
        Integer valueOf;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ej6 ej6Var3;
        byte b;
        ArrayList arrayList5;
        int i6;
        String a0;
        TLRPC.Document document;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        int i7 = 1;
        switch (this.a) {
            case 0:
                eaa eaaVar = (eaa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z6 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    ej6 ej6Var4 = new ej6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z7 = z6;
                    int i8 = 0;
                    ej6 ej6Var5 = null;
                    while (i8 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            ej6Var4.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i8);
                            i8--;
                            z5 = z6;
                            ej6Var2 = ej6Var4;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList9;
                            eaaVar = eaaVar;
                        } else {
                            eaa eaaVar2 = eaaVar;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message2 = tL_updateNewMessage.message;
                                sparseArray2.put(message2.id, message2);
                                z5 = z6;
                                Utilities.d.c(new s7a(eaaVar2, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                eaaVar = eaaVar2;
                                ej6Var2 = ej6Var4;
                                arrayList3 = arrayList8;
                                arrayList4 = arrayList9;
                            } else {
                                z5 = z6;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = x44.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray2.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    eaaVar = eaaVar2;
                                    ej6Var2 = ej6Var4;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long S1 = ce7.S1(tL_updateNewChannelMessage);
                                    TLRPC.Chat M0 = eaaVar2.getMessagesController().M0(Long.valueOf(S1));
                                    if ((M0 == null || M0.megagroup) && (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) != null && (messageReplyHeader.reply_to_top_id != 0 || messageReplyHeader.reply_to_msg_id != 0)) {
                                        if (ej6Var5 == null) {
                                            ej6Var5 = new ej6();
                                        }
                                        long B0 = y57.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) ej6Var5.f(B0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            ej6Var5.k(B0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i9);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i9, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            ej6Var3 = ej6Var4;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            ej6Var3 = ej6Var4;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    } else {
                                        ej6Var3 = ej6Var4;
                                        b = 1;
                                    }
                                    ej6 ej6Var6 = ej6Var5;
                                    TLRPC.Message message3 = tL_updateNewChannelMessage.message;
                                    sparseArray2.put(message3.id, message3);
                                    Utilities.d.c(new t7a(eaaVar2, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList9;
                                        ej6Var2 = ej6Var3;
                                        eaaVar = eaaVar2;
                                        Utilities.d.c(new u7a(eaaVar2, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        eaaVar = eaaVar2;
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList9;
                                        ej6Var2 = ej6Var3;
                                    }
                                    ej6Var5 = ej6Var6;
                                    i8 = i10;
                                } else {
                                    eaaVar = eaaVar2;
                                    ej6Var2 = ej6Var4;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList9;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message4 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray2.put(message4.id, message4);
                                        arrayList3.remove(i8);
                                        i8--;
                                        i5 = 1;
                                        z7 = true;
                                        i8 += i5;
                                        ej6Var4 = ej6Var2;
                                        arrayList8 = arrayList3;
                                        i7 = i5;
                                        arrayList9 = arrayList4;
                                        z6 = z5;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        j39 f = j39.f(eaaVar.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            J1 = null;
                                            i4 = 0;
                                        } else {
                                            i4 = 0;
                                            J1 = y57.J1(((y57) arrayList6.get(0)).k);
                                        }
                                        if (arrayList6.isEmpty()) {
                                            valueOf = null;
                                        } else {
                                            valueOf = Integer.valueOf(y57.I1(((y57) arrayList6.get(i4)).k));
                                        }
                                        f.j(update, J1, valueOf.intValue());
                                        TLRPC.Message message5 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray2.put(message5.id, message5);
                                        arrayList3.remove(i8);
                                        i8--;
                                    }
                                }
                            }
                            i5 = 1;
                            z7 = false;
                            i8 += i5;
                            ej6Var4 = ej6Var2;
                            arrayList8 = arrayList3;
                            i7 = i5;
                            arrayList9 = arrayList4;
                            z6 = z5;
                        }
                        i5 = 1;
                        i8 += i5;
                        ej6Var4 = ej6Var2;
                        arrayList8 = arrayList3;
                        i7 = i5;
                        arrayList9 = arrayList4;
                        z6 = z5;
                    }
                    final boolean z8 = z6;
                    int i11 = i7;
                    ej6 ej6Var7 = ej6Var4;
                    ArrayList arrayList10 = arrayList9;
                    i = 2;
                    if (!arrayList10.isEmpty()) {
                        eaaVar.getMessagesStorage().g1(arrayList10, i11);
                    }
                    char c2 = 3;
                    if (ej6Var5 != null) {
                        eaaVar.getMessagesStorage().b1(null, null, ej6Var5, i11);
                        ep7 notificationCenter = eaaVar.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = ej6Var5;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(78, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i11];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList11 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList6.size()) {
                        y57 y57Var2 = (y57) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        char c3 = c2;
                        final TLRPC.Message message6 = y57Var2.k;
                        final int i13 = message6.id;
                        final ArrayList arrayList12 = new ArrayList();
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) ej6Var7.f(message6.random_id);
                        if (num != null && (message = (TLRPC.Message) sparseArray2.get(num.intValue())) != null) {
                            y57.B0(message);
                            arrayList12.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message7 = y57Var2.k;
                                ej6Var = ej6Var7;
                                message7.ttl_period = message.ttl_period;
                                message7.flags |= 33554432;
                            } else {
                                ej6Var = ej6Var7;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                y57Var = y57Var2;
                                ArrayList arrayList13 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i12;
                                arrayList2 = arrayList11;
                                c = 4;
                                eaaVar.y0((y57) arrayList6.get(0), message, message.id, arrayList13, false, -1, message.params);
                                arrayList = arrayList13;
                            } else {
                                i3 = i12;
                                y57Var = y57Var2;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList11;
                                c = 4;
                                eaaVar.y0(y57Var, message, message.id, Collections.singletonList(str2), false, -1, message.params);
                            }
                            final int o1 = y57Var.o1();
                            message6.id = message.id;
                            int i14 = message.quick_reply_shortcut_id;
                            message6.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message6.flags |= 1073741824;
                            }
                            final long j = message.grouped_id;
                            if (!z8) {
                                Integer num2 = (Integer) eaaVar.getMessagesController().Q.get(Long.valueOf(message.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(eaaVar.getMessagesStorage().U(message.dialog_id, message.out));
                                    eaaVar.getMessagesController().Q.put(Long.valueOf(message.dialog_id), num2);
                                }
                                if (num2.intValue() < message.id) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                message.unread = z4;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            eaaVar.getStatsController().i(a.f(), 1, 1);
                            message6.send_state = 0;
                            message6.errorAllowedPriceStars = 0L;
                            message6.errorNewPriceStars = 0L;
                            ep7 notificationCenter2 = eaaVar.getNotificationCenter();
                            Integer valueOf2 = Integer.valueOf(i13);
                            Integer valueOf3 = Integer.valueOf(message6.id);
                            Long valueOf4 = Long.valueOf(message6.dialog_id);
                            Long valueOf5 = Long.valueOf(j);
                            Integer valueOf6 = Integer.valueOf(o1);
                            Boolean valueOf7 = Boolean.valueOf(z7);
                            arrayList11 = arrayList2;
                            final eaa eaaVar3 = eaaVar;
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf2;
                            objArr2[1] = valueOf3;
                            objArr2[2] = message6;
                            objArr2[c3] = valueOf4;
                            objArr2[c] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            notificationCenter2.k(21, objArr2);
                            ep7 notificationCenter3 = eaaVar3.getNotificationCenter();
                            Integer valueOf8 = Integer.valueOf(i13);
                            Integer valueOf9 = Integer.valueOf(message6.id);
                            Long valueOf10 = Long.valueOf(message6.dialog_id);
                            Long valueOf11 = Long.valueOf(j);
                            Integer valueOf12 = Integer.valueOf(o1);
                            Boolean valueOf13 = Boolean.valueOf(z7);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf8;
                            objArr3[1] = valueOf9;
                            objArr3[2] = message6;
                            objArr3[c3] = valueOf10;
                            objArr3[c] = valueOf11;
                            objArr3[5] = valueOf12;
                            objArr3[6] = valueOf13;
                            notificationCenter3.k(22, objArr3);
                            eaaVar = eaaVar3;
                            eaaVar3.getMessagesStorage().a.c(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.run():void");
                                }
                            });
                            i12 = i3 + 1;
                            c2 = c3;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            ej6Var7 = ej6Var;
                            arrayList7 = arrayList;
                        } else {
                            z2 = z8;
                            z3 = true;
                            Utilities.d.c(new v7a(eaaVar, updates, (byte) 1));
                            z = z3;
                            r4 = z2;
                        }
                    }
                    z2 = z8;
                    z3 = false;
                    Utilities.d.c(new v7a(eaaVar, updates, (byte) 1));
                    z = z3;
                    r4 = z2;
                } else {
                    r4 = z6;
                    i = 2;
                    ij.c0(eaaVar.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        y57 y57Var3 = (y57) arrayList6.get(i15);
                        TLRPC.Message message8 = y57Var3.k;
                        eaaVar.getMessagesStorage().N0(r4, message8);
                        int i16 = i;
                        message8.send_state = i16;
                        if (r4 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            wza.v(eaaVar.currentAccount, false);
                            message8.errorAllowedPriceStars = wza.l(tLObject2);
                            message8.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            wza.v(eaaVar.currentAccount, false).e0(Arrays.asList(y57Var3));
                            eaaVar.getMessagesStorage().Z1(y57.B0(message8), message8);
                        }
                        eaaVar.getNotificationCenter().k(23, Integer.valueOf(message8.id));
                        eaaVar.c0(message8.id);
                        eaaVar.h0(message8.id, r4);
                        i15++;
                        i = i16;
                    }
                    return;
                }
                return;
            case 1:
                eaa eaaVar4 = (eaa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message9 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                y57 y57Var4 = (y57) this.n;
                boolean z9 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message9.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList14 = updates2.updates;
                    message9.send_state = 0;
                    ArrayList arrayList15 = new ArrayList();
                    arrayList15.add(message9);
                    eaaVar4.getMessagesStorage().k1(arrayList15, false, true, false, 0, false, 0, 0L);
                    h1c h1cVar = eaaVar4.getMessagesController().h4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) h1cVar.e.f(h1c.p(message9.id, -message9.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message9;
                        h1cVar.y(-message9.dialog_id, true);
                    }
                    Utilities.d.c(new p7a(eaaVar4, updates2, message9, z9, (byte) 0));
                    return;
                }
                ij.c0(eaaVar4.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                eaaVar4.h0(message9.id, z9);
                eaaVar4.k0(y57Var4);
                return;
            case 2:
                ((vg2) this.b).b0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                return;
            case 3:
                i27 i27Var = (i27) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i17 = i27Var.k;
                ArrayList arrayList16 = i27Var.e;
                e eVar = i27Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 == null) {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            ce7.s1(i17).e3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i18 = 0;
                        while (true) {
                            if (i18 < arrayList16.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList16.get(i18)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList16.remove(i18);
                                } else {
                                    i18++;
                                }
                            }
                        }
                        b27 b27Var = i27Var.f;
                        i27 i27Var2 = b27Var.c;
                        int i19 = 0;
                        while (true) {
                            arrayList5 = i27Var2.c;
                            if (i19 < arrayList5.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i19)).user_id != tL_chatInviteImporter.user_id) {
                                    i19++;
                                }
                            } else {
                                i19 = -1;
                            }
                        }
                        if (i19 >= 0) {
                            arrayList5.remove(i19);
                            b27Var.s((!b27Var.c.B ? 1 : 0) + i19);
                            if (arrayList5.isEmpty()) {
                                b27Var.s(1);
                            }
                        }
                        i27Var.f(i27Var.t, false, true);
                        if (z10) {
                            i21 i21Var = new i21(eVar.getParentActivity(), eVar.getResourceProvider());
                            de0 de0Var = i21Var.a;
                            de0Var.setRoundRadius(gl.M(15.0f));
                            de0Var.g(user, new rb0(0, user));
                            String k = cec.k(user, true);
                            if (i27Var.a) {
                                a0 = sc6.a0("HasBeenAddedToChannel", null, 2131749110, k);
                            } else {
                                a0 = sc6.a0("HasBeenAddedToGroup", null, 2131749109, k);
                            }
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new qac(gl.o()), indexOf, k.length() + indexOf, 18);
                            i21Var.b.setText(spannableStringBuilder);
                            if (arrayList16.isEmpty()) {
                                w21.g(eVar, i21Var, 2750).j();
                            } else {
                                w21.f(i27Var.h, i21Var, 2750).j();
                            }
                        }
                        r6 u = eVar.getActionBar().u();
                        if (TextUtils.isEmpty(i27Var.t) && i27Var.l) {
                            r7 j2 = u.j(0);
                            if (arrayList16.isEmpty()) {
                                i6 = 8;
                            } else {
                                i6 = 0;
                            }
                            j2.setVisibility(i6);
                            return;
                        }
                        return;
                    }
                    ij.c0(i17, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                    return;
                }
                return;
            case 4:
                ArrayList arrayList17 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                cv1 cv1Var = (cv1) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.f;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList17.add(new rp6(0, ((File) this.b).getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.q0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.q0().o1(arrayList17, 0, 11, false, new Object(), cv1Var);
                PhotoViewer q0 = PhotoViewer.q0();
                if (z11) {
                    document = document2;
                } else {
                    document = null;
                }
                q0.U(document2, document, false, null);
                ax2 e = ax2.e();
                if (z11) {
                    tL_messages_stickerSet = tL_messages_stickerSet2;
                }
                e.T = tL_messages_stickerSet;
                return;
            default:
                ((gac) this.b).y0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                return;
        }
    }

    public o8a(i27 i27Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = i27Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public o8a(eaa eaaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = eaaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public o8a(eaa eaaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, y57 y57Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = eaaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = y57Var;
        this.e = z;
        this.f = tLObject2;
    }

    public o8a(gac gacVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = gacVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public o8a(File file, ArrayList arrayList, e eVar, cv1 cv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = cv1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
