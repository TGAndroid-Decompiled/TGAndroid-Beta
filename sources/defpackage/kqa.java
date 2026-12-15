package defpackage;

import android.view.ViewGroup;
public final class kqa extends yp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public kqa(ViewGroup viewGroup, Object obj, byte b) {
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
                lra lraVar = (lra) obj;
                jg9 adapter = lraVar.n.getAdapter();
                rsa rsaVar = (rsa) viewGroup;
                lsa lsaVar = rsaVar.L;
                if (adapter == lsaVar) {
                    if (lsaVar.d(i) != 2) {
                        return 1;
                    }
                    return lraVar.r.J;
                } else if (rsaVar.D1(adapter) == -1) {
                    return 1;
                } else {
                    ((osa) adapter).getClass();
                    return 1;
                }
            case 1:
                wjc wjcVar = (wjc) obj;
                tjc tjcVar = ((yjc) viewGroup).h3;
                if (tjcVar == null) {
                    return wjcVar.J;
                }
                iic G = tjcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return wjcVar.J;
            default:
                wjc wjcVar2 = (wjc) obj;
                tjc tjcVar2 = ((yjc) viewGroup).h3;
                if (tjcVar2 == null) {
                    return wjcVar2.J;
                }
                iic G2 = tjcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return wjcVar2.J;
        }
    }
}
