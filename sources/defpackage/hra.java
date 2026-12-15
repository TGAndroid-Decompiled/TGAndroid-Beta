package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hra implements p4a, eq6 {
    public final jra a;

    public hra(jra jraVar) {
        this.a = jraVar;
    }

    @Override
    public final uo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final boolean d(fq6 fq6Var, boolean z) {
        int intValue = ((Integer) fq6Var.getTag()).intValue();
        jra jraVar = this.a;
        TLObject E = jraVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = bb7.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return jraVar.s.G1.g(tL_chatChannelParticipant, true, !z, fq6Var);
        }
        return false;
    }

    @Override
    public final void s(int i) {
        jra jraVar = this.a;
        jraVar.f();
        if (i == 1) {
            int i2 = jraVar.r - 1;
            jraVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    rsa rsaVar = jraVar.s;
                    lra[] lraVarArr = rsaVar.n0;
                    if (i3 < lraVarArr.length) {
                        lra lraVar = lraVarArr[i3];
                        if (lraVar.F == 7) {
                            if (jraVar.h == 0) {
                                lraVar.w.e(false, true);
                            } else {
                                rsaVar.j(lraVar.h, 0, null);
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
    public final uo6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
