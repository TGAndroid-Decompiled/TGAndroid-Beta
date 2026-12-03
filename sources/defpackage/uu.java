package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class uu extends o95 {
    public final zu S;

    public uu(zu zuVar) {
        super(true);
        this.S = zuVar;
    }

    @Override
    public final boolean x0() {
        return false;
    }

    @Override
    public final boolean z1(int i) {
        byte b;
        zu zuVar = this.S;
        ArrayList<TL_iv.PageBlock> arrayList = zuVar.s.items;
        yu yuVar = zuVar.w;
        m87 m87Var = (m87) yuVar.b.get(arrayList.get((arrayList.size() - i) - 1));
        if (m87Var.a != m87Var.b && (b = m87Var.c) == m87Var.d && b != 0) {
            int size = yuVar.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                m87 m87Var2 = (m87) yuVar.a.get(i2);
                if (m87Var2 != m87Var) {
                    byte b2 = m87Var2.c;
                    byte b3 = m87Var.c;
                    if (b2 <= b3 && m87Var2.d >= b3) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
