package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ev extends bc5 {
    public final jv S;

    public ev(jv jvVar) {
        super(true);
        this.S = jvVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        jv jvVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        iv ivVar = jvVar.w;
        sa7 sa7Var = (sa7) ivVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (sa7Var.a != sa7Var.b && (b = sa7Var.c) == sa7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                sa7 sa7Var2 = (sa7) ivVar.a.get(i2);
                if (sa7Var2 != sa7Var) {
                    byte b2 = sa7Var2.c;
                    byte b3 = sa7Var.c;
                    if (b2 <= b3 && sa7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
