package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class nc5 implements td, l06 {
    public final uc5 a;

    public nc5(uc5 uc5Var) {
        this.a = uc5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        td5 td5Var = this.a.b;
        qe2 qe2Var = td5Var.P2;
        k5 k5Var = td5Var.j1;
        if (qe2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = qh7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = qh7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = qh7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (td5Var.P2.k()) {
                td5Var.X0().k(0L, 37, tLObject, td5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    td5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    td5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    td5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                td5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = qh7.s1(k5Var.a).N0(td5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = td5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = qh7.l1(td5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new sg2((byte) 0));
                td5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) td5Var.P2.d.f(k97.C1(td5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                td5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        uc5 uc5Var = this.a;
        td5 td5Var = uc5Var.b;
        qe2 qe2Var = td5Var.P2;
        k5 k5Var = td5Var.j1;
        if (qe2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = qh7.s1(i2).N0(td5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                yt7.f(i3).k(yt7.x2, Long.valueOf(td5Var.U0()), Long.valueOf(td5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            qe2 qe2Var2 = td5Var.P2;
            discardgroupcall.call = qe2Var2.h(qe2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new v55(uc5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        td5Var.dismiss();
        yt7.e().k(yt7.w2, new Object[0]);
    }
}
