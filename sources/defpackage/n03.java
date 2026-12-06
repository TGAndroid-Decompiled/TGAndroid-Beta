package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class n03 implements View.OnClickListener {
    public final byte a;
    public final t03 b;

    public n03(t03 t03Var, byte b) {
        this.a = b;
        this.b = t03Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        t03 t03Var = this.b;
        switch (b) {
            case 0:
                in6 in6Var = t03Var.b2;
                if (in6Var != null) {
                    ArrayList arrayList = new ArrayList(t03Var.a2.keySet());
                    t82 t82Var = (t82) in6Var.a;
                    ArrayList arrayList2 = t82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = t82Var.X0;
                    if (i >= 0) {
                        t82Var.K.g(i);
                    }
                }
                t03Var.dismiss();
                return;
            case 1:
                in6 in6Var2 = t03Var.b2;
                if (in6Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(t03Var.a2.keySet());
                    t82 t82Var2 = (t82) in6Var2.a;
                    ArrayList arrayList4 = t82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = t82Var2.X0;
                    if (i2 >= 0) {
                        t82Var2.K.g(i2);
                    }
                }
                t03Var.dismiss();
                return;
            case 2:
                HashMap hashMap = t03Var.a2;
                hashMap.clear();
                t03Var.Y1.b();
                t03Var.U1.O(true);
                t03Var.V1.c(hashMap.size(), true);
                return;
            case 3:
                t03Var.W0(view);
                return;
            default:
                int i3 = t03.i2;
                t03Var.W0(view);
                return;
        }
    }
}
