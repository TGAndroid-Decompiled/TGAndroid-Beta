package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_payments_launchPrepaidGiveaway;
public final class f55 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public f55(qjc qjcVar, long j, ArrayList arrayList, long j2, g60 g60Var) {
        this.a = (byte) 8;
        this.d = qjcVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = g60Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? tL_inputStorePaymentStarsGiveaway;
        int i = 0;
        switch (this.a) {
            case 0:
                m55 m55Var = (m55) this.d;
                a10 a10Var = (a10) this.e;
                long j = this.b;
                j10 j10Var = (j10) this.f;
                long j2 = this.c;
                if (!ygb.v(m55Var.currentAccount, false).e) {
                    a10Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    m55Var.k(j, j10Var, j2, a10Var);
                    return;
                }
            case 1:
                qjc qjcVar = (qjc) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    qjcVar.getMessagesStorage().l2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && qjcVar.getMessagesController().E2(j3)) {
                        et7 messagesStorage = qjcVar.getMessagesStorage();
                        messagesStorage.a.b(new jr7(messagesStorage, j3, j4, (byte) 2));
                        qjcVar.t(-j3, j4);
                    }
                    j38.f(qjcVar.currentAccount).k(329, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                zq0 zq0Var = (zq0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = nq0.n(zq0Var.g2);
                int i2 = zq0Var.d2;
                int i3 = ef8.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zq0Var.k2.b(true);
                ArrayList arrayList = zq0Var.W1;
                ArrayList arrayList2 = zq0Var.Y1;
                TLRPC.Chat chat = zq0Var.V1;
                boolean z2 = zq0Var.r2;
                boolean z3 = zq0Var.q2;
                int i4 = prepaidGiveaway.quantity;
                String str = zq0Var.p2;
                vq0 vq0Var = new vq0(zq0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                sq0 sq0Var = new sq0(zq0Var, (byte) 6);
                pq7 v1 = pq7.v1(hwc.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i5 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i5 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i5 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = v1.m1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList.get(i7);
                        i7++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(v1.m1(-((TLRPC.Chat) tLObject2).id));
                        }
                    }
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i8 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i8 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i8 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = v1.m1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    tL_inputStorePaymentStarsGiveaway.stars = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
                    tL_inputStorePaymentStarsGiveaway.users = prepaidGiveaway.quantity;
                    int size3 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj3 = arrayList2.get(i9);
                        i9++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj4 = arrayList.get(i10);
                        i10++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(v1.m1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                TLMethod_payments_launchPrepaidGiveaway tLMethod_payments_launchPrepaidGiveaway = new TLMethod_payments_launchPrepaidGiveaway();
                tLMethod_payments_launchPrepaidGiveaway.giveaway_id = prepaidGiveaway.id;
                tLMethod_payments_launchPrepaidGiveaway.peer = v1.m1(-chat.id);
                tLMethod_payments_launchPrepaidGiveaway.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(tLMethod_payments_launchPrepaidGiveaway, new eq0((kyc) sq0Var, v1, (kyc) vq0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((g76) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((yx1) this.e).presentFragment(new rc9(bundle, (h8c) this.f));
                return;
            case 4:
                yj4 yj4Var = (yj4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = yj4Var.f(j9, j10, yj4Var.N);
                } catch (Throwable th) {
                    tk4.g(th, true);
                    jArr[0] = 0;
                }
                if (yj4Var.Z == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((x57) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                et7 et7Var = (et7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                et7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = et7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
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
                    et7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((et7) this.d).X1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                qjc qjcVar2 = (qjc) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                g60 g60Var = (g60) this.f;
                qjcVar2.getClass();
                if (g41.a) {
                    StringBuilder o = j19.o(j13, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    y50.q(i, o);
                }
                qjcVar2.v(j13, arrayList3, null, true, 0, -1);
                qjcVar2.z(j13, true);
                if (qjcVar2.g(j13, j14) != null) {
                    g60Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                qjcVar2.w(j13, arrayList4, g60Var);
                return;
        }
    }

    public f55(m55 m55Var, a10 a10Var, long j, j10 j10Var, long j2) {
        this.a = (byte) 0;
        this.d = m55Var;
        this.e = a10Var;
        this.b = j;
        this.f = j10Var;
        this.c = j2;
    }

    public f55(x57 x57Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = x57Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public f55(yj4 yj4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = yj4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public f55(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public f55(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
