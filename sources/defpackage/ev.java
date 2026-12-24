package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ev extends kc5 {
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
        xb7 xb7Var = (xb7) ivVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (xb7Var.a != xb7Var.b && (b = xb7Var.c) == xb7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                xb7 xb7Var2 = (xb7) ivVar.a.get(i2);
                if (xb7Var2 != xb7Var) {
                    byte b2 = xb7Var2.c;
                    byte b3 = xb7Var.c;
                    if (b2 <= b3 && xb7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
