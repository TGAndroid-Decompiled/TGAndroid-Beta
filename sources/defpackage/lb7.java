package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lb7 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;

    public lb7(wz5 wz5Var, long j, boolean z, tce tceVar) {
        this.a = (byte) 2;
        this.d = wz5Var;
        this.c = j;
        this.b = z;
        this.e = tceVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        ArrayList arrayList;
        gac gacVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj2;
                iqb iqbVar = (iqb) obj;
                ghd ghdVar = (ghd) tLObject;
                if (ghdVar != null) {
                    TLRPC.ChannelParticipant channelParticipant = ghdVar.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (iqbVar.megagroup) {
                            wi7 messagesStorage = gg7Var.getMessagesStorage();
                            long j = iqbVar.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new vg7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                                return;
                            }
                        }
                        pm.h3(new a27(gg7Var, ghdVar, (byte) 19));
                        gg7Var.getMessagesStorage().s1(ghdVar.users, ghdVar.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(gg7Var.getConnectionsManager().getCurrentTime() - ghdVar.participant.date) < 86400) {
                            wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new vg7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                fac facVar = new fac();
                                facVar.flags = 256;
                                int i = gg7Var.getUserConfig().i();
                                facVar.id = i;
                                facVar.local_id = i;
                                facVar.date = ghdVar.participant.date;
                                ?? tLObject2 = new TLObject();
                                facVar.from_id = tLObject2;
                                tLObject2.user_id = ghdVar.participant.inviter_id;
                                ?? tLObject3 = new TLObject();
                                facVar.peer_id = tLObject3;
                                tLObject3.channel_id = j2;
                                facVar.media_unread = true;
                                facVar.unread = true;
                                facVar.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == gg7Var.getUserConfig().e()) {
                                    gacVar = new gac();
                                    facVar.action = gacVar;
                                } else {
                                    gacVar = new gac();
                                    facVar.action = gacVar;
                                }
                                gacVar.users.add(Long.valueOf(gg7Var.getUserConfig().e()));
                                facVar.dialog_id = -j2;
                                gg7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < ghdVar.users.size(); i2++) {
                                    s8d s8dVar = ghdVar.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(s8dVar.id), s8dVar);
                                }
                                arrayList2.add(facVar);
                                arrayList.add(new z77(gg7Var.currentAccount, facVar, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (facVar.from_id.user_id != gg7Var.getUserConfig().e()) {
                                    gg7Var.getMessagesStorage().a.b(new ta7(gg7Var, arrayList, (byte) 2));
                                }
                                gg7Var.getMessagesStorage().p1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                wi7 messagesStorage3 = gg7Var.getMessagesStorage();
                                messagesStorage3.a.b(new zg7(messagesStorage3, ghdVar.participant.inviter_id, j2, (byte) 1));
                                pm.h3(new dd7(gg7Var, j2, arrayList3, ghdVar, (byte) 15));
                                return;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        wi7 messagesStorage32 = gg7Var.getMessagesStorage();
                        messagesStorage32.a.b(new zg7(messagesStorage32, ghdVar.participant.inviter_id, j2, (byte) 1));
                        pm.h3(new dd7(gg7Var, j2, arrayList32, ghdVar, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gu0 gu0Var = (gu0) obj2;
                gu0Var.getClass();
                pm.h3(new bu0(gu0Var, jxbVar, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                return;
            case 2:
                wz5 wz5Var = (wz5) obj2;
                tce tceVar = (tce) obj;
                if (tLObject instanceof tld) {
                    gg7.w1(wz5Var.a).d4(((tld) tLObject).updates, false);
                } else if (tLObject instanceof uld) {
                    pm.h3(new sz5(wz5Var, (uld) tLObject, this.c, (byte) 1));
                }
                pm.h3(new gi(wz5Var, jxbVar, this.b, tceVar, (byte) 22));
                return;
            case 3:
                pm.h3(new bu0((p96) obj2, tLObject, this.c, (String) obj, this.b, jxbVar));
                return;
            default:
                gg7 gg7Var2 = (gg7) obj2;
                s8d s8dVar2 = (s8d) obj;
                if (jxbVar == null) {
                    if (tLObject instanceof g8d) {
                        gg7Var2.d4((g8d) tLObject, false);
                    }
                    if (z && !iif.D(s8dVar2)) {
                        pm.i3(new ce7(gg7Var2, this.c, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public lb7(byte b, long j, ss7 ss7Var, Object obj, boolean z) {
        this.a = b;
        this.d = ss7Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public lb7(p96 p96Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = p96Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public lb7(gg7 gg7Var, boolean z, s8d s8dVar, long j) {
        this.a = (byte) 4;
        this.d = gg7Var;
        this.b = z;
        this.e = s8dVar;
        this.c = j;
    }
}
