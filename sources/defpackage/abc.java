package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class abc extends xo {
    public final ibc c;

    public abc(ibc ibcVar) {
        this.c = ibcVar;
    }

    @Override
    public final int i(int i) {
        ibc ibcVar = this.c;
        cc9 adapter = ibcVar.n.getAdapter();
        hbc hbcVar = ibcVar.s;
        if (adapter == hbcVar) {
            if ((hbcVar.d.get(i) instanceof Integer) || i >= hbcVar.x) {
                return hbcVar.w;
            }
            return 1;
        }
        bab babVar = ibcVar.w;
        SparseArray sparseArray = babVar.s;
        if (i != babVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return babVar.e.a();
    }
}
