package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gu extends t85 {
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
        s77 s77Var = (s77) kuVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (s77Var.a != s77Var.b && (b = s77Var.c) == s77Var.d && b != 0) {
            int size = kuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                s77 s77Var2 = (s77) kuVar.a.get(i2);
                if (s77Var2 != s77Var) {
                    byte b2 = s77Var2.c;
                    byte b3 = s77Var.c;
                    if (b2 <= b3 && s77Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
