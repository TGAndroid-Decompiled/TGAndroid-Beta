package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gl7 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;
    public final Object e;

    public gl7(i96 i96Var, long j, boolean z, TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite) {
        this.a = (byte) 2;
        this.d = i96Var;
        this.c = j;
        this.b = z;
        this.e = tLMethod_messages_importChatInvite;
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
                cq7 cq7Var = (cq7) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) tLObject;
                if (tL_channels_channelParticipant != null) {
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (chat.megagroup) {
                            qs7 messagesStorage = cq7Var.getMessagesStorage();
                            long j = chat.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new rq7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                                return;
                            }
                        }
                        cn.g3(new td7(cq7Var, tL_channels_channelParticipant, (byte) 9));
                        cq7Var.getMessagesStorage().q1(tL_channels_channelParticipant.users, tL_channels_channelParticipant.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(cq7Var.getConnectionsManager().getCurrentTime() - tL_channels_channelParticipant.participant.date) < 86400) {
                            qs7 messagesStorage2 = cq7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new rq7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tL_messageService.flags = 256;
                                int i = cq7Var.getUserConfig().i();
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
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == cq7Var.getUserConfig().e()) {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatJoinedByRequest();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                } else {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                }
                                tL_messageActionChatAddUser.users.add(Long.valueOf(cq7Var.getUserConfig().e()));
                                tL_messageService.dialog_id = -j2;
                                cq7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < tL_channels_channelParticipant.users.size(); i2++) {
                                    TLRPC.User user = tL_channels_channelParticipant.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(user.id), user);
                                }
                                arrayList2.add(tL_messageService);
                                arrayList.add(new qh7(cq7Var.currentAccount, (TLRPC.Message) tL_messageService, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (tL_messageService.from_id.user_id != cq7Var.getUserConfig().e()) {
                                    cq7Var.getMessagesStorage().a.b(new ok7(cq7Var, arrayList, (byte) 2));
                                }
                                cq7Var.getMessagesStorage().n1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                qs7 messagesStorage3 = cq7Var.getMessagesStorage();
                                messagesStorage3.a.b(new vq7(messagesStorage3, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                                cn.g3(new bn7(cq7Var, j2, arrayList3, tL_channels_channelParticipant, (byte) 15));
                                return;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        qs7 messagesStorage32 = cq7Var.getMessagesStorage();
                        messagesStorage32.a.b(new vq7(messagesStorage32, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                        cn.g3(new bn7(cq7Var, j2, arrayList32, tL_channels_channelParticipant, (byte) 15));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vv0 vv0Var = (vv0) obj2;
                vv0Var.getClass();
                cn.g3(new qv0(vv0Var, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                return;
            case 2:
                i96 i96Var = (i96) obj2;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) obj;
                if (tLObject instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    cq7.w1(i96Var.a).e4(((TLRPC.TL_chatInviteJoinResultOk) tLObject).updates, false);
                } else if (tLObject instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    cn.g3(new d96(i96Var, (TLRPC.TL_chatInviteJoinResultWebView) tLObject, this.c, (byte) 0));
                }
                cn.g3(new gi(i96Var, tL_error, this.b, tLMethod_messages_importChatInvite, (byte) 22));
                return;
            case 3:
                cn.g3(new qv0((ij6) obj2, tLObject, this.c, (String) obj, this.b, tL_error));
                return;
            default:
                cq7 cq7Var2 = (cq7) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        cq7Var2.e4((TLRPC.Updates) tLObject, false);
                    }
                    if (z && !lvc.D(user2)) {
                        cn.h3(new xk7(cq7Var2, this.c, (byte) 14), 1000L);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public gl7(byte b, long j, r28 r28Var, Object obj, boolean z) {
        this.a = b;
        this.d = r28Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public gl7(ij6 ij6Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ij6Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public gl7(cq7 cq7Var, boolean z, TLRPC.User user, long j) {
        this.a = (byte) 4;
        this.d = cq7Var;
        this.b = z;
        this.e = user;
        this.c = j;
    }
}
