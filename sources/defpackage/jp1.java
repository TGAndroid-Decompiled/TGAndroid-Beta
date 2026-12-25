package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
public final class jp1 implements ik9 {
    public final byte a;
    public final wx1 b;
    public final boolean c;
    public final qh7 d;

    public jp1(wx1 wx1Var, boolean z, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = z;
        this.d = qh7Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        qh7 qh7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final wx1 wx1Var = this.b;
                wx1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != wx1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(qh7Var);
                    TLObject f2 = wx1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    tLMethod_channels_getParticipant.channel = cq7.k1(wx1Var.e);
                    tLMethod_channels_getParticipant.participant = cq7.o1(f2);
                    wx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new vwc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    wx1 wx1Var2 = wx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        wx1Var2.getMessagesController().p4(tL_channels_channelParticipant.users, false);
                                        wx1Var2.getMessagesController().i4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        wx1Var2.getClass();
                                    }
                                    int i = wx1Var2.k4;
                                    wd wdVar = new wd((byte) 10);
                                    new zk3(wx1Var2, wx1Var2.e, arrayList, arrayList2, channelParticipantArr2, wx1Var2.h7, (int) wx1Var2.c(), i, true, wdVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    wx1 wx1Var3 = wx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        wx1Var3.getMessagesController().p4(tL_channels_channelParticipant2.users, false);
                                        wx1Var3.getMessagesController().i4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = wx1Var3.k4;
                                    wd wdVar2 = new wd((byte) 10);
                                    new zk3(wx1Var3, wx1Var3.e, arrayList, arrayList2, channelParticipantArr3, wx1Var3.h7, (int) wx1Var3.c(), i2, true, wdVar2).show();
                                    return;
                            }
                        }
                    });
                    wx1Var.S5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final wx1 wx1Var2 = this.b;
                    if (j != wx1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(qh7Var);
                        TLObject f22 = wx1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLMethod_channels_getParticipant tLMethod_channels_getParticipant2 = new TLMethod_channels_getParticipant();
                        tLMethod_channels_getParticipant2.channel = cq7.k1(wx1Var2.e);
                        tLMethod_channels_getParticipant2.participant = cq7.o1(f22);
                        wx1Var2.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant2, new oc((byte) 0), new vwc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        wx1 wx1Var22 = wx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            wx1Var22.getMessagesController().p4(tL_channels_channelParticipant.users, false);
                                            wx1Var22.getMessagesController().i4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            wx1Var22.getClass();
                                        }
                                        int i = wx1Var22.k4;
                                        wd wdVar = new wd((byte) 10);
                                        new zk3(wx1Var22, wx1Var22.e, arrayList3, arrayList4, channelParticipantArr22, wx1Var22.h7, (int) wx1Var22.c(), i, true, wdVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        wx1 wx1Var3 = wx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            wx1Var3.getMessagesController().p4(tL_channels_channelParticipant2.users, false);
                                            wx1Var3.getMessagesController().i4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = wx1Var3.k4;
                                        wd wdVar2 = new wd((byte) 10);
                                        new zk3(wx1Var3, wx1Var3.e, arrayList3, arrayList4, channelParticipantArr3, wx1Var3.h7, (int) wx1Var3.c(), i2, true, wdVar2).show();
                                        return;
                                }
                            }
                        });
                        wx1Var2.S5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
