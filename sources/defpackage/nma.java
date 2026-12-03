package defpackage;

import android.view.ViewGroup;
public final class nma extends kp {
    public final byte c;
    public final Object d;
    public final ViewGroup e;

    public nma(ViewGroup viewGroup, Object obj, byte b) {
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
                nna nnaVar = (nna) obj;
                rc9 adapter = nnaVar.n.getAdapter();
                toa toaVar = (toa) viewGroup;
                noa noaVar = toaVar.L;
                if (adapter == noaVar) {
                    if (noaVar.d(i) != 2) {
                        return 1;
                    }
                    return nnaVar.r.J;
                } else if (toaVar.y1(adapter) == -1) {
                    return 1;
                } else {
                    ((qoa) adapter).getClass();
                    return 1;
                }
            case 1:
                nfc nfcVar = (nfc) obj;
                kfc kfcVar = ((pfc) viewGroup).g3;
                if (kfcVar == null) {
                    return nfcVar.J;
                }
                bec G = kfcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return nfcVar.J;
            default:
                nfc nfcVar2 = (nfc) obj;
                kfc kfcVar2 = ((pfc) viewGroup).g3;
                if (kfcVar2 == null) {
                    return nfcVar2.J;
                }
                bec G2 = kfcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return nfcVar2.J;
        }
    }
}
