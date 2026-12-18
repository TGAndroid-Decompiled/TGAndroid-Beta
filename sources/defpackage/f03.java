package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f03 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final j03 c;

    public f03(j03 j03Var, ArrayList arrayList, boolean z) {
        this.c = j03Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        n03 n03Var = this.c.a;
        if (n03Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    l03 l03Var = n03Var.l;
                    if (l03Var != null) {
                        l03Var.T(n03Var.a0, n03Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    l47.d0(n03Var.r).d(2, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = n03Var.W;
                    Object obj = n03Var.b0;
                    String str = n03Var.Y;
                    l03 l03Var2 = n03Var.l;
                    if (l03Var2 == null) {
                        return;
                    }
                    ek.J(n03Var.w, l03Var2.a(), new ou((Object) l03Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    l47.d0(n03Var.r).d(0, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    n03Var.l.O(n03Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    n03Var.l.r(n03Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    n03Var.l.H(n03Var.W);
                }
            } else {
                l03 l03Var3 = n03Var.l;
                if (l03Var3 != null) {
                    TLRPC.Document document2 = n03Var.W;
                    String str2 = n03Var.Y;
                    boolean z = true;
                    Object obj2 = n03Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    l03Var3.p(document2, str2, obj2, z, 0, 0);
                }
            }
            n03Var.d();
        }
    }
}
