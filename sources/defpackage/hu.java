package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hu extends v75 {
    public final mu S;

    public hu(mu muVar) {
        super(true);
        this.S = muVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        mu muVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = muVar.s.items;
        lu luVar = muVar.w;
        s67 s67Var = (s67) luVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (s67Var.a != s67Var.b && (b = s67Var.c) == s67Var.d && b != 0) {
            int size = luVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                s67 s67Var2 = (s67) luVar.a.get(i2);
                if (s67Var2 != s67Var) {
                    byte b2 = s67Var2.c;
                    byte b3 = s67Var.c;
                    if (b2 <= b3 && s67Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
