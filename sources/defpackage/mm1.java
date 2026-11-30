package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mm1 implements b79 {
    public final byte a;
    public final cv1 b;
    public final boolean c;
    public final a77 d;

    public mm1(cv1 cv1Var, boolean z, a77 a77Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = z;
        this.d = a77Var;
    }

    @Override
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        a77 a77Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final cv1 cv1Var = this.b;
                cv1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != cv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(a77Var);
                    TLObject b2 = cv1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = ef7.i1(cv1Var.e);
                    tL_channels_getParticipant.participant = ef7.k1(b2);
                    cv1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new ic((byte) 0), new ggc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    cv1 cv1Var2 = cv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        cv1Var2.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                        cv1Var2.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        cv1Var2.getClass();
                                    }
                                    int i = cv1Var2.g4;
                                    kc kcVar = new kc((byte) 10);
                                    new ye3(cv1Var2, cv1Var2.e, arrayList, arrayList2, channelParticipantArr2, cv1Var2.d7, (int) cv1Var2.c(), i, true, kcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    cv1 cv1Var3 = cv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        cv1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                        cv1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = cv1Var3.g4;
                                    kc kcVar2 = new kc((byte) 10);
                                    new ye3(cv1Var3, cv1Var3.e, arrayList, arrayList2, channelParticipantArr3, cv1Var3.d7, (int) cv1Var3.c(), i2, true, kcVar2).show();
                                    return;
                            }
                        }
                    });
                    cv1Var.L5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final cv1 cv1Var2 = this.b;
                    if (j != cv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(a77Var);
                        TLObject b22 = cv1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = ef7.i1(cv1Var2.e);
                        tL_channels_getParticipant2.participant = ef7.k1(b22);
                        cv1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new ic((byte) 0), new ggc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        cv1 cv1Var22 = cv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            cv1Var22.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                            cv1Var22.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            cv1Var22.getClass();
                                        }
                                        int i = cv1Var22.g4;
                                        kc kcVar = new kc((byte) 10);
                                        new ye3(cv1Var22, cv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, cv1Var22.d7, (int) cv1Var22.c(), i, true, kcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        cv1 cv1Var3 = cv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            cv1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                            cv1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = cv1Var3.g4;
                                        kc kcVar2 = new kc((byte) 10);
                                        new ye3(cv1Var3, cv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, cv1Var3.d7, (int) cv1Var3.c(), i2, true, kcVar2).show();
                                        return;
                                }
                            }
                        });
                        cv1Var2.L5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
