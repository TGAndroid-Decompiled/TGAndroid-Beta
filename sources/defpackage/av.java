package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class av extends qp {
    public final ev c;

    public av(ev evVar) {
        this.c = evVar;
    }

    @Override
    public final int i(int i) {
        ev evVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = evVar.s.items;
        return ((c97) evVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
