package defpackage;

import android.view.ViewGroup;
public final class uja extends yp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public uja(ViewGroup viewGroup, Object obj, byte b) {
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
                uka ukaVar = (uka) obj;
                aa9 adapter = ukaVar.n.getAdapter();
                zla zlaVar = (zla) viewGroup;
                tla tlaVar = zlaVar.L;
                if (adapter == tlaVar) {
                    if (tlaVar.d(i) != 2) {
                        return 1;
                    }
                    return ukaVar.r.J;
                } else if (zlaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((wla) adapter).getClass();
                    return 1;
                }
            case 1:
                qcc qccVar = (qcc) obj;
                ncc nccVar = ((scc) viewGroup).g3;
                if (nccVar == null) {
                    return qccVar.J;
                }
                ebc G = nccVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return qccVar.J;
            default:
                qcc qccVar2 = (qcc) obj;
                ncc nccVar2 = ((scc) viewGroup).g3;
                if (nccVar2 == null) {
                    return qccVar2.J;
                }
                ebc G2 = nccVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return qccVar2.J;
        }
    }
}
