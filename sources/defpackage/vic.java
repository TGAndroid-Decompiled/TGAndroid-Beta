package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class vic extends yp {
    public final djc c;

    public vic(djc djcVar) {
        this.c = djcVar;
    }

    @Override
    public final int i(int i) {
        djc djcVar = this.c;
        gi9 adapter = djcVar.n.getAdapter();
        cjc cjcVar = djcVar.s;
        if (adapter == cjcVar) {
            if ((cjcVar.d.get(i) instanceof Integer) || i >= cjcVar.x) {
                return cjcVar.w;
            }
            return 1;
        }
        ugb ugbVar = djcVar.w;
        SparseArray sparseArray = ugbVar.s;
        if (i != ugbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return ugbVar.e.a();
    }
}
