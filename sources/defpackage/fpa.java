package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fpa implements t2a, bo6 {
    public final hpa a;

    public fpa(hpa hpaVar) {
        this.a = hpaVar;
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final boolean c(co6 co6Var, boolean z) {
        int intValue = ((Integer) co6Var.getTag()).intValue();
        hpa hpaVar = this.a;
        TLObject E = hpaVar.E(intValue);
        if (E instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
            tL_chatChannelParticipant.channelParticipant = channelParticipant;
            tL_chatChannelParticipant.user_id = k97.C1(channelParticipant.peer);
            tL_chatChannelParticipant.inviter_id = channelParticipant.inviter_id;
            tL_chatChannelParticipant.date = channelParticipant.date;
            return hpaVar.s.G1.g(tL_chatChannelParticipant, true, !z, co6Var);
        }
        return false;
    }

    @Override
    public final void p(int i) {
        hpa hpaVar = this.a;
        hpaVar.f();
        if (i == 1) {
            int i2 = hpaVar.r - 1;
            hpaVar.r = i2;
            if (i2 == 0) {
                int i3 = 0;
                while (true) {
                    oqa oqaVar = hpaVar.s;
                    jpa[] jpaVarArr = oqaVar.n0;
                    if (i3 < jpaVarArr.length) {
                        jpa jpaVar = jpaVarArr[i3];
                        if (jpaVar.F == 7) {
                            if (hpaVar.h == 0) {
                                jpaVar.w.e(false, true);
                            } else {
                                oqaVar.j(jpaVar.h, 0, null);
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
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }
}
