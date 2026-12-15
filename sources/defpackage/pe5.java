package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class pe5 implements vd, l26 {
    public final we5 a;

    public pe5(we5 we5Var) {
        this.a = we5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        uf5 uf5Var = this.a.b;
        ze2 ze2Var = uf5Var.P2;
        k5 k5Var = uf5Var.j1;
        if (ze2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = lj7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = lj7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = lj7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (uf5Var.P2.k()) {
                uf5Var.X0().k(0L, 37, tLObject, uf5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    uf5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    uf5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    uf5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                uf5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = lj7.s1(k5Var.a).N0(uf5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = uf5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = lj7.l1(uf5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new eh2((byte) 0));
                uf5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) uf5Var.P2.d.f(ab7.C1(uf5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                uf5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        we5 we5Var = this.a;
        uf5 uf5Var = we5Var.b;
        ze2 ze2Var = uf5Var.P2;
        k5 k5Var = uf5Var.j1;
        if (ze2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = lj7.s1(i2).N0(uf5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                rv7.f(i3).k(rv7.x2, Long.valueOf(uf5Var.U0()), Long.valueOf(uf5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            ze2 ze2Var2 = uf5Var.P2;
            discardgroupcall.call = ze2Var2.h(ze2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new r75(we5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        uf5Var.dismiss();
        rv7.e().k(rv7.w2, new Object[0]);
    }
}
