package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class uu extends w95 {
    public final zu S;

    public uu(zu zuVar) {
        super(true);
        this.S = zuVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        zu zuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        yu yuVar = zuVar.w;
        w87 w87Var = (w87) yuVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (w87Var.a != w87Var.b && (b = w87Var.c) == w87Var.d && b != 0) {
            int size = yuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                w87 w87Var2 = (w87) yuVar.a.get(i2);
                if (w87Var2 != w87Var) {
                    byte b2 = w87Var2.c;
                    byte b3 = w87Var.c;
                    if (b2 <= b3 && w87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
