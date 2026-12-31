package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class ty2 implements View.OnClickListener {
    public final byte a;
    public final zy2 b;

    public ty2(zy2 zy2Var, byte b) {
        this.a = b;
        this.b = zy2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        zy2 zy2Var = this.b;
        switch (b) {
            case 0:
                tq9 tq9Var = zy2Var.e2;
                if (tq9Var != null) {
                    ArrayList arrayList = new ArrayList(zy2Var.d2.keySet());
                    i72 i72Var = (i72) tq9Var.b;
                    ArrayList arrayList2 = i72Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = i72Var.a1;
                    if (i >= 0) {
                        i72Var.N.g(i);
                    }
                }
                zy2Var.dismiss();
                return;
            case 1:
                tq9 tq9Var2 = zy2Var.e2;
                if (tq9Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(zy2Var.d2.keySet());
                    i72 i72Var2 = (i72) tq9Var2.b;
                    ArrayList arrayList4 = i72Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = i72Var2.a1;
                    if (i2 >= 0) {
                        i72Var2.N.g(i2);
                    }
                }
                zy2Var.dismiss();
                return;
            case 2:
                HashMap hashMap = zy2Var.d2;
                hashMap.clear();
                zy2Var.b2.b();
                zy2Var.X1.O(true);
                zy2Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                zy2Var.X0(view);
                return;
            default:
                int i3 = zy2.l2;
                zy2Var.X0(view);
                return;
        }
    }
}
