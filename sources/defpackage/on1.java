package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
public final class on1 implements oe9 {
    public final byte a;
    public final zv1 b;
    public final boolean c;
    public final fc7 d;

    public on1(zv1 zv1Var, boolean z, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
        this.d = fc7Var;
    }

    @Override
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        fc7 fc7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final zv1 zv1Var = this.b;
                zv1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != zv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(fc7Var);
                    TLObject d2 = zv1Var.getMessagesController().d2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(d2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    tLMethod_channels_getParticipant.channel = pk7.i1(zv1Var.e);
                    tLMethod_channels_getParticipant.participant = pk7.m1(d2);
                    zv1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new tc((byte) 0), new vpc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    zv1 zv1Var2 = zv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        zv1Var2.getMessagesController().m4(tL_channels_channelParticipant.users, false);
                                        zv1Var2.getMessagesController().f4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        zv1Var2.getClass();
                                    }
                                    int i = zv1Var2.h4;
                                    vc vcVar = new vc((byte) 10);
                                    new eh3(zv1Var2, zv1Var2.e, arrayList, arrayList2, channelParticipantArr2, zv1Var2.e7, (int) zv1Var2.c(), i, true, vcVar).show();
                                    return;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    zv1 zv1Var3 = zv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        zv1Var3.getMessagesController().m4(tL_channels_channelParticipant2.users, false);
                                        zv1Var3.getMessagesController().f4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    int i2 = zv1Var3.h4;
                                    vc vcVar2 = new vc((byte) 10);
                                    new eh3(zv1Var3, zv1Var3.e, arrayList, arrayList2, channelParticipantArr3, zv1Var3.e7, (int) zv1Var3.c(), i2, true, vcVar2).show();
                                    return;
                            }
                        }
                    });
                    zv1Var.L5(true);
                    return;
                }
                return;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final zv1 zv1Var2 = this.b;
                    if (j != zv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(fc7Var);
                        TLObject d22 = zv1Var2.getMessagesController().d2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(d22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLMethod_channels_getParticipant tLMethod_channels_getParticipant2 = new TLMethod_channels_getParticipant();
                        tLMethod_channels_getParticipant2.channel = pk7.i1(zv1Var2.e);
                        tLMethod_channels_getParticipant2.participant = pk7.m1(d22);
                        zv1Var2.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant2, new tc((byte) 0), new vpc() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        zv1 zv1Var22 = zv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            zv1Var22.getMessagesController().m4(tL_channels_channelParticipant.users, false);
                                            zv1Var22.getMessagesController().f4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            zv1Var22.getClass();
                                        }
                                        int i = zv1Var22.h4;
                                        vc vcVar = new vc((byte) 10);
                                        new eh3(zv1Var22, zv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, zv1Var22.e7, (int) zv1Var22.c(), i, true, vcVar).show();
                                        return;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        zv1 zv1Var3 = zv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            zv1Var3.getMessagesController().m4(tL_channels_channelParticipant2.users, false);
                                            zv1Var3.getMessagesController().f4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        int i2 = zv1Var3.h4;
                                        vc vcVar2 = new vc((byte) 10);
                                        new eh3(zv1Var3, zv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, zv1Var3.e7, (int) zv1Var3.c(), i2, true, vcVar2).show();
                                        return;
                                }
                            }
                        });
                        zv1Var2.L5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
