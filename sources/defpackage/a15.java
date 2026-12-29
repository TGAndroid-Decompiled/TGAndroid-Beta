package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class a15 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public a15(wwe wweVar, long j, ArrayList arrayList, long j2, p50 p50Var) {
        this.a = (byte) 8;
        this.d = wweVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = p50Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? kbcVar;
        int i = 0;
        switch (this.a) {
            case 0:
                h15 h15Var = (h15) this.d;
                j00 j00Var = (j00) this.e;
                long j = this.b;
                s00 s00Var = (s00) this.f;
                long j2 = this.c;
                if (!h7b.v(h15Var.currentAccount, false).e) {
                    j00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    h15Var.k(j, s00Var, j2, j00Var);
                    return;
                }
            case 1:
                wwe wweVar = (wwe) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    ifd ifdVar = (ifd) tLObject;
                    tL_forumTopic.totalMessagesCount = ifdVar.count;
                    wweVar.getMessagesStorage().n2(j3, tL_forumTopic, 16);
                    if (ifdVar.count == 0 && wweVar.getMessagesController().F2(j3)) {
                        cn7 messagesStorage = wweVar.getMessagesStorage();
                        messagesStorage.a.b(new dl7(messagesStorage, j3, j4, (byte) 2));
                        wweVar.t(-j3, j4);
                    }
                    ex7.f(wweVar.currentAccount).k(329, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                yp0 yp0Var = (yp0) this.d;
                ymc ymcVar = (ymc) this.e;
                anc ancVar = (anc) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = mp0.n(yp0Var.g2);
                int i2 = yp0Var.d2;
                int i3 = x88.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                yp0Var.k2.b(true);
                ArrayList arrayList = yp0Var.W1;
                ArrayList arrayList2 = yp0Var.Y1;
                bxb bxbVar = yp0Var.V1;
                boolean z2 = yp0Var.r2;
                boolean z3 = yp0Var.q2;
                int i4 = ymcVar.quantity;
                String str = yp0Var.p2;
                up0 up0Var = new up0(yp0Var, ancVar, j5, j6, ymcVar);
                rp0 rp0Var = new rp0(yp0Var, (byte) 6);
                mk7 w1 = mk7.w1(t9f.w0);
                ?? connectionsManager = ConnectionsManager.getInstance(t9f.w0);
                if (ymcVar instanceof zmc) {
                    kbcVar = new hbc();
                    kbcVar.only_new_subscribers = z;
                    kbcVar.winners_are_visible = z2;
                    kbcVar.prize_description = str;
                    kbcVar.until_date = n;
                    int i5 = kbcVar.flags;
                    kbcVar.flags = i5 | 6;
                    if (z3) {
                        kbcVar.flags = i5 | 22;
                    }
                    kbcVar.random_id = System.currentTimeMillis();
                    kbcVar.additional_peers = new ArrayList<>();
                    kbcVar.boost_peer = w1.n1(-bxbVar.id);
                    kbcVar.currency = "";
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        kbcVar.countries_iso2.add(((nbd) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof bxb) {
                            kbcVar.additional_peers.add(w1.n1(-((bxb) tLObject2).id));
                        }
                    }
                } else if (ymcVar instanceof anc) {
                    kbcVar = new kbc();
                    kbcVar.only_new_subscribers = z;
                    kbcVar.winners_are_visible = z2;
                    kbcVar.prize_description = str;
                    kbcVar.until_date = n;
                    int i8 = kbcVar.flags;
                    kbcVar.flags = i8 | 6;
                    if (z3) {
                        kbcVar.flags = i8 | 22;
                    }
                    kbcVar.random_id = System.currentTimeMillis();
                    kbcVar.additional_peers = new ArrayList<>();
                    kbcVar.boost_peer = w1.n1(-bxbVar.id);
                    kbcVar.currency = "";
                    kbcVar.stars = ((anc) ymcVar).stars;
                    kbcVar.users = ymcVar.quantity;
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj3 = arrayList2.get(i9);
                        i9++;
                        kbcVar.countries_iso2.add(((nbd) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof bxb) {
                            kbcVar.additional_peers.add(w1.n1(-((bxb) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.giveaway_id = ymcVar.id;
                tLMethod.peer = w1.n1(-bxbVar.id);
                tLMethod.purpose = kbcVar;
                connectionsManager.sendRequest(tLMethod, new dp0((ubf) rp0Var, w1, (ubf) up0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((h16) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((yv1) this.e).presentFragment(new j59(bundle, (ule) this.f));
                return;
            case 4:
                ag4 ag4Var = (ag4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = ag4Var.h(j9, j10, ag4Var.M);
                } catch (Throwable th) {
                    ug4.g(th, true);
                    jArr[0] = 0;
                }
                if (ag4Var.X == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((zz6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                cn7 cn7Var = (cn7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                cn7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = cn7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        countDownLatch2.countDown();
                        throw th2;
                    }
                } catch (Exception e) {
                    cn7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((cn7) this.d).Z1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                wwe wweVar2 = (wwe) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                p50 p50Var = (p50) this.f;
                wweVar2.getClass();
                if (z21.a) {
                    StringBuilder o = nu8.o(j13, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    h50.q(i, o);
                }
                wweVar2.v(j13, arrayList3, null, true, 0, -1);
                wweVar2.z(j13, true);
                if (wweVar2.g(j13, j14) != null) {
                    p50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                wweVar2.w(j13, arrayList4, p50Var);
                return;
        }
    }

    public a15(h15 h15Var, j00 j00Var, long j, s00 s00Var, long j2) {
        this.a = (byte) 0;
        this.d = h15Var;
        this.e = j00Var;
        this.b = j;
        this.f = s00Var;
        this.c = j2;
    }

    public a15(zz6 zz6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = zz6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public a15(ag4 ag4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = ag4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public a15(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public a15(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
