package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class oo1 implements View.OnClickListener {
    public final byte a;
    public final zw1 b;
    public final ArrayList c;

    public oo1(zw1 zw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = arrayList;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                zw1 zw1Var = this.b;
                if (zw1Var.getParentActivity() != null && zw1Var.getParentActivity() != null) {
                    new h44(zw1Var, zw1Var.getParentActivity(), zw1Var.Ka, this.c).show();
                    zw1Var.S5(true);
                    return;
                }
                return;
            default:
                zw1 zw1Var2 = this.b;
                xr1 xr1Var = new xr1(zw1Var2, zw1Var2, zw1Var2.getParentActivity(), zw1Var2.Ka, this.c);
                boolean b8 = zw1Var2.b8();
                xr1Var.j0 = b8;
                xr1Var.h = b8;
                xr1Var.q0 = false;
                zw1Var2.S5(false);
                zw1Var2.showDialog(xr1Var);
                return;
        }
    }
}
