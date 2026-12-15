package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class cgc extends yp {
    public final kgc c;

    public cgc(kgc kgcVar) {
        this.c = kgcVar;
    }

    @Override
    public final int i(int i) {
        kgc kgcVar = this.c;
        ig9 adapter = kgcVar.n.getAdapter();
        jgc jgcVar = kgcVar.s;
        if (adapter == jgcVar) {
            if ((jgcVar.d.get(i) instanceof Integer) || i >= jgcVar.x) {
                return jgcVar.w;
            }
            return 1;
        }
        xeb xebVar = kgcVar.w;
        SparseArray sparseArray = xebVar.s;
        if (i != xebVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return xebVar.e.a();
    }
}
