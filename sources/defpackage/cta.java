package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cta implements l6a, wq6 {
    public final eta a;

    public cta(eta etaVar) {
        this.a = etaVar;
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final boolean c(xq6 xq6Var, boolean z) {
        int intValue = ((Integer) xq6Var.getTag()).intValue();
        eta etaVar = this.a;
        TLObject E = etaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = fc7.F1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return etaVar.s.p1.g(tL_chatChannelParticipant, true, !z, xq6Var);
        }
        return false;
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void q(int i) {
        eta etaVar = this.a;
        etaVar.f();
        if (i == 1) {
            int i2 = etaVar.r - 1;
            etaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    kua kuaVar = etaVar.s;
                    gta[] gtaVarArr = kuaVar.V;
                    if (i3 < gtaVarArr.length) {
                        gta gtaVar = gtaVarArr[i3];
                        if (gtaVar.y == 7) {
                            if (etaVar.h == 0) {
                                gtaVar.r.e(false, true);
                            } else {
                                kuaVar.j(gtaVar.h, 0, null);
                            }
                        }
                        i3++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }
}
