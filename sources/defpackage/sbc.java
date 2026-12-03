package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class sbc extends kp {
    public final acc c;

    public sbc(acc accVar) {
        this.c = accVar;
    }

    @Override
    public final int i(int i) {
        acc accVar = this.c;
        rc9 adapter = accVar.n.getAdapter();
        zbc zbcVar = accVar.s;
        if (adapter == zbcVar) {
            if ((zbcVar.d.get(i) instanceof Integer) || i >= zbcVar.x) {
                return zbcVar.w;
            }
            return 1;
        }
        tab tabVar = accVar.w;
        SparseArray sparseArray = tabVar.s;
        if (i != tabVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return tabVar.e.a();
    }
}
