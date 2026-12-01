package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gu extends s85 {
    public final lu S;

    public gu(lu luVar) {
        super(true);
        this.S = luVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        lu luVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        ku kuVar = luVar.w;
        r77 r77Var = (r77) kuVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (r77Var.a != r77Var.b && (b = r77Var.c) == r77Var.d && b != 0) {
            int size = kuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                r77 r77Var2 = (r77) kuVar.a.get(i2);
                if (r77Var2 != r77Var) {
                    byte b2 = r77Var2.c;
                    byte b3 = r77Var.c;
                    if (b2 <= b3 && r77Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
