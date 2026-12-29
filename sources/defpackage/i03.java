package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class i03 implements View.OnClickListener {
    public final byte a;
    public final o03 b;

    public i03(o03 o03Var, byte b) {
        this.a = b;
        this.b = o03Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o03 o03Var = this.b;
        switch (b) {
            case 0:
                j75 j75Var = o03Var.e2;
                if (j75Var != null) {
                    ArrayList arrayList = new ArrayList(o03Var.d2.keySet());
                    p82 p82Var = (p82) j75Var.b;
                    ArrayList arrayList2 = p82Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = p82Var.a1;
                    if (i >= 0) {
                        p82Var.N.g(i);
                    }
                }
                o03Var.dismiss();
                return;
            case 1:
                j75 j75Var2 = o03Var.e2;
                if (j75Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(o03Var.d2.keySet());
                    p82 p82Var2 = (p82) j75Var2.b;
                    ArrayList arrayList4 = p82Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = p82Var2.a1;
                    if (i2 >= 0) {
                        p82Var2.N.g(i2);
                    }
                }
                o03Var.dismiss();
                return;
            case 2:
                HashMap hashMap = o03Var.d2;
                hashMap.clear();
                o03Var.b2.b();
                o03Var.X1.O(true);
                o03Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                o03Var.X0(view);
                return;
            default:
                int i3 = o03.l2;
                o03Var.X0(view);
                return;
        }
    }
}
