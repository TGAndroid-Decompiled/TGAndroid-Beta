package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class uac extends xo {
    public final cbc c;

    public uac(cbc cbcVar) {
        this.c = cbcVar;
    }

    @Override
    public final int i(int i) {
        cbc cbcVar = this.c;
        yb9 adapter = cbcVar.n.getAdapter();
        bbc bbcVar = cbcVar.s;
        if (adapter == bbcVar) {
            if ((bbcVar.d.get(i) instanceof Integer) || i >= bbcVar.x) {
                return bbcVar.w;
            }
            return 1;
        }
        x9b x9bVar = cbcVar.w;
        SparseArray sparseArray = x9bVar.s;
        if (i != x9bVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return x9bVar.e.a();
    }
}
