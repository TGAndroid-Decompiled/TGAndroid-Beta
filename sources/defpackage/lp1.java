package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
public final class lp1 implements il9 {
    public final byte a;
    public final yx1 b;
    public final boolean c;
    public final fi7 d;

    public lp1(yx1 yx1Var, boolean z, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = z;
        this.d = fi7Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        fi7 fi7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final yx1 yx1Var = this.b;
                yx1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != yx1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(fi7Var);
                    TLObject e2 = yx1Var.getMessagesController().e2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(e2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    tLMethod_channels_getParticipant.channel = pq7.j1(yx1Var.e);
                    tLMethod_channels_getParticipant.participant = pq7.n1(e2);
                    yx1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new oc((byte) 0), new dyc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    yx1 yx1Var2 = yx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        yx1Var2.getMessagesController().o4(tL_channels_channelParticipant.users, false);
                                        yx1Var2.getMessagesController().h4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        yx1Var2.getClass();
                                    }
                                    int i = yx1Var2.k4;
                                    wd wdVar = new wd((byte) 10);
                                    new bl3(yx1Var2, yx1Var2.e, arrayList, arrayList2, channelParticipantArr2, yx1Var2.h7, (int) yx1Var2.c(), i, true, wdVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    yx1 yx1Var3 = yx1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        yx1Var3.getMessagesController().o4(tL_channels_channelParticipant2.users, false);
                                        yx1Var3.getMessagesController().h4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = yx1Var3.k4;
                                    wd wdVar2 = new wd((byte) 10);
                                    new bl3(yx1Var3, yx1Var3.e, arrayList, arrayList2, channelParticipantArr3, yx1Var3.h7, (int) yx1Var3.c(), i2, true, wdVar2).show();
                                    return;
                            }
                        }
                    });
                    yx1Var.S5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final yx1 yx1Var2 = this.b;
                    if (j != yx1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(fi7Var);
                        TLObject e22 = yx1Var2.getMessagesController().e2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(e22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLMethod_channels_getParticipant tLMethod_channels_getParticipant2 = new TLMethod_channels_getParticipant();
                        tLMethod_channels_getParticipant2.channel = pq7.j1(yx1Var2.e);
                        tLMethod_channels_getParticipant2.participant = pq7.n1(e22);
                        yx1Var2.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant2, new oc((byte) 0), new dyc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        yx1 yx1Var22 = yx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            yx1Var22.getMessagesController().o4(tL_channels_channelParticipant.users, false);
                                            yx1Var22.getMessagesController().h4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            yx1Var22.getClass();
                                        }
                                        int i = yx1Var22.k4;
                                        wd wdVar = new wd((byte) 10);
                                        new bl3(yx1Var22, yx1Var22.e, arrayList3, arrayList4, channelParticipantArr22, yx1Var22.h7, (int) yx1Var22.c(), i, true, wdVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        yx1 yx1Var3 = yx1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            yx1Var3.getMessagesController().o4(tL_channels_channelParticipant2.users, false);
                                            yx1Var3.getMessagesController().h4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = yx1Var3.k4;
                                        wd wdVar2 = new wd((byte) 10);
                                        new bl3(yx1Var3, yx1Var3.e, arrayList3, arrayList4, channelParticipantArr3, yx1Var3.h7, (int) yx1Var3.c(), i2, true, wdVar2).show();
                                        return;
                                }
                            }
                        });
                        yx1Var2.S5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
