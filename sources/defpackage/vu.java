package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class vu extends lp {
    public final zu c;

    public vu(zu zuVar) {
        this.c = zuVar;
    }

    @Override
    public final int i(int i) {
        zu zuVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        return ((m87) zuVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
