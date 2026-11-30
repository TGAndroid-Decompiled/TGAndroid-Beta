package defpackage;

import android.view.ViewGroup;
public final class tka extends yo {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public tka(ViewGroup viewGroup, Object obj, byte b) {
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
                tla tlaVar = (tla) obj;
                xa9 adapter = tlaVar.n.getAdapter();
                yma ymaVar = (yma) viewGroup;
                sma smaVar = ymaVar.L;
                if (adapter == smaVar) {
                    if (smaVar.d(i) != 2) {
                        return 1;
                    }
                    return tlaVar.r.J;
                } else if (ymaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((vma) adapter).getClass();
                    return 1;
                }
            case 1:
                mdc mdcVar = (mdc) obj;
                jdc jdcVar = ((odc) viewGroup).g3;
                if (jdcVar == null) {
                    return mdcVar.J;
                }
                acc G = jdcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return mdcVar.J;
            default:
                mdc mdcVar2 = (mdc) obj;
                jdc jdcVar2 = ((odc) viewGroup).g3;
                if (jdcVar2 == null) {
                    return mdcVar2.J;
                }
                acc G2 = jdcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return mdcVar2.J;
        }
    }
}
