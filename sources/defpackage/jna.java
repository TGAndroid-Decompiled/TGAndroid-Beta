package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jna implements a1a, jn6 {
    public final lna a;

    public jna(lna lnaVar) {
        this.a = lnaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final zl6 D0() {
        return null;
    }

    @Override
    public final boolean a(kn6 kn6Var, boolean z) {
        int intValue = ((Integer) kn6Var.getTag()).intValue();
        lna lnaVar = this.a;
        TLObject E = lnaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = s87.B1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return lnaVar.s.G1.g(tL_chatChannelParticipant, true, !z, kn6Var);
        }
        return false;
    }

    @Override
    public final zl6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        lna lnaVar = this.a;
        lnaVar.f();
        if (i == 1) {
            int i2 = lnaVar.r - 1;
            lnaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    toa toaVar = lnaVar.s;
                    nna[] nnaVarArr = toaVar.n0;
                    if (i3 < nnaVarArr.length) {
                        nna nnaVar = nnaVarArr[i3];
                        if (nnaVar.F == 7) {
                            if (lnaVar.h == 0) {
                                nnaVar.w.e(false, true);
                            } else {
                                toaVar.i(nnaVar.h, 0, null);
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
