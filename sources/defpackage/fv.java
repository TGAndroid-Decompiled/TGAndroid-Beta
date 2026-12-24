package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class fv extends yp {
    public final jv c;

    public fv(jv jvVar) {
        this.c = jvVar;
    }

    @Override
    public final int i(int i) {
        jv jvVar = this.c;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        return ((xb7) jvVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
    }
}
