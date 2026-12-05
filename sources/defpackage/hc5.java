package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class hc5 implements nd, g06 {
    public final oc5 a;

    public hc5(oc5 oc5Var) {
        this.a = oc5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        nd5 nd5Var = this.a.b;
        le2 le2Var = nd5Var.P2;
        k5 k5Var = nd5Var.j1;
        if (le2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = kh7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = kh7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = kh7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (nd5Var.P2.k()) {
                nd5Var.X0().k(0L, 37, tLObject, nd5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    nd5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    nd5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    nd5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                nd5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = kh7.s1(k5Var.a).N0(nd5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = nd5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = kh7.l1(nd5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new ng2((byte) 0));
                nd5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) nd5Var.P2.d.f(e97.C1(nd5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                nd5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        oc5 oc5Var = this.a;
        nd5 nd5Var = oc5Var.b;
        le2 le2Var = nd5Var.P2;
        k5 k5Var = nd5Var.j1;
        if (le2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = kh7.s1(i2).N0(nd5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                rt7.f(i3).k(rt7.x2, Long.valueOf(nd5Var.U0()), Long.valueOf(nd5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            le2 le2Var2 = nd5Var.P2;
            discardgroupcall.call = le2Var2.h(le2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new p55(oc5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        nd5Var.dismiss();
        rt7.e().k(rt7.w2, new Object[0]);
    }
}
