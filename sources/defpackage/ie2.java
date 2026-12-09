package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class ie2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public ie2(int i, long j, long j2, c8 c8Var, c8 c8Var2) {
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
                if (xi7.s1(i2).p2(j, j2, null)) {
                    c8Var.k(kh6.M0(2131743436, null), 2131232422, null);
                    i = nwb.x6;
                    c8Var2.setVisibility(8);
                } else {
                    c8Var.k(kh6.M0(2131748041, null), 2131232266, null);
                    int i3 = nwb.q7;
                    c8Var2.setVisibility(0);
                    if (xi7.s1(i2).q2(j, j2)) {
                        c8Var2.k(kh6.M0(2131744941, null), 2131232412, null);
                    } else {
                        c8Var2.k(kh6.M0(2131744939, null), 2131232413, null);
                    }
                    i = i3;
                }
                ne2.c(c8Var, i);
                return;
            case 1:
                dy6 dy6Var = (dy6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                af7 af7Var = (af7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = dy6Var.K0(j3, j4);
                    if (K0 != null) {
                        bm.f3(new he2(dy6Var, j3, j4, K0, af7Var, i4));
                    } else if (af7Var != null) {
                        bm.f3(new l66(af7Var, (byte) 25));
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 2:
                xi7 xi7Var = (xi7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = xi7Var.z0;
                wn6 wn6Var = xi7Var.e1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) wn6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                wn6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                xi7Var.l4.N(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                qx7 qx7Var = xi7Var.getNotificationsController().h0;
                qx7Var.getClass();
                if (peerNotifySettings != null) {
                    dr3 dr3Var = Utilities.e;
                    v40 v40Var = new v40(qx7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    dr3Var.b(v40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    xi7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        xi7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    xi7Var.getNotificationCenter().k(46, new Object[0]);
                }
                xi7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                xi7Var.n1.remove(Long.valueOf(j5));
                xi7Var.r1.put(j5, System.currentTimeMillis());
                xi7Var.k4(tL_messages_chatFull.users, false);
                xi7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    xi7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    xi7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                xi7Var.getNotificationCenter().k(33, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) xi7Var.T.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            xi7Var.i5(null);
                            xi7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        xi7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        ml7 messagesStorage = xi7Var.getMessagesStorage();
                        messagesStorage.a.b(new kk7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((ml7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public ie2(zg0 zg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = zg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public ie2(xi7 xi7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = xi7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
