package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aqa implements o3a, ip6 {
    public final cqa a;

    public aqa(cqa cqaVar) {
        this.a = cqaVar;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final boolean c(jp6 jp6Var, boolean z) {
        int intValue = ((Integer) jp6Var.getTag()).intValue();
        cqa cqaVar = this.a;
        TLObject E = cqaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = pa7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return cqaVar.s.G1.g(tL_chatChannelParticipant, true, !z, jp6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        cqa cqaVar = this.a;
        cqaVar.f();
        if (i == 1) {
            int i2 = cqaVar.r - 1;
            cqaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    kra kraVar = cqaVar.s;
                    eqa[] eqaVarArr = kraVar.n0;
                    if (i3 < eqaVarArr.length) {
                        eqa eqaVar = eqaVarArr[i3];
                        if (eqaVar.F == 7) {
                            if (cqaVar.h == 0) {
                                eqaVar.w.e(false, true);
                            } else {
                                kraVar.j(eqaVar.h, 0, null);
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
    public final void Y1(ArrayList arrayList) {
    }
}
