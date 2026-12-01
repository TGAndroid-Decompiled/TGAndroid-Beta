package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nx2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final rx2 c;

    public nx2(rx2 rx2Var, ArrayList arrayList, boolean z) {
        this.c = rx2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        vx2 vx2Var = this.c.a;
        if (vx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    tx2 tx2Var = vx2Var.l;
                    if (tx2Var != null) {
                        tx2Var.Q(vx2Var.a0, vx2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    ov6.d0(vx2Var.r).d(2, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = vx2Var.W;
                    Object obj = vx2Var.b0;
                    String str = vx2Var.Y;
                    tx2 tx2Var2 = vx2Var.l;
                    if (tx2Var2 == null) {
                        return;
                    }
                    ij.J(vx2Var.w, tx2Var2.a(), new nt((Object) tx2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    ov6.d0(vx2Var.r).d(0, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    vx2Var.l.K(vx2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    vx2Var.l.m(vx2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    vx2Var.l.C(vx2Var.W);
                }
            } else {
                tx2 tx2Var3 = vx2Var.l;
                if (tx2Var3 != null) {
                    TLRPC.Document document2 = vx2Var.W;
                    String str2 = vx2Var.Y;
                    boolean z = true;
                    Object obj2 = vx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    tx2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            vx2Var.d();
        }
    }
}
