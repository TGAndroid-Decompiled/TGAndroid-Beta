package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hw extends zq {
    public final lw c;

    public hw(lw lwVar) {
        this.c = lwVar;
    }

    @Override
    public final int i(int i) {
        lw lwVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        return ((ih7) lwVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
