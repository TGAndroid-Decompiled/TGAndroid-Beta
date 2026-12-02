package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class ld2 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;

    public ld2(int i, long j, long j2, a8 a8Var, a8 a8Var2) {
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
                if (fg7.s1(i2).p2(j, j2, null)) {
                    a8Var.j(ue6.M0(2131743490, null), 2131232420, null);
                    i = etb.x6;
                    a8Var2.setVisibility(8);
                } else {
                    a8Var.j(ue6.M0(2131748049, null), 2131232264, null);
                    int i3 = etb.q7;
                    a8Var2.setVisibility(0);
                    if (fg7.s1(i2).q2(j, j2)) {
                        a8Var2.j(ue6.M0(2131744992, null), 2131232410, null);
                    } else {
                        a8Var2.j(ue6.M0(2131744990, null), 2131232411, null);
                    }
                    i = i3;
                }
                rd2.c(a8Var, i);
                return;
            case 1:
                nv6 nv6Var = (nv6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                mc7 mc7Var = (mc7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = nv6Var.K0(j3, j4);
                    if (K0 != null) {
                        gl.d3(new kd2(nv6Var, j3, j4, K0, mc7Var, i4));
                    } else if (mc7Var != null) {
                        gl.d3(new f96(mc7Var, (byte) 21));
                    }
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 2:
                fg7 fg7Var = (fg7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = fg7Var.x0;
                fl6 fl6Var = fg7Var.c1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) fl6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                fl6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                fg7Var.j4.M(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                eu7 eu7Var = fg7Var.getNotificationsController().h0;
                eu7Var.getClass();
                if (peerNotifySettings != null) {
                    zp3 zp3Var = Utilities.e;
                    x30 x30Var = new x30(eu7Var, j7, 0L, peerNotifySettings, (byte) 12);
                    j7 = j7;
                    zp3Var.c(x30Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    fg7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        fg7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    fg7Var.getNotificationCenter().k(44, new Object[0]);
                }
                fg7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                fg7Var.l1.remove(Long.valueOf(j5));
                fg7Var.p1.put(j5, System.currentTimeMillis());
                fg7Var.j4(tL_messages_chatFull.users, false);
                fg7Var.c4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    fg7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    fg7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                fg7Var.getNotificationCenter().k(31, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) fg7Var.R.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            fg7Var.h5(null);
                            fg7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        fg7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        vi7 messagesStorage = fg7Var.getMessagesStorage();
                        messagesStorage.a.c(new rh7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
            default:
                ((vi7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                return;
        }
    }

    public ld2(bg0 bg0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = bg0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public ld2(fg7 fg7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = fg7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
