package defpackage;

import android.view.ViewGroup;
public final class epa extends xp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public epa(ViewGroup viewGroup, Object obj, byte b) {
        this.c = b;
        this.e = viewGroup;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ViewGroup viewGroup = this.e;
        Object obj = this.d;
        switch (b) {
            case 0:
                eqa eqaVar = (eqa) obj;
                mf9 adapter = eqaVar.n.getAdapter();
                kra kraVar = (kra) viewGroup;
                era eraVar = kraVar.L;
                if (adapter == eraVar) {
                    if (eraVar.d(i) != 2) {
                        return 1;
                    }
                    return eqaVar.r.J;
                } else if (kraVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((hra) adapter).getClass();
                    return 1;
                }
            case 1:
                eic eicVar = (eic) obj;
                bic bicVar = ((gic) viewGroup).h3;
                if (bicVar == null) {
                    return eicVar.J;
                }
                sgc G = bicVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return eicVar.J;
            default:
                eic eicVar2 = (eic) obj;
                bic bicVar2 = ((gic) viewGroup).h3;
                if (bicVar2 == null) {
                    return eicVar2.J;
                }
                sgc G2 = bicVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return eicVar2.J;
        }
    }
}
