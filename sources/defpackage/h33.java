package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class h33 implements View.OnClickListener {
    public final byte a;
    public final n33 b;

    public h33(n33 n33Var, byte b) {
        this.a = b;
        this.b = n33Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        n33 n33Var = this.b;
        switch (b) {
            case 0:
                ob5 ob5Var = n33Var.e2;
                if (ob5Var != null) {
                    ArrayList arrayList = new ArrayList(n33Var.d2.keySet());
                    ta2 ta2Var = (ta2) ob5Var.a;
                    ArrayList arrayList2 = ta2Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = ta2Var.a1;
                    if (i >= 0) {
                        ta2Var.N.g(i);
                    }
                }
                n33Var.dismiss();
                return;
            case 1:
                ob5 ob5Var2 = n33Var.e2;
                if (ob5Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(n33Var.d2.keySet());
                    ta2 ta2Var2 = (ta2) ob5Var2.a;
                    ArrayList arrayList4 = ta2Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = ta2Var2.a1;
                    if (i2 >= 0) {
                        ta2Var2.N.g(i2);
                    }
                }
                n33Var.dismiss();
                return;
            case 2:
                HashMap hashMap = n33Var.d2;
                hashMap.clear();
                n33Var.b2.b();
                n33Var.X1.O(true);
                n33Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                n33Var.X0(view);
                return;
            default:
                int i3 = n33.l2;
                n33Var.X0(view);
                return;
        }
    }
}
