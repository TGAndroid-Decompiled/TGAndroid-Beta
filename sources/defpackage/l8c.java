package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class l8c extends yo {
    public final t8c c;

    public l8c(t8c t8cVar) {
        this.c = t8cVar;
    }

    @Override
    public final int i(int i) {
        t8c t8cVar = this.c;
        r99 adapter = t8cVar.n.getAdapter();
        s8c s8cVar = t8cVar.s;
        if (adapter == s8cVar) {
            if ((s8cVar.d.get(i) instanceof Integer) || i >= s8cVar.x) {
                return s8cVar.w;
            }
            return 1;
        }
        p7b p7bVar = t8cVar.w;
        SparseArray sparseArray = p7bVar.s;
        if (i != p7bVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return p7bVar.e.a();
    }
}
