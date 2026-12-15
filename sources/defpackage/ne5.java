package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class ne5 implements vd, j26 {
    public final ue5 a;

    public ne5(ue5 ue5Var) {
        this.a = ue5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        sf5 sf5Var = this.a.b;
        ze2 ze2Var = sf5Var.P2;
        k5 k5Var = sf5Var.j1;
        if (ze2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = ij7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = ij7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = ij7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (sf5Var.P2.k()) {
                sf5Var.X0().k(0L, 37, tLObject, sf5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    sf5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    sf5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    sf5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                sf5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = ij7.s1(k5Var.a).N0(sf5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = sf5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = ij7.l1(sf5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new eh2((byte) 0));
                sf5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sf5Var.P2.d.f(xa7.C1(sf5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                sf5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        ue5 ue5Var = this.a;
        sf5 sf5Var = ue5Var.b;
        ze2 ze2Var = sf5Var.P2;
        k5 k5Var = sf5Var.j1;
        if (ze2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ij7.s1(i2).N0(sf5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                ov7.f(i3).k(ov7.x2, Long.valueOf(sf5Var.U0()), Long.valueOf(sf5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            ze2 ze2Var2 = sf5Var.P2;
            discardgroupcall.call = ze2Var2.h(ze2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new p75(ue5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        sf5Var.dismiss();
        ov7.e().k(ov7.w2, new Object[0]);
    }
}
