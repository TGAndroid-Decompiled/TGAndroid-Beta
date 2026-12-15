package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cra implements l4a, bq6 {
    public final era a;

    public cra(era eraVar) {
        this.a = eraVar;
    }

    @Override
    public final ro6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean d(cq6 cq6Var, boolean z) {
        int intValue = ((Integer) cq6Var.getTag()).intValue();
        era eraVar = this.a;
        TLObject E = eraVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = xa7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return eraVar.s.G1.g(tL_chatChannelParticipant, true, !z, cq6Var);
        }
        return false;
    }

    @Override
    public final void s(int i) {
        era eraVar = this.a;
        eraVar.f();
        if (i == 1) {
            int i2 = eraVar.r - 1;
            eraVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    nsa nsaVar = eraVar.s;
                    gra[] graVarArr = nsaVar.n0;
                    if (i3 < graVarArr.length) {
                        gra graVar = graVarArr[i3];
                        if (graVar.F == 7) {
                            if (eraVar.h == 0) {
                                graVar.w.e(false, true);
                            } else {
                                nsaVar.j(graVar.h, 0, null);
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
    public final ro6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
