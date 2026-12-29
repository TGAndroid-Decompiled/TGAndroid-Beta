package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vn1 implements ud9 {
    public final byte a;
    public final yv1 b;
    public final boolean c;
    public final dc7 d;

    public vn1(yv1 yv1Var, boolean z, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
        this.d = dc7Var;
    }

    @Override
    public final void e(long j, cic cicVar) {
        byte b = this.a;
        dc7 dc7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final yv1 yv1Var = this.b;
                yv1Var.getClass();
                if (cicVar != null && cicVar.reaction != null && j != yv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(dc7Var);
                    TLObject f2 = yv1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = mk7.k1(yv1Var.e);
                    tLMethod.participant = mk7.r1(f2);
                    yv1Var.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new nbf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    e9d e9dVar = (e9d) obj;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                    yv1 yv1Var2 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (e9dVar != null) {
                                        yv1Var2.getMessagesController().o4(e9dVar.users, false);
                                        yv1Var2.getMessagesController().h4(e9dVar.chats, false);
                                        channelParticipantArr2[0] = e9dVar.participant;
                                    } else {
                                        yv1Var2.getClass();
                                    }
                                    int i = yv1Var2.k4;
                                    sd sdVar = new sd((byte) 10);
                                    new yh3(yv1Var2, yv1Var2.e, arrayList, arrayList2, channelParticipantArr2, yv1Var2.i7, (int) yv1Var2.b(), i, true, sdVar).show();
                                    return;
                                default:
                                    e9d e9dVar2 = (e9d) obj;
                                    TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                    yv1 yv1Var3 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (e9dVar2 != null) {
                                        yv1Var3.getMessagesController().o4(e9dVar2.users, false);
                                        yv1Var3.getMessagesController().h4(e9dVar2.chats, false);
                                        channelParticipantArr3[0] = e9dVar2.participant;
                                    }
                                    int i2 = yv1Var3.k4;
                                    sd sdVar2 = new sd((byte) 10);
                                    new yh3(yv1Var3, yv1Var3.e, arrayList, arrayList2, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), i2, true, sdVar2).show();
                                    return;
                            }
                        }
                    });
                    yv1Var.T5(true);
                    return;
                }
                return;
            default:
                if (cicVar != null && cicVar.reaction != null) {
                    final yv1 yv1Var2 = this.b;
                    if (j != yv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(dc7Var);
                        TLObject f22 = yv1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = mk7.k1(yv1Var2.e);
                        tLMethod2.participant = mk7.r1(f22);
                        yv1Var2.getConnectionsManager().sendRequestTyped(tLMethod2, new lc((byte) 0), new nbf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        e9d e9dVar = (e9d) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        yv1 yv1Var22 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (e9dVar != null) {
                                            yv1Var22.getMessagesController().o4(e9dVar.users, false);
                                            yv1Var22.getMessagesController().h4(e9dVar.chats, false);
                                            channelParticipantArr22[0] = e9dVar.participant;
                                        } else {
                                            yv1Var22.getClass();
                                        }
                                        int i = yv1Var22.k4;
                                        sd sdVar = new sd((byte) 10);
                                        new yh3(yv1Var22, yv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, yv1Var22.i7, (int) yv1Var22.b(), i, true, sdVar).show();
                                        return;
                                    default:
                                        e9d e9dVar2 = (e9d) obj;
                                        TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                                        yv1 yv1Var3 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (e9dVar2 != null) {
                                            yv1Var3.getMessagesController().o4(e9dVar2.users, false);
                                            yv1Var3.getMessagesController().h4(e9dVar2.chats, false);
                                            channelParticipantArr3[0] = e9dVar2.participant;
                                        }
                                        int i2 = yv1Var3.k4;
                                        sd sdVar2 = new sd((byte) 10);
                                        new yh3(yv1Var3, yv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), i2, true, sdVar2).show();
                                        return;
                                }
                            }
                        });
                        yv1Var2.T5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
