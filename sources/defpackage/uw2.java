package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uw2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final yw2 c;

    public uw2(yw2 yw2Var, ArrayList arrayList, boolean z) {
        this.c = yw2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        cx2 cx2Var = this.c.a;
        if (cx2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    ax2 ax2Var = cx2Var.l;
                    if (ax2Var != null) {
                        ax2Var.P(cx2Var.a0, cx2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    qu6.d0(cx2Var.r).d(2, cx2Var.b0, cx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = cx2Var.W;
                    Object obj = cx2Var.b0;
                    String str = cx2Var.Y;
                    ax2 ax2Var2 = cx2Var.l;
                    if (ax2Var2 == null) {
                        return;
                    }
                    jj.I(cx2Var.w, ax2Var2.a(), new ot((Object) ax2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    qu6.d0(cx2Var.r).d(0, cx2Var.b0, cx2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    cx2Var.l.K(cx2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    cx2Var.l.m(cx2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    cx2Var.l.D(cx2Var.W);
                }
            } else {
                ax2 ax2Var3 = cx2Var.l;
                if (ax2Var3 != null) {
                    TLRPC.Document document2 = cx2Var.W;
                    String str2 = cx2Var.Y;
                    boolean z = true;
                    Object obj2 = cx2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    ax2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            cx2Var.d();
        }
    }
}
