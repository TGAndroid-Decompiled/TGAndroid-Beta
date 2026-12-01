package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sma implements h0a, qm6 {
    public final uma a;

    public sma(uma umaVar) {
        this.a = umaVar;
    }

    @Override
    public final boolean F1(int i) {
        return true;
    }

    @Override
    public final fl6 G0() {
        return null;
    }

    @Override
    public final boolean a(rm6 rm6Var, boolean z) {
        int intValue = ((Integer) rm6Var.getTag()).intValue();
        uma umaVar = this.a;
        TLObject E = umaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = z77.B1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return umaVar.s.G1.g(tL_chatChannelParticipant, true, !z, rm6Var);
        }
        return false;
    }

    @Override
    public final fl6 e1() {
        return null;
    }

    @Override
    public final void o(int i) {
        uma umaVar = this.a;
        umaVar.f();
        if (i == 1) {
            int i2 = umaVar.r - 1;
            umaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    coa coaVar = umaVar.s;
                    wma[] wmaVarArr = coaVar.n0;
                    if (i3 < wmaVarArr.length) {
                        wma wmaVar = wmaVarArr[i3];
                        if (wmaVar.F == 7) {
                            if (umaVar.h == 0) {
                                wmaVar.w.e(false, true);
                            } else {
                                coaVar.i(wmaVar.h, 0, null);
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
    public final void a2(ArrayList arrayList) {
    }
}
