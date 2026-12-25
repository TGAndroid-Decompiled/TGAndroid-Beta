package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class spc extends zq {
    public final aqc c;

    public spc(aqc aqcVar) {
        this.c = aqcVar;
    }

    @Override
    public final int i(int i) {
        aqc aqcVar = this.c;
        zn9 adapter = aqcVar.n.getAdapter();
        zpc zpcVar = aqcVar.s;
        if (adapter == zpcVar) {
            if ((zpcVar.d.get(i) instanceof Integer) || i >= zpcVar.x) {
                return zpcVar.w;
            }
            return 1;
        }
        qnb qnbVar = aqcVar.w;
        SparseArray sparseArray = qnbVar.s;
        if (i != qnbVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return qnbVar.e.a();
    }
}
