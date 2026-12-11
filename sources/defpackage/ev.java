package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ev extends xp {
    public final iv c;

    public ev(iv ivVar) {
        this.c = ivVar;
    }

    @Override
    public final int i(int i) {
        iv ivVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = ivVar.s.items;
        return ((u97) ivVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
