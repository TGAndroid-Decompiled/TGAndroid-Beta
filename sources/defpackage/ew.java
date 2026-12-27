package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ew extends sh5 {
    public final jw S;

    public ew(jw jwVar) {
        super(true);
        this.S = jwVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        jw jwVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        iw iwVar = jwVar.w;
        nh7 nh7Var = (nh7) iwVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (nh7Var.a != nh7Var.b && (b = nh7Var.c) == nh7Var.d && b != 0) {
            int size = iwVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                nh7 nh7Var2 = (nh7) iwVar.a.get(i2);
                if (nh7Var2 != nh7Var) {
                    byte b2 = nh7Var2.c;
                    byte b3 = nh7Var.c;
                    if (b2 <= b3 && nh7Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
