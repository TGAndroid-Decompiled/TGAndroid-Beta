package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class s9c extends yo {
    public final aac c;

    public s9c(aac aacVar) {
        this.c = aacVar;
    }

    @Override
    public final int i(int i) {
        aac aacVar = this.c;
        xa9 adapter = aacVar.n.getAdapter();
        z9c z9cVar = aacVar.s;
        if (adapter == z9cVar) {
            if ((z9cVar.d.get(i) instanceof Integer) || i >= z9cVar.x) {
                return z9cVar.w;
            }
            return 1;
        }
        w8b w8bVar = aacVar.w;
        SparseArray sparseArray = w8bVar.s;
        if (i != w8bVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return w8bVar.e.a();
    }
}
