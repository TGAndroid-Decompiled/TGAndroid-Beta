package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class tu extends m95 {
    public final yu S;

    public tu(yu yuVar) {
        super(true);
        this.S = yuVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        yu yuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        xu xuVar = yuVar.w;
        k87 k87Var = (k87) xuVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (k87Var.a != k87Var.b && (b = k87Var.c) == k87Var.d && b != 0) {
            int size = xuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                k87 k87Var2 = (k87) xuVar.a.get(i2);
                if (k87Var2 != k87Var) {
                    byte b2 = k87Var2.c;
                    byte b3 = k87Var.c;
                    if (b2 <= b3 && k87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
