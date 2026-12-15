package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jra implements r4a, gq6 {
    public final lra a;

    public jra(lra lraVar) {
        this.a = lraVar;
    }

    @Override
    public final wo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean d(hq6 hq6Var, boolean z) {
        int intValue = ((Integer) hq6Var.getTag()).intValue();
        lra lraVar = this.a;
        TLObject E = lraVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = db7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return lraVar.s.G1.g(tL_chatChannelParticipant, true, !z, hq6Var);
        }
        return false;
    }

    @Override
    public final void s(int i) {
        lra lraVar = this.a;
        lraVar.f();
        if (i == 1) {
            int i2 = lraVar.r - 1;
            lraVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    tsa tsaVar = lraVar.s;
                    nra[] nraVarArr = tsaVar.n0;
                    if (i3 < nraVarArr.length) {
                        nra nraVar = nraVarArr[i3];
                        if (nraVar.F == 7) {
                            if (lraVar.h == 0) {
                                nraVar.w.e(false, true);
                            } else {
                                tsaVar.j(nraVar.h, 0, null);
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
    public final wo6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
