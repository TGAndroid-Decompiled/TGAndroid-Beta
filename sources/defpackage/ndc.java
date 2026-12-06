package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ndc extends qp {
    public final vdc c;

    public ndc(vdc vdcVar) {
        this.c = vdcVar;
    }

    @Override
    public final int i(int i) {
        vdc vdcVar = this.c;
        ie9 adapter = vdcVar.n.getAdapter();
        udc udcVar = vdcVar.s;
        if (adapter == udcVar) {
            if ((udcVar.d.get(i) instanceof Integer) || i >= udcVar.x) {
                return udcVar.w;
            }
            return 1;
        }
        pcb pcbVar = vdcVar.w;
        SparseArray sparseArray = pcbVar.s;
        if (i != pcbVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return pcbVar.e.a();
    }
}
