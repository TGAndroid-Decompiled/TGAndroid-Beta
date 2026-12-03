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
        py2 py2Var = this.c.a;
        if (py2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    ny2 ny2Var = py2Var.l;
                    if (ny2Var != null) {
                        ny2Var.Q(py2Var.a0, py2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    iw6.d0(py2Var.r).d(2, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = py2Var.W;
                    Object obj = py2Var.b0;
                    String str = py2Var.Y;
                    ny2 ny2Var2 = py2Var.l;
                    if (ny2Var2 == null) {
                        return;
                    }
                    rj.J(py2Var.w, ny2Var2.a(), new bu((Object) ny2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    iw6.d0(py2Var.r).d(0, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    py2Var.l.K(py2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    py2Var.l.m(py2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    py2Var.l.C(py2Var.W);
                }
            } else {
                ny2 ny2Var3 = py2Var.l;
                if (ny2Var3 != null) {
                    TLRPC.Document document2 = py2Var.W;
                    String str2 = py2Var.Y;
                    boolean z = true;
                    Object obj2 = py2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ny2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            py2Var.d();
        }
    }
}
