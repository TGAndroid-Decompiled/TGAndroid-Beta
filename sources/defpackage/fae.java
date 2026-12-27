package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class fae extends xq {
    public final nae c;

    public fae(nae naeVar) {
        this.c = naeVar;
    }

    @Override
    public final int i(int i) {
        nae naeVar = this.c;
        to9 adapter = naeVar.n.getAdapter();
        mae maeVar = naeVar.s;
        if (adapter == maeVar) {
            if ((maeVar.d.get(i) instanceof Integer) || i >= maeVar.x) {
                return maeVar.w;
            }
            return 1;
        }
        iob iobVar = naeVar.w;
        SparseArray sparseArray = iobVar.s;
        if (i != iobVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return iobVar.e.a();
    }
}
