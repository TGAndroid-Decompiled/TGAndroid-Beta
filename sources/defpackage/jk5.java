package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jk5 implements ve, t86 {
    public final rk5 a;

    public jk5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void a(TLRPC.InputPeer inputPeer, boolean z, boolean z2, boolean z3) {
        TLObject O0;
        pl5 pl5Var = this.a.b;
        wg2 wg2Var = pl5Var.S2;
        k5 k5Var = pl5Var.m1;
        if (wg2Var != null) {
            boolean z4 = inputPeer instanceof TLRPC.TL_inputPeerUser;
            if (z4) {
                O0 = kq7.w1(k5Var.a).b2(Long.valueOf(inputPeer.user_id));
            } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                O0 = kq7.w1(k5Var.a).O0(Long.valueOf(inputPeer.chat_id));
            } else {
                O0 = kq7.w1(k5Var.a).O0(Long.valueOf(inputPeer.channel_id));
            }
            TLObject tLObject = O0;
            if (pl5Var.S2.k()) {
                pl5Var.Y0().k(0L, 37, tLObject, pl5Var.R2, null, null);
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                    pl5Var.t2 = tL_peerChannel;
                    tL_peerChannel.channel_id = inputPeer.channel_id;
                } else if (z4) {
                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                    pl5Var.t2 = tL_peerUser;
                    tL_peerUser.user_id = inputPeer.user_id;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
                    pl5Var.t2 = tL_peerChat;
                    tL_peerChat.chat_id = inputPeer.chat_id;
                }
                pl5Var.Q2 = inputPeer;
                TLRPC.ChatFull P0 = kq7.w1(k5Var.a).P0(pl5Var.V0());
                if (P0 != null) {
                    P0.groupcall_default_join_as = pl5Var.t2;
                    boolean z5 = P0 instanceof TLRPC.TL_chatFull;
                    int i = P0.flags;
                    if (z5) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.peer = kq7.p1(pl5Var.R2);
                tLMethod.join_as = inputPeer;
                ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod, new cj2((byte) 0));
                pl5Var.A1();
            } else if (VoIPService.getSharedInstance() != null && z) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) pl5Var.S2.d.f(vh7.F1(pl5Var.t2));
                VoIPService.getSharedInstance().setGroupCallPeer(inputPeer);
                pl5Var.u2 = tLObject;
            }
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        rk5 rk5Var = this.a;
        pl5 pl5Var = rk5Var.b;
        wg2 wg2Var = pl5Var.S2;
        k5 k5Var = pl5Var.m1;
        if (wg2Var.k()) {
            int i2 = k5Var.a;
            int i3 = k5Var.a;
            TLRPC.ChatFull P0 = kq7.w1(i2).P0(pl5Var.V0());
            if (P0 != null) {
                P0.flags &= -2097153;
                P0.call = null;
                e38.f(i3).k(e38.x2, Long.valueOf(pl5Var.V0()), Long.valueOf(pl5Var.S2.b.id), Boolean.FALSE);
            }
            ?? tLMethod = new TLMethod();
            wg2 wg2Var2 = pl5Var.S2;
            tLMethod.call = wg2Var2.h(wg2Var2.a);
            ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new lk5(rk5Var, (byte) 0));
        } else if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().hangUp(1);
        }
        pl5Var.dismiss();
        e38.e().k(e38.w2, new Object[0]);
    }
}
