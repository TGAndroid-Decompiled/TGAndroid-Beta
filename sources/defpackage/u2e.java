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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u2e extends ii0 {
    public static final int[] w = new int[5];
    public fv6 a;
    public fv6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public fv6 e;
    public fv6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public fv6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.topic_id = i;
        tLMethod.flags |= 4;
        tLMethod.closed = z;
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().m2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new Object());
    }

    public final void B(int i, long j, boolean z) {
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.topic_id = i;
        tLMethod.flags = 8;
        tLMethod.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = tLMethod.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().m2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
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
        an.h3(new k2e(this, j, arrayList, yg2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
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
                            getMessagesStorage().m2(j, tL_forumTopic, 4);
                            z4 = true;
                        }
                    }
                }
                z3 = z4;
            }
            if (z && z3) {
                an.h3(new j2e(this, (byte) 0));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        an.h3(new j2e(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.top_msg_id = i;
        if (i2 == 0) {
            at7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new er7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new p2e(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(intValue);
                fv6Var.l(intValue);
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
        fv6 fv6Var = (fv6) this.b.f(j);
        if (fv6Var != null) {
            TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) fv6Var.f(j2);
            if (tL_forumTopic == null && getMessagesController().F2(-j)) {
                int i = jx4.a;
                return (TLRPC.TL_forumTopic) fv6Var.f((int) (j2 ^ (j2 >>> 32)));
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
                if (!getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                    iArr[3] = iArr[3] + tL_forumTopic.unread_count;
                }
                iArr[4] = iArr[4] + tL_forumTopic.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(TLRPC.Chat chat, vh7 vh7Var, TextPaint textPaint) {
        return k(chat, vh7Var, textPaint, null);
    }

    public final CharSequence k(TLRPC.Chat chat, vh7 vh7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = vh7Var.k.reply_to;
        if (messageReplyHeader != null) {
            int i = messageReplyHeader.reply_to_top_id;
            if (i == 0) {
                i = messageReplyHeader.reply_to_msg_id;
            }
            if (i != 0 && (g = g(chat.id, i)) != null) {
                return jx4.j(g, textPaint, drawableArr);
            }
            return null;
        }
        return null;
    }

    public final void l(long j, long j2) {
        TLMethod<?> tLMethod;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g != null && g.totalMessagesCount == 0) {
            if (getMessagesController().F2(j)) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.peer = getMessagesController().n1(j2);
                tLMethod2.parent_peer = getMessagesController().n1(j);
                tLMethod2.limit = 1;
                tLMethod = tLMethod2;
            } else {
                ?? tLMethod3 = new TLMethod();
                tLMethod3.peer = getMessagesController().n1(j);
                tLMethod3.msg_id = (int) j2;
                tLMethod3.limit = 1;
                tLMethod = tLMethod3;
            }
            getConnectionsManager().sendRequest(tLMethod, new u27(this, g, j, j2, (byte) 3));
        }
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final e60 e60Var) {
        at7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new zi2(messagesStorage, -j, new Consumer() {
            @Override
            public final void accept(Object obj) {
                u2e u2eVar = u2e.this;
                u2eVar.getClass();
                an.h3(new a55(u2eVar, j, (ArrayList) obj, j2, e60Var));
            }

            public final Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    public final void o(final int r18, final long r19, final boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2e.o(int, long, boolean):void");
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        fv6 fv6Var = this.a;
        fv6 fv6Var2 = this.b;
        long j2 = -j;
        fv6 fv6Var3 = (fv6) fv6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (fv6Var3 == null) {
            fv6Var3 = new fv6();
            fv6Var2.k(j2, fv6Var3);
        }
        ArrayList arrayList = (ArrayList) fv6Var.f(j2);
        if (arrayList == null) {
            arrayList = qz6.r(fv6Var, j2);
        }
        fv6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().H1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, ubc ubcVar) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = ubcVar.topic_id;
        int i2 = ubcVar.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = ubcVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = ubcVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = ubcVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = ubcVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, tL_forumTopic, i);
        getMessagesStorage().m2(j, tL_forumTopic, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(zs7.a(-j, j2));
        an.h3(new rud(this, arrayList, (byte) 5));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.peer = getMessagesController().n1(-j);
        tLMethod.topic_id = i;
        tLMethod.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wv0(this, eVar, j, h, (byte) 8));
    }

    public final void v(long r24, java.util.ArrayList r26, defpackage.fv6 r27, boolean r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2e.v(long, java.util.ArrayList, fv6, boolean, int, int):void");
    }

    public final void w(long j, ArrayList arrayList, e60 e60Var) {
        r6d r6dVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            y7d y7dVar = new y7d();
            while (i < arrayList.size()) {
                long n = dm3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                y7dVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            y7dVar.parent_peer = getMessagesController().n1(j2);
            r6dVar = y7dVar;
        } else {
            r6d r6dVar2 = new r6d();
            while (i < arrayList.size()) {
                i = qz6.f(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, r6dVar2.topics);
            }
            r6dVar2.peer = getMessagesController().n1(j2);
            r6dVar = r6dVar2;
        }
        getConnectionsManager().sendRequest(r6dVar, new jv0(this, F2, j, hashSet, e60Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        ?? tLMethod = new TLMethod();
        tLMethod.order = new ArrayList<>();
        tLMethod.peer = getMessagesController().n1(-j);
        tLMethod.order.addAll(arrayList);
        tLMethod.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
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
                Collections.sort(arrayList, new rfa((byte) 23));
            }
            if (z) {
                getNotificationCenter().k(e38.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
