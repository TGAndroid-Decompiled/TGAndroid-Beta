package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ly2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final py2 c;

    public ly2(py2 py2Var, ArrayList arrayList, boolean z) {
        this.c = py2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        ty2 ty2Var = this.c.a;
        if (ty2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    ry2 ry2Var = ty2Var.l;
                    if (ry2Var != null) {
                        ry2Var.Q(ty2Var.a0, ty2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    yw6.d0(ty2Var.r).d(2, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = ty2Var.W;
                    Object obj = ty2Var.b0;
                    String str = ty2Var.Y;
                    ry2 ry2Var2 = ty2Var.l;
                    if (ry2Var2 == null) {
                        return;
                    }
                    xj.J(ty2Var.w, ry2Var2.a(), new gu((Object) ry2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    yw6.d0(ty2Var.r).d(0, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    ty2Var.l.J(ty2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    ty2Var.l.m(ty2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    ty2Var.l.B(ty2Var.W);
                }
            } else {
                ry2 ry2Var3 = ty2Var.l;
                if (ry2Var3 != null) {
                    TLRPC.Document document2 = ty2Var.W;
                    String str2 = ty2Var.Y;
                    boolean z = true;
                    Object obj2 = ty2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ry2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            ty2Var.d();
        }
    }
}
