package defpackage;

import android.view.ViewGroup;
public final class oma extends kp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public oma(ViewGroup viewGroup, Object obj, byte b) {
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
                ona onaVar = (ona) obj;
                sc9 adapter = onaVar.n.getAdapter();
                uoa uoaVar = (uoa) viewGroup;
                ooa ooaVar = uoaVar.L;
                if (adapter == ooaVar) {
                    if (ooaVar.d(i) != 2) {
                        return 1;
                    }
                    return onaVar.r.J;
                } else if (uoaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((roa) adapter).getClass();
                    return 1;
                }
            case 1:
                ofc ofcVar = (ofc) obj;
                lfc lfcVar = ((qfc) viewGroup).g3;
                if (lfcVar == null) {
                    return ofcVar.J;
                }
                cec G = lfcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return ofcVar.J;
            default:
                ofc ofcVar2 = (ofc) obj;
                lfc lfcVar2 = ((qfc) viewGroup).g3;
                if (lfcVar2 == null) {
                    return ofcVar2.J;
                }
                cec G2 = lfcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return ofcVar2.J;
        }
    }
}
