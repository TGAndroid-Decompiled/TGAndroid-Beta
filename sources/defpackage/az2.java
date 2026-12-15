package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class az2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final ez2 c;

    public az2(ez2 ez2Var, ArrayList arrayList, boolean z) {
        this.c = ez2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        iz2 iz2Var = this.c.a;
        if (iz2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    gz2 gz2Var = iz2Var.l;
                    if (gz2Var != null) {
                        gz2Var.P(iz2Var.a0, iz2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    py6.d0(iz2Var.r).d(2, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = iz2Var.W;
                    Object obj = iz2Var.b0;
                    String str = iz2Var.Y;
                    gz2 gz2Var2 = iz2Var.l;
                    if (gz2Var2 == null) {
                        return;
                    }
                    dk.J(iz2Var.w, gz2Var2.a(), new mu((Object) gz2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    py6.d0(iz2Var.r).d(0, iz2Var.b0, iz2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    iz2Var.l.J(iz2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    iz2Var.l.n(iz2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    iz2Var.l.C(iz2Var.W);
                }
            } else {
                gz2 gz2Var3 = iz2Var.l;
                if (gz2Var3 != null) {
                    TLRPC.Document document2 = iz2Var.W;
                    String str2 = iz2Var.Y;
                    boolean z = true;
                    Object obj2 = iz2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    gz2Var3.l(document2, str2, obj2, z, 0, 0);
                }
            }
            iz2Var.d();
        }
    }
}
