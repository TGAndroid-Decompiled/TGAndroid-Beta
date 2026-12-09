package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qy2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final uy2 c;

    public qy2(uy2 uy2Var, ArrayList arrayList, boolean z) {
        this.c = uy2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        yy2 yy2Var = this.c.a;
        if (yy2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    wy2 wy2Var = yy2Var.l;
                    if (wy2Var != null) {
                        wy2Var.P(yy2Var.a0, yy2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    dy6.d0(yy2Var.r).d(2, yy2Var.b0, yy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = yy2Var.W;
                    Object obj = yy2Var.b0;
                    String str = yy2Var.Y;
                    wy2 wy2Var2 = yy2Var.l;
                    if (wy2Var2 == null) {
                        return;
                    }
                    dk.J(yy2Var.w, wy2Var2.a(), new lu((Object) wy2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    dy6.d0(yy2Var.r).d(0, yy2Var.b0, yy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    yy2Var.l.J(yy2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    yy2Var.l.m(yy2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    yy2Var.l.D(yy2Var.W);
                }
            } else {
                wy2 wy2Var3 = yy2Var.l;
                if (wy2Var3 != null) {
                    TLRPC.Document document2 = yy2Var.W;
                    String str2 = yy2Var.Y;
                    boolean z = true;
                    Object obj2 = yy2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    wy2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            yy2Var.d();
        }
    }
}
