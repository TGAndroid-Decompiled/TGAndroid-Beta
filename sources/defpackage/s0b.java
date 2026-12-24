package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class s0b implements vda, xw6 {
    public final u0b a;

    public s0b(u0b u0bVar) {
        this.a = u0bVar;
    }

    @Override
    public final mv6 H0() {
        return null;
    }

    @Override
    public final boolean c(yw6 yw6Var, boolean z) {
        int intValue = ((Integer) yw6Var.getTag()).intValue();
        u0b u0bVar = this.a;
        TLObject E = u0bVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = fi7.F1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return u0bVar.s.s1.h(tL_chatChannelParticipant, true, !z, yw6Var);
        }
        return false;
    }

    @Override
    public final boolean i1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        u0b u0bVar = this.a;
        u0bVar.f();
        if (i == 1) {
            int i2 = u0bVar.r - 1;
            u0bVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    a2b a2bVar = u0bVar.s;
                    w0b[] w0bVarArr = a2bVar.b0;
                    if (i3 < w0bVarArr.length) {
                        w0b w0bVar = w0bVarArr[i3];
                        if (w0bVar.y == 7) {
                            if (u0bVar.h == 0) {
                                w0bVar.r.e(false, true);
                            } else {
                                a2bVar.j(w0bVar.h, 0, null);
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
    public final mv6 u0() {
        return null;
    }

    @Override
    public final void l1(ArrayList arrayList) {
    }
}
