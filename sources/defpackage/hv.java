package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hv extends n75 {
    public final mv S;

    public hv(mv mvVar) {
        super(true);
        this.S = mvVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        mv mvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = mvVar.s.items;
        lv lvVar = mvVar.w;
        k67 k67Var = (k67) lvVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (k67Var.a != k67Var.b && (b = k67Var.c) == k67Var.d && b != 0) {
            int size = lvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                k67 k67Var2 = (k67) lvVar.a.get(i2);
                if (k67Var2 != k67Var) {
                    byte b2 = k67Var2.c;
                    byte b3 = k67Var.c;
                    if (b2 <= b3 && k67Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
