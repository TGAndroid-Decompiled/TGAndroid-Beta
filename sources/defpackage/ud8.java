package defpackage;

import org.telegram.tgnet.tl.TL_stories;
public final class ud8 implements cnc {
    public final byte a;
    public final hf8 b;

    public ud8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.getClass();
                hf8Var.l3 = ((Long) obj).longValue();
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.Q(true);
                    hf8Var.C1.H2();
                }
                hf8Var.b0(true);
                return;
            default:
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    smb smbVar = hf8Var.k0;
                    if (smbVar != null) {
                        smbVar.k1 = false;
                        smbVar.U();
                        return;
                    }
                    return;
                }
                hf8Var.j3 = tL_premium_boostsStatus;
                oj7.s1(hf8Var.d2).G0().b(hf8Var.c1, tL_premium_boostsStatus, new o85(hf8Var, tL_premium_boostsStatus, (byte) 21));
                return;
        }
    }
}
