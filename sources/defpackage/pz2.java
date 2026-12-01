package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class pz2 implements View.OnClickListener {
    public final byte a;
    public final vz2 b;

    public pz2(vz2 vz2Var, byte b) {
        this.a = b;
        this.b = vz2Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        vz2 vz2Var = this.b;
        switch (b) {
            case 0:
                red redVar = vz2Var.b2;
                if (redVar != null) {
                    ArrayList arrayList = new ArrayList(vz2Var.a2.keySet());
                    b82 b82Var = (b82) redVar.a;
                    ArrayList arrayList2 = b82Var.b1;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    int i = b82Var.X0;
                    if (i >= 0) {
                        b82Var.K.g(i);
                    }
                }
                vz2Var.dismiss();
                return;
            case 1:
                red redVar2 = vz2Var.b2;
                if (redVar2 != null) {
                    ArrayList arrayList3 = new ArrayList(vz2Var.a2.keySet());
                    b82 b82Var2 = (b82) redVar2.a;
                    ArrayList arrayList4 = b82Var2.b1;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList3);
                    int i2 = b82Var2.X0;
                    if (i2 >= 0) {
                        b82Var2.K.g(i2);
                    }
                }
                vz2Var.dismiss();
                return;
            case 2:
                HashMap hashMap = vz2Var.a2;
                hashMap.clear();
                vz2Var.Y1.b();
                vz2Var.U1.O(true);
                vz2Var.V1.c(hashMap.size(), true);
                return;
            case 3:
                vz2Var.W0(view);
                return;
            default:
                int i3 = vz2.i2;
                vz2Var.W0(view);
                return;
        }
    }
}
