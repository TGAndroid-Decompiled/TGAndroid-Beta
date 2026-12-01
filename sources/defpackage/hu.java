package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hu extends xo {
    public final lu c;

    public hu(lu luVar) {
        this.c = luVar;
    }

    @Override
    public final int i(int i) {
        lu luVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        return ((r77) luVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
