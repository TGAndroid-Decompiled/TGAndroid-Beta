package defpackage;

import android.view.ViewGroup;
public final class nja extends yo {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public nja(ViewGroup viewGroup, Object obj, byte b) {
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
                nka nkaVar = (nka) obj;
                r99 adapter = nkaVar.n.getAdapter();
                sla slaVar = (sla) viewGroup;
                mla mlaVar = slaVar.L;
                if (adapter == mlaVar) {
                    if (mlaVar.d(i) != 2) {
                        return 1;
                    }
                    return nkaVar.r.J;
                } else if (slaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((pla) adapter).getClass();
                    return 1;
                }
            case 1:
                fcc fccVar = (fcc) obj;
                ccc cccVar = ((hcc) viewGroup).g3;
                if (cccVar == null) {
                    return fccVar.J;
                }
                tac G = cccVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return fccVar.J;
            default:
                fcc fccVar2 = (fcc) obj;
                ccc cccVar2 = ((hcc) viewGroup).g3;
                if (cccVar2 == null) {
                    return fccVar2.J;
                }
                tac G2 = cccVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return fccVar2.J;
        }
    }
}
