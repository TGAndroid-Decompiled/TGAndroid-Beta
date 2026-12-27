package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class fw extends xq {
    public final jw c;

    public fw(jw jwVar) {
        this.c = jwVar;
    }

    @Override
    public final int i(int i) {
        jw jwVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        return ((nh7) jwVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
