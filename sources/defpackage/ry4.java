package defpackage;

import android.os.Bundle;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ry4 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ry4(q4c q4cVar, long j, ArrayList arrayList, long j2, l40 l40Var) {
        this.a = (byte) 9;
        this.d = q4cVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = l40Var;
    }

    @Override
    public final void run() {
        boolean z;
        ?? tL_inputStorePaymentStarsGiveaway;
        int i = 0;
        switch (this.a) {
            case 0:
                yy4 yy4Var = (yy4) this.d;
                jz jzVar = (jz) this.e;
                long j = this.b;
                sz szVar = (sz) this.f;
                long j2 = this.c;
                if (!c3b.v(yy4Var.currentAccount, false).e) {
                    jzVar.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                } else {
                    yy4Var.k(j, szVar, j2, jzVar);
                    return;
                }
            case 1:
                q4c q4cVar = (q4c) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    q4cVar.getMessagesStorage().i2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && q4cVar.getMessagesController().B2(j3)) {
                        pj7 messagesStorage = q4cVar.getMessagesStorage();
                        messagesStorage.a.b(new hi7(messagesStorage, j3, j4, (byte) 2));
                        q4cVar.s(-j3, j4);
                    }
                    es7.f(q4cVar.currentAccount).k(323, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                yo0 yo0Var = (yo0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = mo0.n(yo0Var.d2);
                int i2 = yo0Var.a2;
                int i3 = j38.w;
                if (i2 == 1) {
                    z = true;
                } else {
                    z = false;
                }
                yo0Var.h2.b(true);
                ArrayList arrayList = yo0Var.T1;
                ArrayList arrayList2 = yo0Var.V1;
                TLRPC.Chat chat = yo0Var.S1;
                boolean z2 = yo0Var.o2;
                boolean z3 = yo0Var.n2;
                int i4 = prepaidGiveaway.quantity;
                String str = yo0Var.m2;
                uo0 uo0Var = new uo0(yo0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                ro0 ro0Var = new ro0(yo0Var, (byte) 6);
                ah7 s1 = ah7.s1(ygc.t0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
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
                connectionsManager.sendRequest(tL_payments_launchPrepaidGiveaway, new do0((qic) ro0Var, s1, (qic) uo0Var, (byte) 2));
                return;
            case 3:
                long j7 = this.b;
                long j8 = this.c;
                ((dy5) this.d).v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ((cw1) this.e).presentFragment(new k09(bundle, (stb) this.f));
                return;
            case 4:
                ae4 ae4Var = (ae4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = ae4Var.f(j9, j10, ae4Var.M);
                } catch (Throwable th) {
                    ve4.g(th, true);
                    jArr[0] = 0;
                }
                if (ae4Var.Y == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                MediaController mediaController = (MediaController) this.d;
                vr6 vr6Var = (vr6) this.e;
                long j11 = this.b;
                long j12 = this.c;
                cp1 cp1Var = (cp1) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (MediaController.cropOpusFile(mediaController.k1.getAbsolutePath(), vr6Var.getAbsolutePath(), j11, j12)) {
                    File file = mediaController.k1;
                    if (file != null) {
                        file.delete();
                    }
                    mediaController.k1 = vr6Var;
                    mediaController.l1 = j12 - j11;
                    pl.e3(cp1Var);
                    return;
                }
                return;
            case 6:
                ((iw6) this.d).getNotificationCenter().k(74, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 7:
                pj7 pj7Var = (pj7) this.d;
                long j13 = this.b;
                long j14 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                pj7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = pj7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j13 + " AND mid = " + j14 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Exception e) {
                        pj7Var.p(e, true);
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                    countDownLatch2.countDown();
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    countDownLatch2.countDown();
                    throw th2;
                }
            case 8:
                ((pj7) this.d).V1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                q4c q4cVar2 = (q4c) this.d;
                long j15 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j16 = this.c;
                l40 l40Var = (l40) this.f;
                q4cVar2.getClass();
                if (e21.a) {
                    StringBuilder o = op8.o(j15, "loaded from cache ", " topics_count=");
                    if (arrayList3 != null) {
                        i = arrayList3.size();
                    }
                    a10.q(i, o);
                }
                q4cVar2.u(j15, arrayList3, null, true, 0, -1);
                q4cVar2.y(j15, true);
                if (q4cVar2.f(j15, j16) != null) {
                    l40Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j16;
                q4cVar2.v(j15, arrayList4, l40Var);
                return;
        }
    }

    public ry4(iw6 iw6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 6;
        this.d = iw6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public ry4(yy4 yy4Var, jz jzVar, long j, sz szVar, long j2) {
        this.a = (byte) 0;
        this.d = yy4Var;
        this.e = jzVar;
        this.b = j;
        this.f = szVar;
        this.c = j2;
    }

    public ry4(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public ry4(Object obj, Serializable serializable, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = serializable;
        this.b = j;
        this.c = j2;
        this.f = obj2;
    }

    public ry4(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
