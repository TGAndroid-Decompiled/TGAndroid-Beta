package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class de2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public de2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = c8Var;
        this.f = c8Var2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j = this.b;
                long j2 = this.c;
                c8 c8Var = (c8) this.e;
                c8 c8Var2 = (c8) this.f;
                if (qh7.s1(i2).p2(j, j2, null)) {
                    c8Var.k(fg6.M0(2131743445, null), 2131232420, null);
                    i = svb.x6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(fg6.M0(2131748050, null), 2131232264, null);
                    int i3 = svb.q7;
                    c8Var2.setVisibility(0);
                    if (qh7.s1(i2).q2(j, j2)) {
                        c8Var2.k(fg6.M0(2131744950, null), 2131232410, null);
                    } else {
                        c8Var2.k(fg6.M0(2131744948, null), 2131232411, null);
                    }
                    i = i3;
                }
                je2.c(c8Var, i);
                return;
            case 1:
                yw6 yw6Var = (yw6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                vd7 vd7Var = (vd7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = yw6Var.K0(j3, j4);
                    if (K0 != null) {
                        ul.e3(new ce2(yw6Var, j3, j4, K0, vd7Var, i4));
                    } else if (vd7Var != null) {
                        ul.e3(new pa6(vd7Var, (byte) 21));
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 2:
                qh7 qh7Var = (qh7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = qh7Var.z0;
                qm6 qm6Var = qh7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) qm6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                qm6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                qh7Var.l4.N(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                lw7 lw7Var = qh7Var.getNotificationsController().h0;
                lw7Var.getClass();
                if (peerNotifySettings != null) {
                    ar3 ar3Var = Utilities.e;
                    q40 q40Var = new q40(lw7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    ar3Var.b(q40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    qh7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        qh7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    qh7Var.getNotificationCenter().k(46, new Object[0]);
                }
                qh7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                qh7Var.n1.remove(Long.valueOf(j5));
                qh7Var.r1.put(j5, System.currentTimeMillis());
                qh7Var.k4(tL_messages_chatFull.users, false);
                qh7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    qh7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    qh7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                qh7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) qh7Var.T.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            qh7Var.i5(null);
                            qh7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        qh7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        gk7 messagesStorage = qh7Var.getMessagesStorage();
                        messagesStorage.a.b(new dj7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((gk7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public de2(ug0 ug0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = ug0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public de2(qh7 qh7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = qh7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
