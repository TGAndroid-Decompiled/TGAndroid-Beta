package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class me2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public me2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
                if (ij7.s1(i2).p2(j, j2, null)) {
                    c8Var.k(fi6.M0(2131743406, null), 2131232422, null);
                    i = vxb.r6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(fi6.M0(2131748017, null), 2131232266, null);
                    int i3 = vxb.k7;
                    c8Var2.setVisibility(0);
                    if (ij7.s1(i2).q2(j, j2)) {
                        c8Var2.k(fi6.M0(2131744911, null), 2131232412, null);
                    } else {
                        c8Var2.k(fi6.M0(2131744909, null), 2131232413, null);
                    }
                    i = i3;
                }
                se2.c(c8Var, i);
                return;
            case 1:
                my6 my6Var = (my6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                lf7 lf7Var = (lf7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = my6Var.K0(j3, j4);
                    if (K0 != null) {
                        bm.f3(new le2(my6Var, j3, j4, K0, lf7Var, i4));
                    } else if (lf7Var != null) {
                        bm.f3(new d86(lf7Var, (byte) 24));
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                ij7 ij7Var = (ij7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = ij7Var.z0;
                ro6 ro6Var = ij7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) ro6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                ro6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                ij7Var.l4.N(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                ay7 ay7Var = ij7Var.getNotificationsController().h0;
                ay7Var.getClass();
                if (peerNotifySettings != null) {
                    qr3 qr3Var = Utilities.e;
                    w40 w40Var = new w40(ay7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    qr3Var.b(w40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    ij7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        ij7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ij7Var.getNotificationCenter().k(46, new Object[0]);
                }
                ij7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                ij7Var.n1.remove(Long.valueOf(j5));
                ij7Var.r1.put(j5, System.currentTimeMillis());
                ij7Var.k4(tL_messages_chatFull.users, false);
                ij7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    ij7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    ij7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                ij7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) ij7Var.T.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            ij7Var.i5(null);
                            ij7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        ij7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        wl7 messagesStorage = ij7Var.getMessagesStorage();
                        messagesStorage.a.b(new uk7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((wl7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public me2(zg0 zg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = zg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public me2(ij7 ij7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = ij7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
