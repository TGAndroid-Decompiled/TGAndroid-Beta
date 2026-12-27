package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ml7 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;

    public ml7(d96 d96Var, long j, boolean z, x8d x8dVar) {
        this.a = (byte) 2;
        this.d = d96Var;
        this.c = j;
        this.b = z;
        this.e = x8dVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList arrayList;
        TLRPC.MessageAction tL_messageActionChatAddUser;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) tLObject;
                if (tL_channels_channelParticipant != null) {
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (chat.megagroup) {
                            at7 messagesStorage = kq7Var.getMessagesStorage();
                            long j = chat.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new ar7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                                return;
                            }
                        }
                        an.h3(new xd7(kq7Var, tL_channels_channelParticipant, (byte) 17));
                        kq7Var.getMessagesStorage().r1(tL_channels_channelParticipant.users, tL_channels_channelParticipant.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(kq7Var.getConnectionsManager().getCurrentTime() - tL_channels_channelParticipant.participant.date) < 86400) {
                            at7 messagesStorage2 = kq7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new ar7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tL_messageService.flags = 256;
                                int i = kq7Var.getUserConfig().i();
                                tL_messageService.id = i;
                                tL_messageService.local_id = i;
                                tL_messageService.date = tL_channels_channelParticipant.participant.date;
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_messageService.from_id = tL_peerUser;
                                tL_peerUser.user_id = tL_channels_channelParticipant.participant.inviter_id;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_messageService.peer_id = tL_peerChannel;
                                tL_peerChannel.channel_id = j2;
                                tL_messageService.media_unread = true;
                                tL_messageService.unread = true;
                                tL_messageService.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == kq7Var.getUserConfig().e()) {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatJoinedByRequest();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                } else {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                }
                                tL_messageActionChatAddUser.users.add(Long.valueOf(kq7Var.getUserConfig().e()));
                                tL_messageService.dialog_id = -j2;
                                kq7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < tL_channels_channelParticipant.users.size(); i2++) {
                                    TLRPC.User user = tL_channels_channelParticipant.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(user.id), user);
                                }
                                arrayList2.add(tL_messageService);
                                arrayList.add(new vh7(kq7Var.currentAccount, (TLRPC.Message) tL_messageService, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (tL_messageService.from_id.user_id != kq7Var.getUserConfig().e()) {
                                    kq7Var.getMessagesStorage().a.b(new sk7(kq7Var, arrayList, (byte) 2));
                                }
                                kq7Var.getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                at7 messagesStorage3 = kq7Var.getMessagesStorage();
                                messagesStorage3.a.b(new er7(messagesStorage3, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                                an.h3(new sn7(kq7Var, j2, arrayList3, tL_channels_channelParticipant, (byte) 15));
                                return;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        at7 messagesStorage32 = kq7Var.getMessagesStorage();
                        messagesStorage32.a.b(new er7(messagesStorage32, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                        an.h3(new sn7(kq7Var, j2, arrayList32, tL_channels_channelParticipant, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rv0 rv0Var = (rv0) obj2;
                rv0Var.getClass();
                an.h3(new mv0(rv0Var, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                return;
            case 2:
                d96 d96Var = (d96) obj2;
                x8d x8dVar = (x8d) obj;
                if (tLObject instanceof elc) {
                    kq7.w1(d96Var.a).f4(((elc) tLObject).updates, false);
                } else if (tLObject instanceof flc) {
                    an.h3(new y86(d96Var, (flc) tLObject, this.c, (byte) 0));
                }
                an.h3(new fi(d96Var, tL_error, this.b, x8dVar, (byte) 22));
                return;
            case 3:
                an.h3(new mv0((ej6) obj2, tLObject, this.c, (String) obj, this.b, tL_error));
                return;
            default:
                kq7 kq7Var2 = (kq7) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        kq7Var2.f4((TLRPC.Updates) tLObject, false);
                    }
                    if (z && !zfe.D(user2)) {
                        an.i3(new bl7(kq7Var2, this.c, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ml7(byte b, long j, a38 a38Var, Object obj, boolean z) {
        this.a = b;
        this.d = a38Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public ml7(ej6 ej6Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ej6Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public ml7(kq7 kq7Var, boolean z, TLRPC.User user, long j) {
        this.a = (byte) 4;
        this.d = kq7Var;
        this.b = z;
        this.e = user;
        this.c = j;
    }
}
