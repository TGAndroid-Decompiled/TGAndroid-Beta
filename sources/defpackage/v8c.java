package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class v8c extends yp {
    public final e9c c;

    public v8c(e9c e9cVar) {
        this.c = e9cVar;
    }

    @Override
    public final int i(int i) {
        e9c e9cVar = this.c;
        aa9 adapter = e9cVar.n.getAdapter();
        d9c d9cVar = e9cVar.s;
        if (adapter == d9cVar) {
            if ((d9cVar.d.get(i) instanceof Integer) || i >= d9cVar.x) {
                return d9cVar.w;
            }
            return 1;
        }
        w7b w7bVar = e9cVar.w;
        SparseArray sparseArray = w7bVar.s;
        if (i != w7bVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return w7bVar.e.a();
    }
}
