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
public final class b45 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public b45(khc khcVar, long j, ArrayList arrayList, long j2, g50 g50Var) {
        this.a = (byte) 8;
        this.d = khcVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = g50Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? tL_inputStorePaymentStarsGiveaway;
        int i = 0;
        switch (this.a) {
            case 0:
                i45 i45Var = (i45) this.d;
                zz zzVar = (zz) this.e;
                long j = this.b;
                j00 j00Var = (j00) this.f;
                long j2 = this.c;
                if (!afb.v(i45Var.currentAccount, false).e) {
                    zzVar.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    i45Var.k(j, j00Var, j2, zzVar);
                    return;
                }
            case 1:
                khc khcVar = (khc) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    khcVar.getMessagesStorage().l2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && khcVar.getMessagesController().B2(j3)) {
                        sr7 messagesStorage = khcVar.getMessagesStorage();
                        messagesStorage.a.b(new xp7(messagesStorage, j3, j4, (byte) 2));
                        khcVar.s(-j3, j4);
                    }
                    v18.f(khcVar.currentAccount).k(325, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                zp0 zp0Var = (zp0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = np0.n(zp0Var.g2);
                int i2 = zp0Var.d2;
                int i3 = pd8.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                zp0Var.k2.b(true);
                ArrayList arrayList = zp0Var.W1;
                ArrayList arrayList2 = zp0Var.Y1;
                TLRPC.Chat chat = zp0Var.V1;
                boolean z2 = zp0Var.r2;
                boolean z3 = zp0Var.q2;
                int i4 = prepaidGiveaway.quantity;
                String str = zp0Var.p2;
                vp0 vp0Var = new vp0(zp0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                sp0 sp0Var = new sp0(zp0Var, (byte) 6);
                ep7 s1 = ep7.s1(ztc.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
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
                    tL_inputStorePaymentStarsGiveaway.boost_peer = s1.j1(-chat.id);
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
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject2).id));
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
                    tL_inputStorePaymentStarsGiveaway.boost_peer = s1.j1(-chat.id);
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
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(s1.j1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                } else {
                    return;
                }
                TLRPC.TL_payments_launchPrepaidGiveaway tL_payments_launchPrepaidGiveaway = new TLRPC.TL_payments_launchPrepaidGiveaway();
                tL_payments_launchPrepaidGiveaway.giveaway_id = prepaidGiveaway.id;
                tL_payments_launchPrepaidGiveaway.peer = s1.j1(-chat.id);
                tL_payments_launchPrepaidGiveaway.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(tL_payments_launchPrepaidGiveaway, new ep0((yvc) sp0Var, s1, (yvc) vp0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((y56) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((zw1) this.e).presentFragment(new za9(bundle, (f6c) this.f));
                return;
            case 4:
                ui4 ui4Var = (ui4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = ui4Var.f(j9, j10, ui4Var.M);
                } catch (Throwable th) {
                    pj4.g(th, true);
                    jArr[0] = 0;
                }
                if (ui4Var.Y == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((l47) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                sr7 sr7Var = (sr7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                sr7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = sr7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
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
                    sr7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((sr7) this.d).X1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                khc khcVar2 = (khc) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                g50 g50Var = (g50) this.f;
                khcVar2.getClass();
                if (g31.a) {
                    StringBuilder o = wz8.o(j13, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    y40.q(i, o);
                }
                khcVar2.u(j13, arrayList3, null, true, 0, -1);
                khcVar2.y(j13, true);
                if (khcVar2.f(j13, j14) != null) {
                    g50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                khcVar2.v(j13, arrayList4, g50Var);
                return;
        }
    }

    public b45(i45 i45Var, zz zzVar, long j, j00 j00Var, long j2) {
        this.a = (byte) 0;
        this.d = i45Var;
        this.e = zzVar;
        this.b = j;
        this.f = j00Var;
        this.c = j2;
    }

    public b45(l47 l47Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = l47Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public b45(ui4 ui4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = ui4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public b45(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public b45(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
