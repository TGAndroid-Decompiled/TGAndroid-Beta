package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class hu extends s65 {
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
        q57 q57Var = (q57) luVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (q57Var.a != q57Var.b && (b = q57Var.c) == q57Var.d && b != 0) {
            int size = luVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                q57 q57Var2 = (q57) luVar.a.get(i2);
                if (q57Var2 != q57Var) {
                    byte b2 = q57Var2.c;
                    byte b3 = q57Var.c;
                    if (b2 <= b3 && q57Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
