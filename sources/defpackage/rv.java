package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class rv extends kq {
    public final vv c;

    public rv(vv vvVar) {
        this.c = vvVar;
    }

    @Override
    public final int i(int i) {
        vv vvVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = vvVar.s.items;
        return ((ub7) vvVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
