package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class idc extends lp {
    public final qdc c;

    public idc(qdc qdcVar) {
        this.c = qdcVar;
    }

    @Override
    public final int i(int i) {
        qdc qdcVar = this.c;
        yd9 adapter = qdcVar.n.getAdapter();
        pdc pdcVar = qdcVar.s;
        if (adapter == pdcVar) {
            if ((pdcVar.d.get(i) instanceof Integer) || i >= pdcVar.x) {
                return pdcVar.w;
            }
            return 1;
        }
        gcb gcbVar = qdcVar.w;
        SparseArray sparseArray = gcbVar.s;
        if (i != gcbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return gcbVar.e.a();
    }
}
