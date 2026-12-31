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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class r5f extends jh0 {
    public static final int[] w = new int[5];
    public bm6 a;
    public bm6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public bm6 e;
    public bm6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public bm6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        fyb fybVar;
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.topic_id = i;
        tLMethod.flags |= 4;
        tLMethod.closed = z;
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var != null && (fybVar = (fyb) bm6Var.f(i)) != null) {
            fybVar.closed = z;
            getMessagesStorage().n2(j2, fybVar, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new r80((byte) 2));
    }

    public final void B(int i, long j, boolean z) {
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.topic_id = i;
        tLMethod.flags = 8;
        tLMethod.hidden = !z;
        fyb g = g(j, i);
        if (g != null) {
            boolean z2 = tLMethod.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().n2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        fyb g = g(j3, j2);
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
        fyb g = g(j3, j2);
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

    public final void E(long j, fyb fybVar, int i) {
        long j2 = -j;
        fyb g = g(j2, fybVar.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = fybVar.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = fybVar.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = fybVar.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = fybVar.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = fybVar.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        pm.h3(new i5f(this, j, arrayList, gd2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        boolean z2;
        if (arrayList != null) {
            ArrayList m = m(j);
            boolean z3 = true;
            if (m != null) {
                boolean z4 = false;
                for (int i = 0; i < m.size(); i++) {
                    fyb fybVar = (fyb) m.get(i);
                    if (fybVar != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(fybVar.id));
                        if (indexOf >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (fybVar.pinned != z2 || (z2 && fybVar.pinnedOrder != indexOf)) {
                            fybVar.pinned = z2;
                            fybVar.pinnedOrder = indexOf;
                            getMessagesStorage().n2(j, fybVar, 4);
                            z4 = true;
                        }
                    }
                }
                z3 = z4;
            }
            if (z && z3) {
                pm.h3(new h5f(this, (byte) 0));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        pm.h3(new h5f(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        ?? tLMethod = new TLMethod();
        long j2 = -j;
        tLMethod.peer = getMessagesController().n1(j2);
        tLMethod.top_msg_id = i;
        if (i2 == 0) {
            wi7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new zg7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new n5f(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                fyb fybVar = (fyb) bm6Var.f(intValue);
                bm6Var.l(intValue);
                if (fybVar != null) {
                    this.e.l(q(fybVar.top_message, j));
                    arrayList2.remove(fybVar);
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

    public final fyb g(long j, long j2) {
        bm6 bm6Var = (bm6) this.b.f(j);
        if (bm6Var != null) {
            fyb fybVar = (fyb) bm6Var.f(j2);
            if (fybVar == null && getMessagesController().F2(-j)) {
                int i = xq4.a;
                return (fyb) bm6Var.f((int) (j2 ^ (j2 >>> 32)));
            }
            return fybVar;
        }
        return null;
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                fyb fybVar = (fyb) m.get(i);
                if (fybVar != null && fybVar.pinned) {
                    arrayList.add(Integer.valueOf(fybVar.id));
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
                fyb fybVar = (fyb) arrayList.get(i3);
                int i4 = iArr[0];
                int i5 = 1;
                if (fybVar.unread_count > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                iArr[0] = i4 + i;
                int i6 = iArr[1];
                if (fybVar.unread_mentions_count > 0) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                iArr[1] = i6 + i2;
                int i7 = iArr[2];
                if (fybVar.unread_reactions_count <= 0) {
                    i5 = 0;
                }
                iArr[2] = i7 + i5;
                if (!getMessagesController().t2(-j, fybVar.id, null)) {
                    iArr[3] = iArr[3] + fybVar.unread_count;
                }
                iArr[4] = iArr[4] + fybVar.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(iqb iqbVar, z77 z77Var, TextPaint textPaint) {
        return k(iqbVar, z77Var, textPaint, null);
    }

    public final CharSequence k(iqb iqbVar, z77 z77Var, TextPaint textPaint, Drawable[] drawableArr) {
        fyb g;
        ihc ihcVar = z77Var.k.reply_to;
        if (ihcVar != null) {
            int i = ihcVar.reply_to_top_id;
            if (i == 0) {
                i = ihcVar.reply_to_msg_id;
            }
            if (i != 0 && (g = g(iqbVar.id, i)) != null) {
                return xq4.j(g, textPaint, drawableArr);
            }
            return null;
        }
        return null;
    }

    public final void l(long j, long j2) {
        TLMethod<?> tLMethod;
        fyb g = g(-j, j2);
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
            getConnectionsManager().sendRequest(tLMethod, new ws6(this, g, j, j2, (byte) 3));
        }
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final k50 k50Var) {
        wi7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new bf2(messagesStorage, -j, new Consumer() {
            @Override
            public final void accept(Object obj) {
                r5f r5fVar = r5f.this;
                r5fVar.getClass();
                pm.h3(new ky4(r5fVar, j, (ArrayList) obj, j2, k50Var));
            }

            public final Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    public final void o(final int r18, final long r19, final boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r5f.o(int, long, boolean):void");
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, gyb gybVar, boolean z) {
        bm6 bm6Var = this.a;
        bm6 bm6Var2 = this.b;
        long j2 = -j;
        bm6 bm6Var3 = (bm6) bm6Var2.f(j2);
        if (g(j2, gybVar.id) != null) {
            return;
        }
        if (bm6Var3 == null) {
            bm6Var3 = new bm6();
            bm6Var2.k(j2, bm6Var3);
        }
        ArrayList arrayList = (ArrayList) bm6Var.f(j2);
        if (arrayList == null) {
            arrayList = zo6.s(bm6Var, j2);
        }
        bm6Var3.k(gybVar.id, gybVar);
        arrayList.add(gybVar);
        if (z) {
            getMessagesStorage().I1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(gybVar), false);
        }
        z(j2, true);
    }

    public final void s(long j, x3d x3dVar) {
        int i;
        ?? tLObject = new TLObject();
        tLObject.id = x3dVar.topic_id;
        int i2 = x3dVar.flags;
        if ((i2 & 1) != 0) {
            tLObject.title = x3dVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tLObject.icon_emoji_id = x3dVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tLObject.closed = x3dVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tLObject.hidden = x3dVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, tLObject, i);
        getMessagesStorage().n2(j, tLObject, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(vi7.a(-j, j2));
        pm.h3(new mwe(this, arrayList, (byte) 7));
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new lu0(this, eVar, j, h, (byte) 8));
    }

    public final void v(long r24, java.util.ArrayList r26, defpackage.bm6 r27, boolean r28, int r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r5f.v(long, java.util.ArrayList, bm6, boolean, int, int):void");
    }

    public final void w(long j, ArrayList arrayList, k50 k50Var) {
        oae oaeVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            ube ubeVar = new ube();
            while (i < arrayList.size()) {
                long n = nth.n(((fyb) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                ubeVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            ubeVar.parent_peer = getMessagesController().n1(j2);
            oaeVar = ubeVar;
        } else {
            oae oaeVar2 = new oae();
            while (i < arrayList.size()) {
                i = zo6.h(((fyb) arrayList.get(i)).id, i, 1, oaeVar2.topics);
            }
            oaeVar2.peer = getMessagesController().n1(j2);
            oaeVar = oaeVar2;
        }
        getConnectionsManager().sendRequest(oaeVar, new yt0(this, F2, j, hashSet, k50Var, (byte) 5));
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
                Collections.sort(arrayList, new mx9((byte) 27));
            }
            if (z) {
                getNotificationCenter().k(ws7.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
