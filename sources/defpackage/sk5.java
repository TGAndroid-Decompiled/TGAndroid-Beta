package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_discardGroupCall;
import org.telegram.tlgen.TLMethod_phone_saveDefaultGroupCallJoinAs;
public final class sk5 implements we, b96 {
    public final al5 a;

    public sk5(al5 al5Var) {
        this.a = al5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject N0;
        yl5 yl5Var = this.a.b;
        fh2 fh2Var = yl5Var.S2;
        k5 k5Var = yl5Var.m1;
        if (fh2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                N0 = pq7.v1(k5Var.a).a2(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                N0 = pq7.v1(k5Var.a).N0(Long.valueOf(inputPeer.chat_id));
            } else {
                N0 = pq7.v1(k5Var.a).N0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = N0;
            if (yl5Var.S2.k()) {
                yl5Var.Y0().k(0L, 37, tLObject, yl5Var.R2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    yl5Var.t2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    yl5Var.t2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    yl5Var.t2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                yl5Var.Q2 = inputPeer;
                TLRPC.ChatFull O0 = pq7.v1(k5Var.a).O0(yl5Var.V0());
                if (O0 != null) {
                    O0.groupcall_default_join_as = yl5Var.t2;
                    boolean z5 = O0 instanceof TLRPC.TL_chatFull;
                    int i = O0.flags;
                    if (z5) {
                        O0.flags = i | 32768;
                    } else {
                        O0.flags = i | 67108864;
                    }
                }
                TLMethod_phone_saveDefaultGroupCallJoinAs tLMethod_phone_saveDefaultGroupCallJoinAs = new TLMethod_phone_saveDefaultGroupCallJoinAs();
                tLMethod_phone_saveDefaultGroupCallJoinAs.peer = pq7.o1(yl5Var.R2);
                tLMethod_phone_saveDefaultGroupCallJoinAs.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_saveDefaultGroupCallJoinAs, new lj2((byte) 0));
                yl5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yl5Var.S2.d.f(fi7.F1(yl5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                yl5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        al5 al5Var = this.a;
        yl5 yl5Var = al5Var.b;
        fh2 fh2Var = yl5Var.S2;
        k5 k5Var = yl5Var.m1;
        if (fh2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull O0 = pq7.v1(i2).O0(yl5Var.V0());
            if (O0 != null) {
                O0.flags &= -2097153;
                O0.call = null;
                j38.f(i3).k(j38.x2, Long.valueOf(yl5Var.V0()), Long.valueOf(yl5Var.S2.b.id), Boolean.FALSE);
            }
            TLMethod_phone_discardGroupCall tLMethod_phone_discardGroupCall = new TLMethod_phone_discardGroupCall();
            fh2 fh2Var2 = yl5Var.S2;
            tLMethod_phone_discardGroupCall.call = fh2Var2.h(fh2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_discardGroupCall, new uk5(al5Var, (byte) 0));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        yl5Var.dismiss();
        j38.e().k(j38.w2, new Object[0]);
    }
}
