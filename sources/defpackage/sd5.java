package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public final class sd5 implements ud, n16 {
    public final zd5 a;

    public sd5(zd5 zd5Var) {
        this.a = zd5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        xe5 xe5Var = this.a.b;
        te2 te2Var = xe5Var.P2;
        k5 k5Var = xe5Var.j1;
        if (te2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = li7.s1(k5Var.a).X1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = li7.s1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = li7.s1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (xe5Var.P2.k()) {
                xe5Var.X0().k(0L, 37, tLObject, xe5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    xe5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    xe5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    xe5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                xe5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = li7.s1(k5Var.a).N0(xe5Var.U0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = xe5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TL_phone.saveDefaultGroupCallJoinAs savedefaultgroupcalljoinas = new TL_phone.saveDefaultGroupCallJoinAs();
                savedefaultgroupcalljoinas.peer = li7.l1(xe5Var.O2);
                savedefaultgroupcalljoinas.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(savedefaultgroupcalljoinas, new vg2((byte) 0));
                xe5Var.z1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) xe5Var.P2.d.f(ca7.C1(xe5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                xe5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        zd5 zd5Var = this.a;
        xe5 xe5Var = zd5Var.b;
        te2 te2Var = xe5Var.P2;
        k5 k5Var = xe5Var.j1;
        if (te2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = li7.s1(i2).N0(xe5Var.U0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                ru7.f(i3).k(ru7.x2, Long.valueOf(xe5Var.U0()), Long.valueOf(xe5Var.P2.b.id), Boolean.FALSE);
            }
            TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
            te2 te2Var2 = xe5Var.P2;
            discardgroupcall.call = te2Var2.h(te2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(discardgroupcall, new z65(zd5Var, (byte) 2));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        xe5Var.dismiss();
        ru7.e().k(ru7.w2, new Object[0]);
    }
}
