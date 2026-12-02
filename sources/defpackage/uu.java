package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class uu extends kp {
    public final yu c;

    public uu(yu yuVar) {
        this.c = yuVar;
    }

    @Override
    public final int i(int i) {
        yu yuVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        return ((l87) yuVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
