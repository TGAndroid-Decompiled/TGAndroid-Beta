package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lna implements b1a, ln6 {
    public final nna a;

    public lna(nna nnaVar) {
        this.a = nnaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final bm6 D0() {
        return null;
    }

    @Override
    public final boolean a(mn6 mn6Var, boolean z) {
        int intValue = ((Integer) mn6Var.getTag()).intValue();
        nna nnaVar = this.a;
        TLObject E = nnaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = u87.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return nnaVar.s.G1.g(tL_chatChannelParticipant, true, !z, mn6Var);
        }
        return false;
    }

    @Override
    public final bm6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        nna nnaVar = this.a;
        nnaVar.f();
        if (i == 1) {
            int i2 = nnaVar.r - 1;
            nnaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    uoa uoaVar = nnaVar.s;
                    pna[] pnaVarArr = uoaVar.n0;
                    if (i3 < pnaVarArr.length) {
                        pna pnaVar = pnaVarArr[i3];
                        if (pnaVar.F == 7) {
                            if (nnaVar.h == 0) {
                                pnaVar.w.e(false, true);
                            } else {
                                uoaVar.j(pnaVar.h, 0, null);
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
    public final void X1(ArrayList arrayList) {
    }
}
