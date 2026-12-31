package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class en1 implements j89 {
    public final byte a;
    public final wu1 b;
    public final boolean c;
    public final z77 d;

    public en1(wu1 wu1Var, boolean z, z77 z77Var, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z;
        this.d = z77Var;
    }

    @Override
    public final void c(long j, rgc rgcVar) {
        byte b = this.a;
        z77 z77Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final wu1 wu1Var = this.b;
                wu1Var.getClass();
                if (rgcVar != null && rgcVar.reaction != null && j != wu1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(z77Var);
                    TLObject f2 = wu1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    ?? tLMethod = new TLMethod();
                    tLMethod.channel = gg7.k1(wu1Var.e);
                    tLMethod.participant = gg7.r1(f2);
                    wu1Var.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new rjf() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            switch (r5) {
                                case 0:
                                    ghd ghdVar = (ghd) obj;
                                    jxb jxbVar = (jxb) obj2;
                                    wu1 wu1Var2 = wu1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (ghdVar != null) {
                                        wu1Var2.getMessagesController().o4(ghdVar.users, false);
                                        wu1Var2.getMessagesController().h4(ghdVar.chats, false);
                                        channelParticipantArr2[0] = ghdVar.participant;
                                    } else {
                                        wu1Var2.getClass();
                                    }
                                    int i = wu1Var2.k4;
                                    ud udVar = new ud((byte) 10);
                                    new gg3(wu1Var2, wu1Var2.e, arrayList, arrayList2, channelParticipantArr2, wu1Var2.i7, (int) wu1Var2.b(), i, true, udVar).show();
                                    return;
                                default:
                                    ghd ghdVar2 = (ghd) obj;
                                    jxb jxbVar2 = (jxb) obj2;
                                    wu1 wu1Var3 = wu1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (ghdVar2 != null) {
                                        wu1Var3.getMessagesController().o4(ghdVar2.users, false);
                                        wu1Var3.getMessagesController().h4(ghdVar2.chats, false);
                                        channelParticipantArr3[0] = ghdVar2.participant;
                                    }
                                    int i2 = wu1Var3.k4;
                                    ud udVar2 = new ud((byte) 10);
                                    new gg3(wu1Var3, wu1Var3.e, arrayList, arrayList2, channelParticipantArr3, wu1Var3.i7, (int) wu1Var3.b(), i2, true, udVar2).show();
                                    return;
                            }
                        }
                    });
                    wu1Var.T5(true);
                    return;
                }
                return;
            default:
                if (rgcVar != null && rgcVar.reaction != null) {
                    final wu1 wu1Var2 = this.b;
                    if (j != wu1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(z77Var);
                        TLObject f22 = wu1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.channel = gg7.k1(wu1Var2.e);
                        tLMethod2.participant = gg7.r1(f22);
                        wu1Var2.getConnectionsManager().sendRequestTyped(tLMethod2, new mc((byte) 0), new rjf() {
                            @Override
                            public final void a(Object obj, Object obj2) {
                                switch (r5) {
                                    case 0:
                                        ghd ghdVar = (ghd) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        wu1 wu1Var22 = wu1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (ghdVar != null) {
                                            wu1Var22.getMessagesController().o4(ghdVar.users, false);
                                            wu1Var22.getMessagesController().h4(ghdVar.chats, false);
                                            channelParticipantArr22[0] = ghdVar.participant;
                                        } else {
                                            wu1Var22.getClass();
                                        }
                                        int i = wu1Var22.k4;
                                        ud udVar = new ud((byte) 10);
                                        new gg3(wu1Var22, wu1Var22.e, arrayList3, arrayList4, channelParticipantArr22, wu1Var22.i7, (int) wu1Var22.b(), i, true, udVar).show();
                                        return;
                                    default:
                                        ghd ghdVar2 = (ghd) obj;
                                        jxb jxbVar2 = (jxb) obj2;
                                        wu1 wu1Var3 = wu1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (ghdVar2 != null) {
                                            wu1Var3.getMessagesController().o4(ghdVar2.users, false);
                                            wu1Var3.getMessagesController().h4(ghdVar2.chats, false);
                                            channelParticipantArr3[0] = ghdVar2.participant;
                                        }
                                        int i2 = wu1Var3.k4;
                                        ud udVar2 = new ud((byte) 10);
                                        new gg3(wu1Var3, wu1Var3.e, arrayList3, arrayList4, channelParticipantArr3, wu1Var3.i7, (int) wu1Var3.b(), i2, true, udVar2).show();
                                        return;
                                }
                            }
                        });
                        wu1Var2.T5(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
