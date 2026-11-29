package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kn1 implements d69 {
    public final byte a;
    public final zv1 b;
    public final boolean c;
    public final s67 d;

    public kn1(zv1 zv1Var, boolean z, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
        this.d = s67Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        s67 s67Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final zv1 zv1Var = this.b;
                zv1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != zv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(s67Var);
                    TLObject c2 = zv1Var.getMessagesController().c2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(c2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ye7.j1(zv1Var.e);
                    tL_channels_getParticipant.participant = ye7.l1(c2);
                    zv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new lc((byte) 0), new kfc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    zv1 zv1Var2 = zv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        zv1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        zv1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        zv1Var2.getClass();
                                    }
                                    int i = zv1Var2.g4;
                                    kd kdVar = new kd((byte) 10);
                                    new vf3(zv1Var2, zv1Var2.e, arrayList, arrayList2, channelParticipantArr2, zv1Var2.d7, (int) zv1Var2.c(), i, true, kdVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    zv1 zv1Var3 = zv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        zv1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        zv1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = zv1Var3.g4;
                                    kd kdVar2 = new kd((byte) 10);
                                    new vf3(zv1Var3, zv1Var3.e, arrayList, arrayList2, channelParticipantArr3, zv1Var3.d7, (int) zv1Var3.c(), i2, true, kdVar2).show();
                                    return;
                            }
                        }
                    });
                    zv1Var.M5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final zv1 zv1Var2 = this.b;
                    if (j != zv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(s67Var);
                        TLObject c22 = zv1Var2.getMessagesController().c2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(c22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ye7.j1(zv1Var2.e);
                        tL_channels_getParticipant2.participant = ye7.l1(c22);
                        zv1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new lc((byte) 0), new kfc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        zv1 zv1Var22 = zv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            zv1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            zv1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            zv1Var22.getClass();
                                        }
                                        int i = zv1Var22.g4;
                                        kd kdVar = new kd((byte) 10);
                                        new vf3(zv1Var22, zv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, zv1Var22.d7, (int) zv1Var22.c(), i, true, kdVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        zv1 zv1Var3 = zv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            zv1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            zv1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = zv1Var3.g4;
                                        kd kdVar2 = new kd((byte) 10);
                                        new vf3(zv1Var3, zv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, zv1Var3.d7, (int) zv1Var3.c(), i2, true, kdVar2).show();
                                        return;
                                }
                            }
                        });
                        zv1Var2.M5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
