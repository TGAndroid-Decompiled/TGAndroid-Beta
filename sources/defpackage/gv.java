package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class gv extends ug5 {
    public final lv S;

    public gv(lv lvVar) {
        super(true);
        this.S = lvVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        lv lvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = lvVar.s.items;
        kv kvVar = lvVar.w;
        mg7 mg7Var = (mg7) kvVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (mg7Var.a != mg7Var.b && (b = mg7Var.c) == mg7Var.d && b != 0) {
            int size = kvVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                mg7 mg7Var2 = (mg7) kvVar.a.get(i2);
                if (mg7Var2 != mg7Var) {
                    byte b2 = mg7Var2.c;
                    byte b3 = mg7Var.c;
                    if (b2 <= b3 && mg7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
