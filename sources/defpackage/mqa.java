package defpackage;

import android.view.ViewGroup;
public final class mqa extends yp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public mqa(ViewGroup viewGroup, Object obj, byte b) {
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
                nra nraVar = (nra) obj;
                lg9 adapter = nraVar.n.getAdapter();
                tsa tsaVar = (tsa) viewGroup;
                nsa nsaVar = tsaVar.L;
                if (adapter == nsaVar) {
                    if (nsaVar.d(i) != 2) {
                        return 1;
                    }
                    return nraVar.r.J;
                } else if (tsaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((qsa) adapter).getClass();
                    return 1;
                }
            case 1:
                yjc yjcVar = (yjc) obj;
                vjc vjcVar = ((akc) viewGroup).h3;
                if (vjcVar == null) {
                    return yjcVar.J;
                }
                kic G = vjcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return yjcVar.J;
            default:
                yjc yjcVar2 = (yjc) obj;
                vjc vjcVar2 = ((akc) viewGroup).h3;
                if (vjcVar2 == null) {
                    return yjcVar2.J;
                }
                kic G2 = vjcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return yjcVar2.J;
        }
    }
}
