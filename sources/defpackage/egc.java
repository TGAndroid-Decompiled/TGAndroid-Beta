package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class egc extends yp {
    public final mgc c;

    public egc(mgc mgcVar) {
        this.c = mgcVar;
    }

    @Override
    public final int i(int i) {
        mgc mgcVar = this.c;
        jg9 adapter = mgcVar.n.getAdapter();
        lgc lgcVar = mgcVar.s;
        if (adapter == lgcVar) {
            if ((lgcVar.d.get(i) instanceof Integer) || i >= lgcVar.x) {
                return lgcVar.w;
            }
            return 1;
        }
        yeb yebVar = mgcVar.w;
        SparseArray sparseArray = yebVar.s;
        if (i != yebVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return yebVar.e.a();
    }
}
