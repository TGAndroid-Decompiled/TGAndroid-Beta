package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ev extends zb5 {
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
        pa7 pa7Var = (pa7) ivVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (pa7Var.a != pa7Var.b && (b = pa7Var.c) == pa7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                pa7 pa7Var2 = (pa7) ivVar.a.get(i2);
                if (pa7Var2 != pa7Var) {
                    byte b2 = pa7Var2.c;
                    byte b3 = pa7Var.c;
                    if (b2 <= b3 && pa7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
