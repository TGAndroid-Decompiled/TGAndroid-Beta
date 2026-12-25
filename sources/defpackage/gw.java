package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gw extends xh5 {
    public final lw S;

    public gw(lw lwVar) {
        super(true);
        this.S = lwVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        lw lwVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        kw kwVar = lwVar.w;
        ih7 ih7Var = (ih7) kwVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (ih7Var.a != ih7Var.b && (b = ih7Var.c) == ih7Var.d && b != 0) {
            int size = kwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ih7 ih7Var2 = (ih7) kwVar.a.get(i2);
                if (ih7Var2 != ih7Var) {
                    byte b2 = ih7Var2.c;
                    byte b3 = ih7Var.c;
                    if (b2 <= b3 && ih7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
