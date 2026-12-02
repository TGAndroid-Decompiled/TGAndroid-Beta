package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kna implements b1a, kn6 {
    public final mna a;

    public kna(mna mnaVar) {
        this.a = mnaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final am6 D0() {
        return null;
    }

    @Override
    public final boolean a(ln6 ln6Var, boolean z) {
        int intValue = ((Integer) ln6Var.getTag()).intValue();
        mna mnaVar = this.a;
        TLObject E = mnaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = t87.B1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return mnaVar.s.G1.g(tL_chatChannelParticipant, true, !z, ln6Var);
        }
        return false;
    }

    @Override
    public final am6 a1() {
        return null;
    }

    @Override
    public final void o(int i) {
        mna mnaVar = this.a;
        mnaVar.f();
        if (i == 1) {
            int i2 = mnaVar.r - 1;
            mnaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    uoa uoaVar = mnaVar.s;
                    ona[] onaVarArr = uoaVar.n0;
                    if (i3 < onaVarArr.length) {
                        ona onaVar = onaVarArr[i3];
                        if (onaVar.F == 7) {
                            if (mnaVar.h == 0) {
                                onaVar.w.e(false, true);
                            } else {
                                uoaVar.i(onaVar.h, 0, null);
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
