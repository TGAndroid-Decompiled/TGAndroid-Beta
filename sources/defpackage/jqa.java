package defpackage;

import android.view.ViewGroup;
public final class jqa extends yp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public jqa(ViewGroup viewGroup, Object obj, byte b) {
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
                kra kraVar = (kra) obj;
                ig9 adapter = kraVar.n.getAdapter();
                qsa qsaVar = (qsa) viewGroup;
                ksa ksaVar = qsaVar.L;
                if (adapter == ksaVar) {
                    if (ksaVar.d(i) != 2) {
                        return 1;
                    }
                    return kraVar.r.J;
                } else if (qsaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((nsa) adapter).getClass();
                    return 1;
                }
            case 1:
                ujc ujcVar = (ujc) obj;
                rjc rjcVar = ((wjc) viewGroup).h3;
                if (rjcVar == null) {
                    return ujcVar.J;
                }
                gic G = rjcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return ujcVar.J;
            default:
                ujc ujcVar2 = (ujc) obj;
                rjc rjcVar2 = ((wjc) viewGroup).h3;
                if (rjcVar2 == null) {
                    return ujcVar2.J;
                }
                gic G2 = rjcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return ujcVar2.J;
        }
    }
}
