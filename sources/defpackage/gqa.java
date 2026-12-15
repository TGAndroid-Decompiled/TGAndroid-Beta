package defpackage;

import android.view.ViewGroup;
public final class gqa extends yp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public gqa(ViewGroup viewGroup, Object obj, byte b) {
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
                gra graVar = (gra) obj;
                fg9 adapter = graVar.n.getAdapter();
                nsa nsaVar = (nsa) viewGroup;
                hsa hsaVar = nsaVar.L;
                if (adapter == hsaVar) {
                    if (hsaVar.d(i) != 2) {
                        return 1;
                    }
                    return graVar.r.J;
                } else if (nsaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((ksa) adapter).getClass();
                    return 1;
                }
            case 1:
                njc njcVar = (njc) obj;
                kjc kjcVar = ((pjc) viewGroup).h3;
                if (kjcVar == null) {
                    return njcVar.J;
                }
                zhc G = kjcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return njcVar.J;
            default:
                njc njcVar2 = (njc) obj;
                kjc kjcVar2 = ((pjc) viewGroup).h3;
                if (kjcVar2 == null) {
                    return njcVar2.J;
                }
                zhc G2 = kjcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return njcVar2.J;
        }
    }
}
