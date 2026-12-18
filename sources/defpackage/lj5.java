package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class lj5 implements wd, t76 {
    public final sj5 a;

    public lj5(sj5 sj5Var) {
        this.a = sj5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        rk5 rk5Var = this.a.b;
        bg2 bg2Var = rk5Var.S2;
        k5 k5Var = rk5Var.m1;
        if (bg2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = ep7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = ep7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = ep7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (rk5Var.S2.k()) {
                rk5Var.X0().k(0L, 37, tLObject, rk5Var.R2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    rk5Var.t2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    rk5Var.t2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    rk5Var.t2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                rk5Var.Q2 = inputPeer;
                TLRPC.ChatFull N0 = ep7.s1(k5Var.a).N0(rk5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = rk5Var.t2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = ep7.l1(rk5Var.R2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new hi2((byte) 0));
                rk5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) rk5Var.S2.d.f(ug7.C1(rk5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                rk5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        sj5 sj5Var = this.a;
        rk5 rk5Var = sj5Var.b;
        bg2 bg2Var = rk5Var.S2;
        k5 k5Var = rk5Var.m1;
        if (bg2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = ep7.s1(i2).N0(rk5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                v18.f(i3).k(v18.x2, Long.valueOf(rk5Var.U0()), Long.valueOf(rk5Var.S2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            bg2 bg2Var2 = rk5Var.S2;
            discardgroupcall.call = bg2Var2.h(bg2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new ic5(sj5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        rk5Var.dismiss();
        v18.e().k(v18.w2, new Object[0]);
    }
}
