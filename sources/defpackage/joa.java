package defpackage;

import android.view.ViewGroup;
public final class joa extends qp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public joa(ViewGroup viewGroup, Object obj, byte b) {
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
                jpa jpaVar = (jpa) obj;
                ie9 adapter = jpaVar.n.getAdapter();
                oqa oqaVar = (oqa) viewGroup;
                iqa iqaVar = oqaVar.L;
                if (adapter == iqaVar) {
                    if (iqaVar.d(i) != 2) {
                        return 1;
                    }
                    return jpaVar.r.J;
                } else if (oqaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((lqa) adapter).getClass();
                    return 1;
                }
            case 1:
                khc khcVar = (khc) obj;
                hhc hhcVar = ((mhc) viewGroup).h3;
                if (hhcVar == null) {
                    return khcVar.J;
                }
                yfc G = hhcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return khcVar.J;
            default:
                khc khcVar2 = (khc) obj;
                hhc hhcVar2 = ((mhc) viewGroup).h3;
                if (hhcVar2 == null) {
                    return khcVar2.J;
                }
                yfc G2 = hhcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return khcVar2.J;
        }
    }
}
