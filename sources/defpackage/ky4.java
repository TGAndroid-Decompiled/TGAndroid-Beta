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
public final class ky4 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ky4(r5f r5fVar, long j, ArrayList arrayList, long j2, k50 k50Var) {
        this.a = (byte) 8;
        this.d = r5fVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = k50Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? o7cVar;
        int i = 0;
        switch (this.a) {
            case 0:
                ry4 ry4Var = (ry4) this.d;
                f00 f00Var = (f00) this.e;
                long j = this.b;
                o00 o00Var = (o00) this.f;
                long j2 = this.c;
                if (!l0b.v(ry4Var.currentAccount, false).e) {
                    f00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    ry4Var.k(j, o00Var, j2, f00Var);
                    return;
                }
            case 1:
                r5f r5fVar = (r5f) this.d;
                TLObject tLObject = (TLObject) this.e;
                fyb fybVar = (fyb) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    pnd pndVar = (pnd) tLObject;
                    fybVar.totalMessagesCount = pndVar.count;
                    r5fVar.getMessagesStorage().n2(j3, fybVar, 16);
                    if (pndVar.count == 0 && r5fVar.getMessagesController().F2(j3)) {
                        wi7 messagesStorage = r5fVar.getMessagesStorage();
                        messagesStorage.a.b(new zg7(messagesStorage, j3, j4, (byte) 2));
                        r5fVar.t(-j3, j4);
                    }
                    ws7.f(r5fVar.currentAccount).k(329, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                rp0 rp0Var = (rp0) this.d;
                upc upcVar = (upc) this.e;
                wpc wpcVar = (wpc) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = fp0.n(rp0Var.g2);
                int i2 = rp0Var.d2;
                int i3 = n48.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                rp0Var.k2.b(true);
                ArrayList arrayList = rp0Var.W1;
                ArrayList arrayList2 = rp0Var.Y1;
                iqb iqbVar = rp0Var.V1;
                boolean z2 = rp0Var.r2;
                boolean z3 = rp0Var.q2;
                int i4 = upcVar.quantity;
                String str = rp0Var.p2;
                np0 np0Var = new np0(rp0Var, wpcVar, j5, j6, upcVar);
                kp0 kp0Var = new kp0(rp0Var, (byte) 6);
                gg7 w1 = gg7.w1(zhf.w0);
                ?? connectionsManager = ConnectionsManager.getInstance(zhf.w0);
                if (upcVar instanceof vpc) {
                    o7cVar = new l7c();
                    o7cVar.only_new_subscribers = z;
                    o7cVar.winners_are_visible = z2;
                    o7cVar.prize_description = str;
                    o7cVar.until_date = n;
                    int i5 = o7cVar.flags;
                    o7cVar.flags = i5 | 6;
                    if (z3) {
                        o7cVar.flags = i5 | 22;
                    }
                    o7cVar.random_id = System.currentTimeMillis();
                    o7cVar.additional_peers = new ArrayList<>();
                    o7cVar.boost_peer = w1.n1(-iqbVar.id);
                    o7cVar.currency = "";
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        o7cVar.countries_iso2.add(((qjd) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof iqb) {
                            o7cVar.additional_peers.add(w1.n1(-((iqb) tLObject2).id));
                        }
                    }
                } else if (upcVar instanceof wpc) {
                    o7cVar = new o7c();
                    o7cVar.only_new_subscribers = z;
                    o7cVar.winners_are_visible = z2;
                    o7cVar.prize_description = str;
                    o7cVar.until_date = n;
                    int i8 = o7cVar.flags;
                    o7cVar.flags = i8 | 6;
                    if (z3) {
                        o7cVar.flags = i8 | 22;
                    }
                    o7cVar.random_id = System.currentTimeMillis();
                    o7cVar.additional_peers = new ArrayList<>();
                    o7cVar.boost_peer = w1.n1(-iqbVar.id);
                    o7cVar.currency = "";
                    o7cVar.stars = ((wpc) upcVar).stars;
                    o7cVar.users = upcVar.quantity;
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj3 = arrayList2.get(i9);
                        i9++;
                        o7cVar.countries_iso2.add(((qjd) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof iqb) {
                            o7cVar.additional_peers.add(w1.n1(-((iqb) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                ?? tLMethod = new TLMethod();
                tLMethod.giveaway_id = upcVar.id;
                tLMethod.peer = w1.n1(-iqbVar.id);
                tLMethod.purpose = o7cVar;
                connectionsManager.sendRequest(tLMethod, new wo0((yjf) kp0Var, w1, (yjf) np0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((wx5) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((wu1) this.e).presentFragment(new d09(bundle, (wue) this.f));
                return;
            case 4:
                wd4 wd4Var = (wd4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = wd4Var.h(j9, j10, wd4Var.M);
                } catch (Throwable th) {
                    qe4.g(th, true);
                    jArr[0] = 0;
                }
                if (wd4Var.X == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((cw6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                wi7 wi7Var = (wi7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                wi7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = wi7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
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
                    wi7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((wi7) this.d).Z1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                r5f r5fVar2 = (r5f) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                k50 k50Var = (k50) this.f;
                r5fVar2.getClass();
                if (n21.a) {
                    StringBuilder o = qp8.o(j13, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    c50.q(i, o);
                }
                r5fVar2.v(j13, arrayList3, null, true, 0, -1);
                r5fVar2.z(j13, true);
                if (r5fVar2.g(j13, j14) != null) {
                    k50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLObject().id = (int) j14;
                r5fVar2.w(j13, arrayList4, k50Var);
                return;
        }
    }

    public ky4(ry4 ry4Var, f00 f00Var, long j, o00 o00Var, long j2) {
        this.a = (byte) 0;
        this.d = ry4Var;
        this.e = f00Var;
        this.b = j;
        this.f = o00Var;
        this.c = j2;
    }

    public ky4(cw6 cw6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = cw6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public ky4(wd4 wd4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = wd4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public ky4(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public ky4(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
