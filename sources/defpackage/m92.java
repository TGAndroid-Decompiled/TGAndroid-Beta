package defpackage;

import org.telegram.tgnet.TLObject;
public final class m92 implements te, qi7, ni7, rg6 {
    public final byte a;
    public final u92 b;

    public m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        ?? tLObject = new TLObject();
        tLObject.address = mfcVar.address;
        tLObject.geo_point = mfcVar.geo;
        u92 u92Var = this.b;
        lqb lqbVar = u92Var.C0;
        lqbVar.location = tLObject;
        lqbVar.flags |= 32768;
        u92Var.B0(false, true);
        u92Var.getMessagesController().h3(0, u92Var.A0, true);
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.v0();
                return;
            case 1:
                u92Var.finishFragment();
                return;
            case 2:
                u92Var.v0();
                return;
            default:
                u92Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 4:
                u92Var.F0(Long.valueOf(j));
                return;
            default:
                if (j == 0) {
                    u92Var.S0 = false;
                    return;
                }
                u92Var.A0 = j;
                u92Var.B0 = u92Var.getMessagesController().O0(Long.valueOf(j));
                u92Var.S0 = false;
                lqb lqbVar = u92Var.C0;
                if (lqbVar != null) {
                    lqbVar.hidden_prehistory = true;
                }
                u92Var.v0();
                return;
        }
    }

    @Override
    public final void s(boolean z) {
        boolean S1 = pm.S1();
        int i = ws7.s;
        u92 u92Var = this.b;
        if (S1) {
            u92Var.getNotificationCenter().k(i, Long.valueOf(-u92Var.A0));
        } else {
            u92Var.getNotificationCenter().k(i, new Object[0]);
        }
        u92Var.finishFragment();
        u92Var.getNotificationCenter().k(ws7.L2, Long.valueOf(-u92Var.B0.id), null, u92Var.B0, Boolean.valueOf(z));
    }
}
