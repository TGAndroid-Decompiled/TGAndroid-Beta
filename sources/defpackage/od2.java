package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class od2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public od2(int i, long j, long j2, a8 a8Var, a8 a8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = a8Var;
        this.f = a8Var2;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j = this.b;
                long j2 = this.c;
                a8 a8Var = (a8) this.e;
                a8 a8Var2 = (a8) this.f;
                if (ye7.t1(i2).q2(j, j2, null)) {
                    a8Var.j(nd6.M0(2131743471, null), 2131232418, null);
                    i = brb.x6;
                    a8Var2.setVisibility(8);
                } else {
                    a8Var.j(nd6.M0(2131748028, null), 2131232262, null);
                    int i3 = brb.q7;
                    a8Var2.setVisibility(0);
                    if (ye7.t1(i2).r2(j, j2)) {
                        a8Var2.j(nd6.M0(2131744973, null), 2131232408, null);
                    } else {
                        a8Var2.j(nd6.M0(2131744971, null), 2131232409, null);
                    }
                    i = i3;
                }
                ud2.c(a8Var, i);
                return;
            case 1:
                iu6 iu6Var = (iu6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                fb7 fb7Var = (fb7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = iu6Var.K0(j3, j4);
                    if (K0 != null) {
                        hm.c3(new nd2(iu6Var, j3, j4, K0, fb7Var, i4));
                    } else if (fb7Var != null) {
                        hm.c3(new z76(fb7Var, (byte) 21));
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 2:
                ye7 ye7Var = (ye7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = ye7Var.x0;
                zj6 zj6Var = ye7Var.c1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) zj6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                zj6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                ye7Var.j4.M(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                cs7 cs7Var = ye7Var.getNotificationsController().h0;
                cs7Var.getClass();
                if (peerNotifySettings != null) {
                    aq3 aq3Var = Utilities.e;
                    n40 n40Var = new n40(cs7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    aq3Var.c(n40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    ye7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        ye7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    ye7Var.getNotificationCenter().k(44, new Object[0]);
                }
                ye7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                ye7Var.l1.remove(Long.valueOf(j5));
                ye7Var.p1.put(j5, System.currentTimeMillis());
                ye7Var.k4(tL_messages_chatFull.users, false);
                ye7Var.d4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    ye7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    ye7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                ye7Var.getNotificationCenter().k(31, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) ye7Var.R.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            ye7Var.i5(null);
                            ye7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        ye7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        nh7 messagesStorage = ye7Var.getMessagesStorage();
                        messagesStorage.a.c(new kg7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((nh7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public od2(rg0 rg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = rg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public od2(ye7 ye7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = ye7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
