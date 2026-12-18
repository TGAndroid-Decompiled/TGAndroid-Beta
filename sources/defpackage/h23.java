package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class h23 implements View.OnClickListener {
    public final byte a;
    public final n23 b;

    public h23(n23 n23Var, byte b) {
        this.a = b;
        this.b = n23Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n23 n23Var = this.b;
        switch (b) {
            case 0:
                ha5 ha5Var = n23Var.e2;
                if (ha5Var != null) {
                    ArrayList arrayList = new ArrayList(n23Var.d2.keySet());
                    y92 y92Var = (y92) ha5Var.a;
                    ArrayList arrayList2 = y92Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = y92Var.a1;
                    if (i >= 0) {
                        y92Var.N.g(i);
                    }
                }
                n23Var.dismiss();
                return;
            case 1:
                ha5 ha5Var2 = n23Var.e2;
                if (ha5Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(n23Var.d2.keySet());
                    y92 y92Var2 = (y92) ha5Var2.a;
                    ArrayList arrayList4 = y92Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = y92Var2.a1;
                    if (i2 >= 0) {
                        y92Var2.N.g(i2);
                    }
                }
                n23Var.dismiss();
                return;
            case 2:
                HashMap hashMap = n23Var.d2;
                hashMap.clear();
                n23Var.b2.b();
                n23Var.X1.O(true);
                n23Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                n23Var.W0(view);
                return;
            default:
                int i3 = n23.l2;
                n23Var.W0(view);
                return;
        }
    }
}
