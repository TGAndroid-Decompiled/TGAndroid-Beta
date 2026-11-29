package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class rz2 implements View.OnClickListener {
    public final byte a;
    public final xz2 b;

    public rz2(xz2 xz2Var, byte b) {
        this.a = b;
        this.b = xz2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        xz2 xz2Var = this.b;
        switch (b) {
            case 0:
                p15 p15Var = xz2Var.f2;
                if (p15Var != null) {
                    ArrayList arrayList = new ArrayList(xz2Var.e2.keySet());
                    d82 d82Var = (d82) p15Var.a;
                    ArrayList arrayList2 = d82Var.Q0;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = d82Var.M0;
                    if (i >= 0) {
                        d82Var.r.g(i);
                    }
                }
                xz2Var.dismiss();
                return;
            case 1:
                p15 p15Var2 = xz2Var.f2;
                if (p15Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(xz2Var.e2.keySet());
                    d82 d82Var2 = (d82) p15Var2.a;
                    ArrayList arrayList4 = d82Var2.Q0;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = d82Var2.M0;
                    if (i2 >= 0) {
                        d82Var2.r.g(i2);
                    }
                }
                xz2Var.dismiss();
                return;
            case 2:
                HashMap hashMap = xz2Var.e2;
                hashMap.clear();
                xz2Var.c2.b();
                xz2Var.Y1.O(true);
                xz2Var.Z1.c(hashMap.size(), true);
                return;
            case 3:
                xz2Var.c1(view);
                return;
            default:
                int i3 = xz2.m2;
                xz2Var.c1(view);
                return;
        }
    }
}
