package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class px2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final tx2 c;

    public px2(tx2 tx2Var, ArrayList arrayList, boolean z) {
        this.c = tx2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        xx2 xx2Var = this.c.a;
        if (xx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    vx2 vx2Var = xx2Var.l;
                    if (vx2Var != null) {
                        vx2Var.Q(xx2Var.a0, xx2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    iu6.d0(xx2Var.r).d(2, xx2Var.b0, xx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = xx2Var.W;
                    Object obj = xx2Var.b0;
                    String str = xx2Var.Y;
                    vx2 vx2Var2 = xx2Var.l;
                    if (vx2Var2 == null) {
                        return;
                    }
                    jk.I(xx2Var.w, vx2Var2.a(), new ou((Object) vx2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    iu6.d0(xx2Var.r).d(0, xx2Var.b0, xx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    xx2Var.l.K(xx2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    xx2Var.l.n(xx2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    xx2Var.l.E(xx2Var.W);
                }
            } else {
                vx2 vx2Var3 = xx2Var.l;
                if (vx2Var3 != null) {
                    TLRPC.Document document2 = xx2Var.W;
                    String str2 = xx2Var.Y;
                    boolean z = true;
                    Object obj2 = xx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    vx2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            xx2Var.d();
        }
    }
}
