package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class kz9 {
    public final b0a a;

    public kz9(b0a b0aVar) {
        this.a = b0aVar;
    }

    public final void a(nn0 nn0Var) {
        nn0 nn0Var2;
        b0a b0aVar = this.a;
        ArrayList arrayList = b0aVar.w3;
        int indexOf = arrayList.indexOf(nn0Var);
        if (indexOf >= 0 && b0a.B3(nn0Var)) {
            int U3 = b0aVar.U3(indexOf);
            if (U3 >= arrayList.size()) {
                U3 = arrayList.size() - 1;
            }
            py9 py9Var = b0aVar.U3;
            if (py9Var != null) {
                py9Var.d();
            }
            while (U3 >= indexOf) {
                arrayList.remove(U3);
                U3--;
            }
            nn0 nn0Var3 = null;
            if (indexOf > 0) {
                nn0Var2 = (nn0) arrayList.get(indexOf - 1);
            } else {
                nn0Var2 = null;
            }
            if (nn0Var2 != null && !nn0Var2.i && !b0a.B3(nn0Var2) && !b0a.I3(nn0Var2.b)) {
                nn0Var3 = nn0Var2;
            }
            if (arrayList.isEmpty()) {
                nn0Var3 = new nn0(new TL_iv.pageBlockParagraph(), 0, 0);
                arrayList.add(nn0Var3);
            }
            b0aVar.j3.O(false);
            py9 py9Var2 = b0aVar.U3;
            if (py9Var2 != null) {
                py9Var2.h();
            }
            if (nn0Var3 != null) {
                b0aVar.post(new wy9(b0aVar, nn0Var3, (byte) 23));
            }
        }
    }
}
