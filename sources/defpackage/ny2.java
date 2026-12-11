package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ny2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final ry2 c;

    public ny2(ry2 ry2Var, ArrayList arrayList, boolean z) {
        this.c = ry2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        vy2 vy2Var = this.c.a;
        if (vy2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    ty2 ty2Var = vy2Var.l;
                    if (ty2Var != null) {
                        ty2Var.Q(vy2Var.a0, vy2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    rx6.d0(vy2Var.r).d(2, vy2Var.b0, vy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = vy2Var.W;
                    Object obj = vy2Var.b0;
                    String str = vy2Var.Y;
                    ty2 ty2Var2 = vy2Var.l;
                    if (ty2Var2 == null) {
                        return;
                    }
                    ck.J(vy2Var.w, ty2Var2.a(), new lu((Object) ty2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    rx6.d0(vy2Var.r).d(0, vy2Var.b0, vy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    vy2Var.l.J(vy2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    vy2Var.l.m(vy2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    vy2Var.l.D(vy2Var.W);
                }
            } else {
                ty2 ty2Var3 = vy2Var.l;
                if (ty2Var3 != null) {
                    TLRPC.Document document2 = vy2Var.W;
                    String str2 = vy2Var.Y;
                    boolean z = true;
                    Object obj2 = vy2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ty2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            vy2Var.d();
        }
    }
}
