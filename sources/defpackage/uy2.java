package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class uy2 implements View.OnClickListener {
    public final byte a;
    public final az2 b;

    public uy2(az2 az2Var, byte b) {
        this.a = b;
        this.b = az2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        az2 az2Var = this.b;
        switch (b) {
            case 0:
                t05 t05Var = az2Var.f2;
                if (t05Var != null) {
                    ArrayList arrayList = new ArrayList(az2Var.e2.keySet());
                    g72 g72Var = (g72) t05Var.a;
                    ArrayList arrayList2 = g72Var.Q0;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = g72Var.M0;
                    if (i >= 0) {
                        g72Var.r.g(i);
                    }
                }
                az2Var.dismiss();
                return;
            case 1:
                t05 t05Var2 = az2Var.f2;
                if (t05Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(az2Var.e2.keySet());
                    g72 g72Var2 = (g72) t05Var2.a;
                    ArrayList arrayList4 = g72Var2.Q0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = g72Var2.M0;
                    if (i2 >= 0) {
                        g72Var2.r.g(i2);
                    }
                }
                az2Var.dismiss();
                return;
            case 2:
                HashMap hashMap = az2Var.e2;
                hashMap.clear();
                az2Var.c2.b();
                az2Var.Y1.O(true);
                az2Var.Z1.c(hashMap.size(), true);
                return;
            case 3:
                az2Var.c1(view);
                return;
            default:
                int i3 = az2.m2;
                az2Var.c1(view);
                return;
        }
    }
}
