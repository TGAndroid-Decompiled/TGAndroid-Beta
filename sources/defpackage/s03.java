package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class s03 implements View.OnClickListener {
    public final byte a;
    public final y03 b;

    public s03(y03 y03Var, byte b) {
        this.a = b;
        this.b = y03Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        y03 y03Var = this.b;
        switch (b) {
            case 0:
                oo6 oo6Var = y03Var.b2;
                if (oo6Var != null) {
                    ArrayList arrayList = new ArrayList(y03Var.a2.keySet());
                    x82 x82Var = (x82) oo6Var.a;
                    ArrayList arrayList2 = x82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = x82Var.X0;
                    if (i >= 0) {
                        x82Var.K.g(i);
                    }
                }
                y03Var.dismiss();
                return;
            case 1:
                oo6 oo6Var2 = y03Var.b2;
                if (oo6Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(y03Var.a2.keySet());
                    x82 x82Var2 = (x82) oo6Var2.a;
                    ArrayList arrayList4 = x82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = x82Var2.X0;
                    if (i2 >= 0) {
                        x82Var2.K.g(i2);
                    }
                }
                y03Var.dismiss();
                return;
            case 2:
                HashMap hashMap = y03Var.a2;
                hashMap.clear();
                y03Var.Y1.b();
                y03Var.U1.O(true);
                y03Var.V1.c(hashMap.size(), true);
                return;
            case 3:
                y03Var.W0(view);
                return;
            default:
                int i3 = y03.i2;
                y03Var.W0(view);
                return;
        }
    }
}
