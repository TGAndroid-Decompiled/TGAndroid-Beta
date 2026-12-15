package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ev extends cc5 {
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
        ta7 ta7Var = (ta7) ivVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (ta7Var.a != ta7Var.b && (b = ta7Var.c) == ta7Var.d && b != 0) {
            int size = ivVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                ta7 ta7Var2 = (ta7) ivVar.a.get(i2);
                if (ta7Var2 != ta7Var) {
                    byte b2 = ta7Var2.c;
                    byte b3 = ta7Var.c;
                    if (b2 <= b3 && ta7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
