package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hv extends zp {
    public final lv c;

    public hv(lv lvVar) {
        this.c = lvVar;
    }

    @Override
    public final int i(int i) {
        lv lvVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = lvVar.s.items;
        return ((mg7) lvVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
