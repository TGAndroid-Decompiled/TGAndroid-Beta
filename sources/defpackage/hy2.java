package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hy2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final ly2 c;

    public hy2(ly2 ly2Var, ArrayList arrayList, boolean z) {
        this.c = ly2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        oy2 oy2Var = this.c.a;
        if (oy2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    my2 my2Var = oy2Var.l;
                    if (my2Var != null) {
                        my2Var.y(oy2Var.a0, oy2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    zz6.e0(oy2Var.r).d(2, oy2Var.b0, oy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = oy2Var.W;
                    Object obj = oy2Var.b0;
                    String str = oy2Var.Y;
                    my2 my2Var2 = oy2Var.l;
                    if (my2Var2 == null) {
                        return;
                    }
                    qk.J(oy2Var.w, my2Var2.a(), new yu((Object) my2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    zz6.e0(oy2Var.r).d(0, oy2Var.b0, oy2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    oy2Var.l.q1(oy2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    oy2Var.l.C(oy2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    oy2Var.l.X0(oy2Var.W);
                }
            } else {
                my2 my2Var3 = oy2Var.l;
                if (my2Var3 != null) {
                    TLRPC.Document document2 = oy2Var.W;
                    String str2 = oy2Var.Y;
                    boolean z = true;
                    Object obj2 = oy2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    my2Var3.x(document2, str2, obj2, z, 0, 0);
                }
            }
            oy2Var.d();
        }
    }
}
