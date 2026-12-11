package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tn1 implements lb9 {
    public final byte a;
    public final hw1 b;
    public final boolean c;
    public final ca7 d;

    public tn1(hw1 hw1Var, boolean z, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = z;
        this.d = ca7Var;
    }

    @Override
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        ca7 ca7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final hw1 hw1Var = this.b;
                hw1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != hw1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(ca7Var);
                    TLObject b2 = hw1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = li7.i1(hw1Var.e);
                    tL_channels_getParticipant.participant = li7.k1(b2);
                    hw1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new sc((byte) 0), new qkc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    hw1 hw1Var2 = hw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        hw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                        hw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        hw1Var2.getClass();
                                    }
                                    int i = hw1Var2.g4;
                                    uc ucVar = new uc((byte) 10);
                                    new vg3(hw1Var2, hw1Var2.e, arrayList, arrayList2, channelParticipantArr2, hw1Var2.d7, (int) hw1Var2.c(), i, true, ucVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    hw1 hw1Var3 = hw1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        hw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                        hw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = hw1Var3.g4;
                                    uc ucVar2 = new uc((byte) 10);
                                    new vg3(hw1Var3, hw1Var3.e, arrayList, arrayList2, channelParticipantArr3, hw1Var3.d7, (int) hw1Var3.c(), i2, true, ucVar2).show();
                                    return;
                            }
                        }
                    });
                    hw1Var.N5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final hw1 hw1Var2 = this.b;
                    if (j != hw1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(ca7Var);
                        TLObject b22 = hw1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = li7.i1(hw1Var2.e);
                        tL_channels_getParticipant2.participant = li7.k1(b22);
                        hw1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new sc((byte) 0), new qkc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        hw1 hw1Var22 = hw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            hw1Var22.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                                            hw1Var22.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            hw1Var22.getClass();
                                        }
                                        int i = hw1Var22.g4;
                                        uc ucVar = new uc((byte) 10);
                                        new vg3(hw1Var22, hw1Var22.e, arrayList3, arrayList4, channelParticipantArr22, hw1Var22.d7, (int) hw1Var22.c(), i, true, ucVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        hw1 hw1Var3 = hw1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            hw1Var3.getMessagesController().k4(tL_channels_channelParticipant2.users, false);
                                            hw1Var3.getMessagesController().d4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = hw1Var3.g4;
                                        uc ucVar2 = new uc((byte) 10);
                                        new vg3(hw1Var3, hw1Var3.e, arrayList3, arrayList4, channelParticipantArr3, hw1Var3.d7, (int) hw1Var3.c(), i2, true, ucVar2).show();
                                        return;
                                }
                            }
                        });
                        hw1Var2.N5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
