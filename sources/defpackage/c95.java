package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class c95 implements ed, ax5 {
    public final j95 a;

    public c95(j95 j95Var) {
        this.a = j95Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        ha5 ha5Var = this.a.b;
        dd2 dd2Var = ha5Var.T2;
        k5 k5Var = ha5Var.n1;
        if (dd2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = ce7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = ce7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = ce7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (ha5Var.T2.k()) {
                ha5Var.d1().k(0L, 37, tLObject, ha5Var.S2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    ha5Var.u2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    ha5Var.u2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    ha5Var.u2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                ha5Var.R2 = inputPeer;
                TLRPC.ChatFull N0 = ce7.s1(k5Var.a).N0(ha5Var.a1());
                if (N0 != null) {
                    N0.groupcall_default_join_as = ha5Var.u2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = ce7.l1(ha5Var.S2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new gf2((byte) 0));
                ha5Var.F1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) ha5Var.T2.d.f(y57.B1(ha5Var.u2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                ha5Var.v2 = tLObject;
            }
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        j95 j95Var = this.a;
        ha5 ha5Var = j95Var.b;
        dd2 dd2Var = ha5Var.T2;
        k5 k5Var = ha5Var.n1;
        if (dd2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ce7.s1(i2).N0(ha5Var.a1());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                ep7.f(i3).k(ep7.w2, Long.valueOf(ha5Var.a1()), Long.valueOf(ha5Var.T2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            dd2 dd2Var2 = ha5Var.T2;
            discardgroupcall.call = dd2Var2.h(dd2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new t25(j95Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        ha5Var.dismiss();
        ep7.e().k(ep7.v2, new Object[0]);
    }
}
