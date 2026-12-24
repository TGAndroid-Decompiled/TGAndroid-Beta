package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class brc extends zq {
    public final jrc c;

    public brc(jrc jrcVar) {
        this.c = jrcVar;
    }

    @Override
    public final int i(int i) {
        jrc jrcVar = this.c;
        zo9 adapter = jrcVar.n.getAdapter();
        irc ircVar = jrcVar.s;
        if (adapter == ircVar) {
            if ((ircVar.d.get(i) instanceof Integer) || i >= ircVar.x) {
                return ircVar.w;
            }
            return 1;
        }
        pob pobVar = jrcVar.w;
        SparseArray sparseArray = pobVar.s;
        if (i != pobVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return pobVar.e.a();
    }
}
