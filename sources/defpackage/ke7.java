package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ke7 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;

    public ke7(g36 g36Var, long j, boolean z, v0e v0eVar) {
        this.a = (byte) 2;
        this.d = g36Var;
        this.c = j;
        this.b = z;
        this.e = v0eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList arrayList;
        ibc ibcVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj2;
                tub tubVar = (tub) obj;
                k6d k6dVar = (k6d) tLObject;
                if (k6dVar != null) {
                    TLRPC.ChannelParticipant channelParticipant = k6dVar.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (tubVar.megagroup) {
                            xl7 messagesStorage = gj7Var.getMessagesStorage();
                            long j = tubVar.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new uj7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                                return;
                            }
                        }
                        nm.h3(new d77(gj7Var, k6dVar, (byte) 10));
                        gj7Var.getMessagesStorage().r1(k6dVar.users, k6dVar.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(gj7Var.getConnectionsManager().getCurrentTime() - k6dVar.participant.date) < 86400) {
                            xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new uj7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tL_messageService.flags = 256;
                                int i = gj7Var.getUserConfig().i();
                                tL_messageService.id = i;
                                tL_messageService.local_id = i;
                                tL_messageService.date = k6dVar.participant.date;
                                ?? tLObject2 = new TLObject();
                                tL_messageService.from_id = tLObject2;
                                tLObject2.user_id = k6dVar.participant.inviter_id;
                                ?? tLObject3 = new TLObject();
                                tL_messageService.peer_id = tLObject3;
                                tLObject3.channel_id = j2;
                                tL_messageService.media_unread = true;
                                tL_messageService.unread = true;
                                tL_messageService.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == gj7Var.getUserConfig().e()) {
                                    ibcVar = new ibc();
                                    tL_messageService.action = ibcVar;
                                } else {
                                    ibcVar = new ibc();
                                    tL_messageService.action = ibcVar;
                                }
                                ibcVar.users.add(Long.valueOf(gj7Var.getUserConfig().e()));
                                tL_messageService.dialog_id = -j2;
                                gj7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < k6dVar.users.size(); i2++) {
                                    qzc qzcVar = k6dVar.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(qzcVar.id), qzcVar);
                                }
                                arrayList2.add(tL_messageService);
                                arrayList.add(new xa7(gj7Var.currentAccount, (TLRPC.Message) tL_messageService, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (tL_messageService.from_id.user_id != gj7Var.getUserConfig().e()) {
                                    gj7Var.getMessagesStorage().a.b(new pd7(gj7Var, arrayList, (byte) 1));
                                }
                                gj7Var.getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                xl7 messagesStorage3 = gj7Var.getMessagesStorage();
                                messagesStorage3.a.b(new xj7(messagesStorage3, k6dVar.participant.inviter_id, j2, (byte) 1));
                                nm.h3(new kg7(gj7Var, j2, arrayList3, k6dVar, (byte) 15));
                                return;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        xl7 messagesStorage32 = gj7Var.getMessagesStorage();
                        messagesStorage32.a.b(new xj7(messagesStorage32, k6dVar.participant.inviter_id, j2, (byte) 1));
                        nm.h3(new kg7(gj7Var, j2, arrayList32, k6dVar, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ru0 ru0Var = (ru0) obj2;
                ru0Var.getClass();
                nm.h3(new mu0(ru0Var, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                return;
            case 2:
                g36 g36Var = (g36) obj2;
                v0e v0eVar = (v0e) obj;
                if (tLObject instanceof sad) {
                    gj7.w1(g36Var.a).f4(((sad) tLObject).updates, false);
                } else if (tLObject instanceof tad) {
                    nm.h3(new b36(g36Var, (tad) tLObject, this.c, (byte) 0));
                }
                nm.h3(new di(g36Var, tL_error, this.b, v0eVar, (byte) 22));
                return;
            case 3:
                nm.h3(new mu0((zc6) obj2, tLObject, this.c, (String) obj, this.b, tL_error));
                return;
            default:
                gj7 gj7Var2 = (gj7) obj2;
                qzc qzcVar2 = (qzc) obj;
                if (tL_error == null) {
                    if (tLObject instanceof ezc) {
                        gj7Var2.f4((ezc) tLObject, false);
                    }
                    if (z && !n6f.D(qzcVar2)) {
                        nm.i3(new fh7(gj7Var2, this.c, (byte) 10), 1000L);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ke7(byte b, long j, uv7 uv7Var, Object obj, boolean z) {
        this.a = b;
        this.d = uv7Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public ke7(zc6 zc6Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = zc6Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public ke7(gj7 gj7Var, boolean z, qzc qzcVar, long j) {
        this.a = (byte) 4;
        this.d = gj7Var;
        this.b = z;
        this.e = qzcVar;
        this.c = j;
    }
}
