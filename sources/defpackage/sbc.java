package defpackage;

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.function.Consumer;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_deleteTopicHistory;
import org.telegram.tlgen.TLMethod_messages_editForumTopic;
import org.telegram.tlgen.TLMethod_messages_getForumTopicsByID;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getSavedDialogsByID;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_reorderPinnedForumTopics;
import org.telegram.tlgen.TLMethod_messages_updatePinnedForumTopic;
import org.telegram.ui.ActionBar.e;
public final class sbc extends zg0 {
    public static final int[] w = new int[5];
    public kp6 a;
    public kp6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public kp6 e;
    public kp6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public kp6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
        long j2 = -j;
        tLMethod_messages_editForumTopic.peer = getMessagesController().l1(j2);
        tLMethod_messages_editForumTopic.topic_id = i;
        tLMethod_messages_editForumTopic.flags |= 4;
        tLMethod_messages_editForumTopic.closed = z;
        kp6 kp6Var = (kp6) this.b.f(j);
        if (kp6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) kp6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().l2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_editForumTopic, new Object());
    }

    public final void B(int i, long j, boolean z) {
        TLMethod_messages_editForumTopic tLMethod_messages_editForumTopic = new TLMethod_messages_editForumTopic();
        long j2 = -j;
        tLMethod_messages_editForumTopic.peer = getMessagesController().l1(j2);
        tLMethod_messages_editForumTopic.topic_id = i;
        tLMethod_messages_editForumTopic.flags = 8;
        tLMethod_messages_editForumTopic.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = tLMethod_messages_editForumTopic.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().l2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_editForumTopic, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g != null) {
            if (z) {
                i += g.unread_poll_votes_count;
                g.unread_poll_votes_count = i;
                if (i < 0) {
                    i = 0;
                    g.unread_poll_votes_count = 0;
                }
            } else {
                g.unread_poll_votes_count = i;
            }
            z(j3, true);
            return i;
        }
        return -1;
    }

    public final int D(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g != null) {
            if (z) {
                i += g.unread_reactions_count;
                g.unread_reactions_count = i;
                if (i < 0) {
                    i = 0;
                    g.unread_reactions_count = 0;
                }
            } else {
                g.unread_reactions_count = i;
            }
            z(j3, true);
            return i;
        }
        return -1;
    }

    public final void E(long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        long j2 = -j;
        TLRPC.TL_forumTopic g = g(j2, tL_forumTopic.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = tL_forumTopic.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = tL_forumTopic.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = tL_forumTopic.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = tL_forumTopic.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = tL_forumTopic.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        bm.g3(new ibc(this, j, arrayList, bf2.p0(getMessagesController().M0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        boolean z2;
        if (arrayList != null) {
            ArrayList m = m(j);
            boolean z3 = true;
            if (m != null) {
                boolean z4 = false;
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(tL_forumTopic.id));
                        if (indexOf >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (tL_forumTopic.pinned != z2 || (z2 && tL_forumTopic.pinnedOrder != indexOf)) {
                            tL_forumTopic.pinned = z2;
                            tL_forumTopic.pinnedOrder = indexOf;
                            getMessagesStorage().l2(j, tL_forumTopic, 4);
                            z4 = true;
                        }
                    }
                }
                z3 = z4;
            }
            if (z && z3) {
                bm.g3(new hbc(this, (byte) 0));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        bm.g3(new hbc(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        TLMethod_messages_deleteTopicHistory tLMethod_messages_deleteTopicHistory = new TLMethod_messages_deleteTopicHistory();
        long j2 = -j;
        tLMethod_messages_deleteTopicHistory.peer = getMessagesController().l1(j2);
        tLMethod_messages_deleteTopicHistory.top_msg_id = i;
        if (i2 == 0) {
            en7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new il7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_deleteTopicHistory, new nbc(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        kp6 kp6Var = (kp6) this.b.f(j);
        if (kp6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) kp6Var.f(intValue);
                kp6Var.l(intValue);
                if (tL_forumTopic != null) {
                    this.e.l(q(tL_forumTopic.top_message, j));
                    arrayList2.remove(tL_forumTopic);
                }
            }
            z(j, true);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d(((Integer) arrayList.get(i2)).intValue(), 0, j);
        }
    }

    public final boolean f(long j) {
        if (this.d.get(j, 0) != 1) {
            return false;
        }
        return true;
    }

    public final TLRPC.TL_forumTopic g(long j, long j2) {
        kp6 kp6Var = (kp6) this.b.f(j);
        if (kp6Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) kp6Var.f(j2);
            if (tL_forumTopic == null && getMessagesController().C2(-j)) {
                int i = ps4.a;
                return (TLRPC.TL_forumTopic) kp6Var.f((int) (j2 ^ (j2 >>> 32)));
            }
            return tL_forumTopic;
        }
        return null;
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
        }
        return arrayList;
    }

    public final void i(long j) {
        int i;
        int i2;
        ArrayList arrayList = (ArrayList) this.a.f(j);
        int[] iArr = w;
        Arrays.fill(iArr, 0);
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i3);
                int i4 = iArr[0];
                int i5 = 1;
                if (tL_forumTopic.unread_count > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                iArr[0] = i4 + i;
                int i6 = iArr[1];
                if (tL_forumTopic.unread_mentions_count > 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                iArr[1] = i6 + i2;
                int i7 = iArr[2];
                if (tL_forumTopic.unread_reactions_count <= 0) {
                    i5 = 0;
                }
                iArr[2] = i7 + i5;
                if (!getMessagesController().r2(-j, tL_forumTopic.id, null)) {
                    iArr[3] = iArr[3] + tL_forumTopic.unread_count;
                }
                iArr[4] = iArr[4] + tL_forumTopic.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(TLRPC.Chat chat, fc7 fc7Var, TextPaint textPaint) {
        return k(chat, fc7Var, textPaint, null);
    }

    public final CharSequence k(TLRPC.Chat chat, fc7 fc7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = fc7Var.k.reply_to;
        if (messageReplyHeader != null) {
            int i = messageReplyHeader.reply_to_top_id;
            if (i == 0) {
                i = messageReplyHeader.reply_to_msg_id;
            }
            if (i != 0 && (g = g(chat.id, i)) != null) {
                return ps4.j(g, textPaint, drawableArr);
            }
            return null;
        }
        return null;
    }

    public final void l(long j, long j2) {
        TLMethod_messages_getReplies tLMethod_messages_getReplies;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g != null && g.totalMessagesCount == 0) {
            if (getMessagesController().C2(j)) {
                TLMethod_messages_getSavedHistory tLMethod_messages_getSavedHistory = new TLMethod_messages_getSavedHistory();
                tLMethod_messages_getSavedHistory.peer = getMessagesController().l1(j2);
                tLMethod_messages_getSavedHistory.parent_peer = getMessagesController().l1(j);
                tLMethod_messages_getSavedHistory.limit = 1;
                tLMethod_messages_getReplies = tLMethod_messages_getSavedHistory;
            } else {
                TLMethod_messages_getReplies tLMethod_messages_getReplies2 = new TLMethod_messages_getReplies();
                tLMethod_messages_getReplies2.peer = getMessagesController().l1(j);
                tLMethod_messages_getReplies2.msg_id = (int) j2;
                tLMethod_messages_getReplies2.limit = 1;
                tLMethod_messages_getReplies = tLMethod_messages_getReplies2;
            }
            getConnectionsManager().sendRequest(tLMethod_messages_getReplies, new yw6(this, g, j, j2, (byte) 3));
        }
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final w40 w40Var) {
        en7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new bh2(messagesStorage, -j, new Consumer() {
            @Override
            public final void accept(Object obj) {
                sbc sbcVar = sbc.this;
                sbcVar.getClass();
                bm.g3(new e05(sbcVar, j, (ArrayList) obj, j2, w40Var));
            }

            public final Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    public final void o(final int r18, final long r19, final boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbc.o(int, long, boolean):void");
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        kp6 kp6Var = this.a;
        kp6 kp6Var2 = this.b;
        long j2 = -j;
        kp6 kp6Var3 = (kp6) kp6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (kp6Var3 == null) {
            kp6Var3 = new kp6();
            kp6Var2.k(j2, kp6Var3);
        }
        ArrayList arrayList = (ArrayList) kp6Var.f(j2);
        if (arrayList == null) {
            arrayList = ho4.s(kp6Var, j2);
        }
        kp6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().G1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, TL_update.TL_updateEditForumTopic tL_updateEditForumTopic) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = tL_updateEditForumTopic.topic_id;
        int i2 = tL_updateEditForumTopic.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = tL_updateEditForumTopic.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = tL_updateEditForumTopic.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = tL_updateEditForumTopic.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = tL_updateEditForumTopic.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, tL_forumTopic, i);
        getMessagesStorage().l2(j, tL_forumTopic, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(dn7.a(-j, j2));
        bm.g3(new ijb(this, arrayList, (byte) 23));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        TLMethod_messages_updatePinnedForumTopic tLMethod_messages_updatePinnedForumTopic = new TLMethod_messages_updatePinnedForumTopic();
        tLMethod_messages_updatePinnedForumTopic.peer = getMessagesController().l1(-j);
        tLMethod_messages_updatePinnedForumTopic.topic_id = i;
        tLMethod_messages_updatePinnedForumTopic.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_updatePinnedForumTopic, new ku0(this, eVar, j, h, (byte) 8));
    }

    public final void v(long r24, java.util.ArrayList r26, defpackage.kp6 r27, boolean r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sbc.v(long, java.util.ArrayList, kp6, boolean, int, int):void");
    }

    public final void w(long j, ArrayList arrayList, w40 w40Var) {
        TLMethod_messages_getForumTopicsByID tLMethod_messages_getForumTopicsByID;
        long j2 = -j;
        boolean C2 = getMessagesController().C2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (C2) {
            TLMethod_messages_getSavedDialogsByID tLMethod_messages_getSavedDialogsByID = new TLMethod_messages_getSavedDialogsByID();
            while (i < arrayList.size()) {
                long n = qi3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                tLMethod_messages_getSavedDialogsByID.ids.add(getMessagesController().l1(n));
                i++;
            }
            tLMethod_messages_getSavedDialogsByID.parent_peer = getMessagesController().l1(j2);
            tLMethod_messages_getForumTopicsByID = tLMethod_messages_getSavedDialogsByID;
        } else {
            TLMethod_messages_getForumTopicsByID tLMethod_messages_getForumTopicsByID2 = new TLMethod_messages_getForumTopicsByID();
            while (i < arrayList.size()) {
                i = ho4.g(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, tLMethod_messages_getForumTopicsByID2.topics);
            }
            tLMethod_messages_getForumTopicsByID2.peer = getMessagesController().l1(j2);
            tLMethod_messages_getForumTopicsByID = tLMethod_messages_getForumTopicsByID2;
        }
        getConnectionsManager().sendRequest(tLMethod_messages_getForumTopicsByID, new wt0(this, C2, j, hashSet, w40Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        TLMethod_messages_reorderPinnedForumTopics tLMethod_messages_reorderPinnedForumTopics = new TLMethod_messages_reorderPinnedForumTopics();
        tLMethod_messages_reorderPinnedForumTopics.peer = getMessagesController().l1(-j);
        tLMethod_messages_reorderPinnedForumTopics.order.addAll(arrayList);
        tLMethod_messages_reorderPinnedForumTopics.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_reorderPinnedForumTopics, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        ?? obj = new Object();
        obj.a = i;
        obj.b = i2;
        obj.c = j2;
        this.s.k(j, obj);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new jla((byte) 19));
            }
            if (z) {
                getNotificationCenter().k(xw7.y5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
