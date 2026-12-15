package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ggc extends yp {
    public final ogc c;

    public ggc(ogc ogcVar) {
        this.c = ogcVar;
    }

    @Override
    public final int i(int i) {
        ogc ogcVar = this.c;
        lg9 adapter = ogcVar.n.getAdapter();
        ngc ngcVar = ogcVar.s;
        if (adapter == ngcVar) {
            if ((ngcVar.d.get(i) instanceof Integer) || i >= ngcVar.x) {
                return ngcVar.w;
            }
            return 1;
        }
        afb afbVar = ogcVar.w;
        SparseArray sparseArray = afbVar.s;
        if (i != afbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return afbVar.e.a();
    }
}
