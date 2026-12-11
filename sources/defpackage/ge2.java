package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class ge2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public ge2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
                if (li7.s1(i2).p2(j, j2, null)) {
                    c8Var.k(jh6.M0(2131743422, null), 2131232422, null);
                    i = jwb.x6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(jh6.M0(2131748033, null), 2131232266, null);
                    int i3 = jwb.q7;
                    c8Var2.setVisibility(0);
                    if (li7.s1(i2).q2(j, j2)) {
                        c8Var2.k(jh6.M0(2131744927, null), 2131232412, null);
                    } else {
                        c8Var2.k(jh6.M0(2131744925, null), 2131232413, null);
                    }
                    i = i3;
                }
                me2.c(c8Var, i);
                return;
            case 1:
                rx6 rx6Var = (rx6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                oe7 oe7Var = (oe7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = rx6Var.K0(j3, j4);
                    if (K0 != null) {
                        am.f3(new fe2(rx6Var, j3, j4, K0, oe7Var, i4));
                    } else if (oe7Var != null) {
                        am.f3(new s76(oe7Var, (byte) 23));
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 2:
                li7 li7Var = (li7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = li7Var.z0;
                vn6 vn6Var = li7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) vn6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                vn6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                li7Var.l4.N(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                dx7 dx7Var = li7Var.getNotificationsController().h0;
                dx7Var.getClass();
                if (peerNotifySettings != null) {
                    cr3 cr3Var = Utilities.e;
                    v40 v40Var = new v40(dx7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    cr3Var.b(v40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    li7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        li7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    li7Var.getNotificationCenter().k(46, new Object[0]);
                }
                li7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                li7Var.n1.remove(Long.valueOf(j5));
                li7Var.r1.put(j5, System.currentTimeMillis());
                li7Var.k4(tL_messages_chatFull.users, false);
                li7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    li7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    li7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                li7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) li7Var.T.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            li7Var.i5(null);
                            li7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        li7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        zk7 messagesStorage = li7Var.getMessagesStorage();
                        messagesStorage.a.b(new xj7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((zk7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public ge2(zg0 zg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = zg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public ge2(li7 li7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = li7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
