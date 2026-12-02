package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ln1 implements x89 {
    public final byte a;
    public final bw1 b;
    public final boolean c;
    public final t87 d;

    public ln1(bw1 bw1Var, boolean z, t87 t87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = z;
        this.d = t87Var;
    }

    @Override
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        t87 t87Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final bw1 bw1Var = this.b;
                bw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != bw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(t87Var);
                    TLObject b2 = bw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = zg7.i1(bw1Var.e);
                    tL_channels_getParticipant.participant = zg7.k1(b2);
                    bw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new pc((byte) 0), new jic() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    bw1 bw1Var2 = bw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        bw1Var2.getMessagesController().i4(tL_channels_channelParticipant.users, false);
                                        bw1Var2.getMessagesController().b4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        bw1Var2.getClass();
                                    }
                                    int i = bw1Var2.g4;
                                    rc rcVar = new rc((byte) 10);
                                    new lg3(bw1Var2, bw1Var2.e, arrayList, arrayList2, channelParticipantArr2, bw1Var2.d7, (int) bw1Var2.c(), i, true, rcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    bw1 bw1Var3 = bw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        bw1Var3.getMessagesController().i4(tL_channels_channelParticipant2.users, false);
                                        bw1Var3.getMessagesController().b4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = bw1Var3.g4;
                                    rc rcVar2 = new rc((byte) 10);
                                    new lg3(bw1Var3, bw1Var3.e, arrayList, arrayList2, channelParticipantArr3, bw1Var3.d7, (int) bw1Var3.c(), i2, true, rcVar2).show();
                                    return;
                            }
                        }
                    });
                    bw1Var.M5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final bw1 bw1Var2 = this.b;
                    if (j != bw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(t87Var);
                        TLObject b22 = bw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = zg7.i1(bw1Var2.e);
                        tL_channels_getParticipant2.participant = zg7.k1(b22);
                        bw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new pc((byte) 0), new jic() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        bw1 bw1Var22 = bw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            bw1Var22.getMessagesController().i4(tL_channels_channelParticipant.users, false);
                                            bw1Var22.getMessagesController().b4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            bw1Var22.getClass();
                                        }
                                        int i = bw1Var22.g4;
                                        rc rcVar = new rc((byte) 10);
                                        new lg3(bw1Var22, bw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, bw1Var22.d7, (int) bw1Var22.c(), i, true, rcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        bw1 bw1Var3 = bw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            bw1Var3.getMessagesController().i4(tL_channels_channelParticipant2.users, false);
                                            bw1Var3.getMessagesController().b4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = bw1Var3.g4;
                                        rc rcVar2 = new rc((byte) 10);
                                        new lg3(bw1Var3, bw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, bw1Var3.d7, (int) bw1Var3.c(), i2, true, rcVar2).show();
                                        return;
                                }
                            }
                        });
                        bw1Var2.M5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
