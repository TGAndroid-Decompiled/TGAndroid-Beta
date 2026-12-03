package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class j03 implements View.OnClickListener {
    public final byte a;
    public final p03 b;

    public j03(p03 p03Var, byte b) {
        this.a = b;
        this.b = p03Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        p03 p03Var = this.b;
        switch (b) {
            case 0:
                rfd rfdVar = p03Var.b2;
                if (rfdVar != null) {
                    ArrayList arrayList = new ArrayList(p03Var.a2.keySet());
                    p82 p82Var = (p82) rfdVar.a;
                    ArrayList arrayList2 = p82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = p82Var.X0;
                    if (i >= 0) {
                        p82Var.K.g(i);
                    }
                }
                p03Var.dismiss();
                return;
            case 1:
                rfd rfdVar2 = p03Var.b2;
                if (rfdVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(p03Var.a2.keySet());
                    p82 p82Var2 = (p82) rfdVar2.a;
                    ArrayList arrayList4 = p82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = p82Var2.X0;
                    if (i2 >= 0) {
                        p82Var2.K.g(i2);
                    }
                }
                p03Var.dismiss();
                return;
            case 2:
                HashMap hashMap = p03Var.a2;
                hashMap.clear();
                p03Var.Y1.b();
                p03Var.U1.O(true);
                p03Var.V1.c(hashMap.size(), true);
                return;
            case 3:
                p03Var.W0(view);
                return;
            default:
                int i3 = p03.i2;
                p03Var.W0(view);
                return;
        }
    }
}
