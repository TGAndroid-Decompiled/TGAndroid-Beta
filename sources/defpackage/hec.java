package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class hec extends xp {
    public final pec c;

    public hec(pec pecVar) {
        this.c = pecVar;
    }

    @Override
    public final int i(int i) {
        pec pecVar = this.c;
        mf9 adapter = pecVar.n.getAdapter();
        oec oecVar = pecVar.s;
        if (adapter == oecVar) {
            if ((oecVar.d.get(i) instanceof Integer) || i >= oecVar.x) {
                return oecVar.w;
            }
            return 1;
        }
        mdb mdbVar = pecVar.w;
        SparseArray sparseArray = mdbVar.s;
        if (i != mdbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return mdbVar.e.a();
    }
}
