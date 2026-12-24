package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_discardGroupCall;
import org.telegram.tlgen.TLMethod_phone_saveDefaultGroupCallJoinAs;
public final class cf5 implements vd, z26 {
    public final kf5 a;

    public cf5(kf5 kf5Var) {
        this.a = kf5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject M0;
        jg5 jg5Var = this.a.b;
        ze2 ze2Var = jg5Var.P2;
        k5 k5Var = jg5Var.j1;
        if (ze2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                M0 = pk7.u1(k5Var.a).Z1(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                M0 = pk7.u1(k5Var.a).M0(Long.valueOf(inputPeer.chat_id));
            } else {
                M0 = pk7.u1(k5Var.a).M0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = M0;
            if (jg5Var.P2.k()) {
                jg5Var.Y0().k(0L, 37, tLObject, jg5Var.O2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    jg5Var.q2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    jg5Var.q2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    jg5Var.q2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                jg5Var.N2 = inputPeer;
                TLRPC.ChatFull N0 = pk7.u1(k5Var.a).N0(jg5Var.V0());
                if (N0 != null) {
                    N0.groupcall_default_join_as = jg5Var.q2;
                    boolean z5 = N0 instanceof TLRPC.TL_chatFull;
                    int i = N0.flags;
                    if (z5) {
                        N0.flags = i | 32768;
                    } else {
                        N0.flags = i | 67108864;
                    }
                }
                TLMethod_phone_saveDefaultGroupCallJoinAs tLMethod_phone_saveDefaultGroupCallJoinAs = new TLMethod_phone_saveDefaultGroupCallJoinAs();
                tLMethod_phone_saveDefaultGroupCallJoinAs.peer = pk7.n1(jg5Var.O2);
                tLMethod_phone_saveDefaultGroupCallJoinAs.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_saveDefaultGroupCallJoinAs, new eh2((byte) 0));
                jg5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) jg5Var.P2.d.f(fc7.F1(jg5Var.q2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                jg5Var.r2 = tLObject;
            }
        }
    }

    @Override
    public final void u(de deVar, int i) {
        kf5 kf5Var = this.a;
        jg5 jg5Var = kf5Var.b;
        ze2 ze2Var = jg5Var.P2;
        k5 k5Var = jg5Var.j1;
        if (ze2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull N0 = pk7.u1(i2).N0(jg5Var.V0());
            if (N0 != null) {
                N0.flags &= -2097153;
                N0.call = null;
                xw7.f(i3).k(xw7.x2, Long.valueOf(jg5Var.V0()), Long.valueOf(jg5Var.P2.b.id), Boolean.FALSE);
            }
            TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
            ze2 ze2Var2 = jg5Var.P2;
            tLMethod_phone_discardGroupCall.call = ze2Var2.h(ze2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_discardGroupCall, new ef5(kf5Var, (byte) 0));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        jg5Var.dismiss();
        xw7.e().k(xw7.w2, new Object[0]);
    }
}
