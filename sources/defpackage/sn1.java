package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sn1 implements mc9 {
    public final byte a;
    public final gw1 b;
    public final boolean c;
    public final xa7 d;

    public sn1(gw1 gw1Var, boolean z, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
        this.d = xa7Var;
    }

    @Override
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        xa7 xa7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final gw1 gw1Var = this.b;
                gw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != gw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(xa7Var);
                    TLObject b2 = gw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ij7.i1(gw1Var.e);
                    tL_channels_getParticipant.participant = ij7.k1(b2);
                    gw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new tc((byte) 0), new jmc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    gw1 gw1Var2 = gw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        gw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        gw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        gw1Var2.getClass();
                                    }
                                    int i = gw1Var2.g4;
                                    vc vcVar = new vc((byte) 10);
                                    new hh3(gw1Var2, gw1Var2.e, arrayList, arrayList2, channelParticipantArr2, gw1Var2.d7, (int) gw1Var2.c(), i, true, vcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    gw1 gw1Var3 = gw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        gw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        gw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = gw1Var3.g4;
                                    vc vcVar2 = new vc((byte) 10);
                                    new hh3(gw1Var3, gw1Var3.e, arrayList, arrayList2, channelParticipantArr3, gw1Var3.d7, (int) gw1Var3.c(), i2, true, vcVar2).show();
                                    return;
                            }
                        }
                    });
                    gw1Var.L5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final gw1 gw1Var2 = this.b;
                    if (j != gw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(xa7Var);
                        TLObject b22 = gw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ij7.i1(gw1Var2.e);
                        tL_channels_getParticipant2.participant = ij7.k1(b22);
                        gw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new tc((byte) 0), new jmc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        gw1 gw1Var22 = gw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            gw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            gw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            gw1Var22.getClass();
                                        }
                                        int i = gw1Var22.g4;
                                        vc vcVar = new vc((byte) 10);
                                        new hh3(gw1Var22, gw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, gw1Var22.d7, (int) gw1Var22.c(), i, true, vcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        gw1 gw1Var3 = gw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            gw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            gw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = gw1Var3.g4;
                                        vc vcVar2 = new vc((byte) 10);
                                        new hh3(gw1Var3, gw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, gw1Var3.d7, (int) gw1Var3.c(), i2, true, vcVar2).show();
                                        return;
                                }
                            }
                        });
                        gw1Var2.L5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
