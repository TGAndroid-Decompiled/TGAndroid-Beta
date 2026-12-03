package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class tbc extends lp {
    public final bcc c;

    public tbc(bcc bccVar) {
        this.c = bccVar;
    }

    @Override
    public final int i(int i) {
        bcc bccVar = this.c;
        sc9 adapter = bccVar.n.getAdapter();
        acc accVar = bccVar.s;
        if (adapter == accVar) {
            if ((accVar.d.get(i) instanceof Integer) || i >= accVar.x) {
                return accVar.w;
            }
            return 1;
        }
        uab uabVar = bccVar.w;
        SparseArray sparseArray = uabVar.s;
        if (i != uabVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return uabVar.e.a();
    }
}
