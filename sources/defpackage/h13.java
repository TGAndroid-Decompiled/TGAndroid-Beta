package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class h13 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final l13 c;

    public h13(l13 l13Var, ArrayList arrayList, boolean z) {
        this.c = l13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        p13 p13Var = this.c.a;
        if (p13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    n13 n13Var = p13Var.l;
                    if (n13Var != null) {
                        n13Var.T(p13Var.a0, p13Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    x57.e0(p13Var.r).d(2, p13Var.b0, p13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = p13Var.W;
                    Object obj = p13Var.b0;
                    String str = p13Var.Y;
                    n13 n13Var2 = p13Var.l;
                    if (n13Var2 == null) {
                        return;
                    }
                    el.J(p13Var.w, n13Var2.a(), new ov((Object) n13Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    x57.e0(p13Var.r).d(0, p13Var.b0, p13Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    p13Var.l.O(p13Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    p13Var.l.r(p13Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    p13Var.l.H(p13Var.W);
                }
            } else {
                n13 n13Var3 = p13Var.l;
                if (n13Var3 != null) {
                    TLRPC.Document document2 = p13Var.W;
                    String str2 = p13Var.Y;
                    boolean z = true;
                    Object obj2 = p13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    n13Var3.p(document2, str2, obj2, z, 0, 0);
                }
            }
            p13Var.d();
        }
    }
}
