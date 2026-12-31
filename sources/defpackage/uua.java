package defpackage;
public final class uua implements yjf {
    public final byte a;
    public final zxa b;

    public uua(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void a(Object obj) {
        fac facVar;
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                zxaVar.dismiss();
                return;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    zxaVar.P0 = true;
                }
                zxaVar.dismiss();
                return;
            case 2:
                lrd lrdVar = (lrd) obj;
                if (lrdVar == null) {
                    zxaVar.getClass();
                    return;
                }
                zxaVar.s3 = lrdVar.sample_attributes;
                zxaVar.t3 = lrdVar.prices;
                zxaVar.u3 = lrdVar.next_prices;
                zxaVar.f2();
                return;
            default:
                etc etcVar = (etc) obj;
                zxaVar.K2 = false;
                zxaVar.L2 = true;
                if (etcVar != null) {
                    zxaVar.q3 = Boolean.valueOf(etcVar.unsaved);
                    z77 z77Var = zxaVar.E2;
                    if (z77Var != null && (facVar = z77Var.k) != null) {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof ldc) {
                            ldc ldcVar = (ldc) gacVar;
                            boolean z = ldcVar.saved;
                            boolean z2 = !etcVar.unsaved;
                            if (z != z2) {
                                ldcVar.saved = z2;
                            } else {
                                return;
                            }
                        } else if (gacVar instanceof hdc) {
                            hdc hdcVar = (hdc) gacVar;
                            boolean z3 = hdcVar.saved;
                            boolean z4 = !etcVar.unsaved;
                            if (z3 != z4) {
                                hdcVar.saved = z4;
                            } else {
                                return;
                            }
                        }
                        zxaVar.m2(z77Var, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
