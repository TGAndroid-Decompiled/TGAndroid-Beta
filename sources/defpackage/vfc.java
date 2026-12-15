package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class vfc extends yp {
    public final dgc c;

    public vfc(dgc dgcVar) {
        this.c = dgcVar;
    }

    @Override
    public final int i(int i) {
        dgc dgcVar = this.c;
        fg9 adapter = dgcVar.n.getAdapter();
        cgc cgcVar = dgcVar.s;
        if (adapter == cgcVar) {
            if ((cgcVar.d.get(i) instanceof Integer) || i >= cgcVar.x) {
                return cgcVar.w;
            }
            return 1;
        }
        teb tebVar = dgcVar.w;
        SparseArray sparseArray = tebVar.s;
        if (i != tebVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return tebVar.e.a();
    }
}
