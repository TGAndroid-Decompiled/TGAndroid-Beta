package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gw extends bi5 {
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
        xh7 xh7Var = (xh7) kwVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (xh7Var.a != xh7Var.b && (b = xh7Var.c) == xh7Var.d && b != 0) {
            int size = kwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                xh7 xh7Var2 = (xh7) kwVar.a.get(i2);
                if (xh7Var2 != xh7Var) {
                    byte b2 = xh7Var2.c;
                    byte b3 = xh7Var.c;
                    if (b2 <= b3 && xh7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
