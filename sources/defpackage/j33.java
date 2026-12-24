package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class j33 implements View.OnClickListener {
    public final byte a;
    public final p33 b;

    public j33(p33 p33Var, byte b) {
        this.a = b;
        this.b = p33Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p33 p33Var = this.b;
        switch (b) {
            case 0:
                qb5 qb5Var = p33Var.e2;
                if (qb5Var != null) {
                    ArrayList arrayList = new ArrayList(p33Var.d2.keySet());
                    va2 va2Var = (va2) qb5Var.a;
                    ArrayList arrayList2 = va2Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = va2Var.a1;
                    if (i >= 0) {
                        va2Var.N.g(i);
                    }
                }
                p33Var.dismiss();
                return;
            case 1:
                qb5 qb5Var2 = p33Var.e2;
                if (qb5Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(p33Var.d2.keySet());
                    va2 va2Var2 = (va2) qb5Var2.a;
                    ArrayList arrayList4 = va2Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = va2Var2.a1;
                    if (i2 >= 0) {
                        va2Var2.N.g(i2);
                    }
                }
                p33Var.dismiss();
                return;
            case 2:
                HashMap hashMap = p33Var.d2;
                hashMap.clear();
                p33Var.b2.b();
                p33Var.X1.O(true);
                p33Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                p33Var.X0(view);
                return;
            default:
                int i3 = p33.l2;
                p33Var.X0(view);
                return;
        }
    }
}
