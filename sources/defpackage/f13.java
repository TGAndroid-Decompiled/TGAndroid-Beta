package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class f13 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final j13 c;

    public f13(j13 j13Var, ArrayList arrayList, boolean z) {
        this.c = j13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        n13 n13Var = this.c.a;
        if (n13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    l13 l13Var = n13Var.l;
                    if (l13Var != null) {
                        l13Var.T(n13Var.a0, n13Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    i57.e0(n13Var.r).d(2, n13Var.b0, n13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = n13Var.W;
                    Object obj = n13Var.b0;
                    String str = n13Var.Y;
                    l13 l13Var2 = n13Var.l;
                    if (l13Var2 == null) {
                        return;
                    }
                    el.J(n13Var.w, l13Var2.a(), new ov((Object) l13Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    i57.e0(n13Var.r).d(0, n13Var.b0, n13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    n13Var.l.O(n13Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    n13Var.l.r(n13Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    n13Var.l.H(n13Var.W);
                }
            } else {
                l13 l13Var3 = n13Var.l;
                if (l13Var3 != null) {
                    TLRPC.Document document2 = n13Var.W;
                    String str2 = n13Var.Y;
                    boolean z = true;
                    Object obj2 = n13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    l13Var3.p(document2, str2, obj2, z, 0, 0);
                }
            }
            n13Var.d();
        }
    }
}
