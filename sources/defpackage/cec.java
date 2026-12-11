package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class cec extends xp {
    public final kec c;

    public cec(kec kecVar) {
        this.c = kecVar;
    }

    @Override
    public final int i(int i) {
        kec kecVar = this.c;
        df9 adapter = kecVar.n.getAdapter();
        jec jecVar = kecVar.s;
        if (adapter == jecVar) {
            if ((jecVar.d.get(i) instanceof Integer) || i >= jecVar.x) {
                return jecVar.w;
            }
            return 1;
        }
        hdb hdbVar = kecVar.w;
        SparseArray sparseArray = hdbVar.s;
        if (i != hdbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return hdbVar.e.a();
    }
}
