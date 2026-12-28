package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class g03 implements View.OnClickListener {
    public final byte a;
    public final m03 b;

    public g03(m03 m03Var, byte b) {
        this.a = b;
        this.b = m03Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        m03 m03Var = this.b;
        switch (b) {
            case 0:
                i75 i75Var = m03Var.e2;
                if (i75Var != null) {
                    ArrayList arrayList = new ArrayList(m03Var.d2.keySet());
                    o82 o82Var = (o82) i75Var.b;
                    ArrayList arrayList2 = o82Var.e1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = o82Var.a1;
                    if (i >= 0) {
                        o82Var.N.g(i);
                    }
                }
                m03Var.dismiss();
                return;
            case 1:
                i75 i75Var2 = m03Var.e2;
                if (i75Var2 != null) {
                    ArrayList arrayList3 = new ArrayList(m03Var.d2.keySet());
                    o82 o82Var2 = (o82) i75Var2.b;
                    ArrayList arrayList4 = o82Var2.e1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = o82Var2.a1;
                    if (i2 >= 0) {
                        o82Var2.N.g(i2);
                    }
                }
                m03Var.dismiss();
                return;
            case 2:
                HashMap hashMap = m03Var.d2;
                hashMap.clear();
                m03Var.b2.b();
                m03Var.X1.O(true);
                m03Var.Y1.c(hashMap.size(), true);
                return;
            case 3:
                m03Var.X0(view);
                return;
            default:
                int i3 = m03.l2;
                m03Var.X0(view);
                return;
        }
    }
}
