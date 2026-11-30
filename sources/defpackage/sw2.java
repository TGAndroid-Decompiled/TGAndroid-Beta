package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sw2 implements View.OnClickListener {
    public final ArrayList a;
    public final boolean b;
    public final ww2 c;

    public sw2(ww2 ww2Var, ArrayList arrayList, boolean z) {
        this.c = ww2Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        ax2 ax2Var = this.c.a;
        if (ax2Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() != 0 && ((Integer) arrayList.get(intValue)).intValue() != 6) {
                if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                    yw2 yw2Var = ax2Var.l;
                    if (yw2Var != null) {
                        yw2Var.P(ax2Var.a0, ax2Var.i);
                    }
                } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                    ot6.d0(ax2Var.r).d(2, ax2Var.b0, ax2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                    TLRPC.Document document = ax2Var.W;
                    Object obj = ax2Var.b0;
                    String str = ax2Var.Y;
                    yw2 yw2Var2 = ax2Var.l;
                    if (yw2Var2 == null) {
                        return;
                    }
                    ij.I(ax2Var.w, yw2Var2.a(), new ot((Object) yw2Var2, (Object) document, obj, str, (byte) 8));
                } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                    ot6.d0(ax2Var.r).d(0, ax2Var.b0, ax2Var.W, (int) (System.currentTimeMillis() / 1000), true);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                    ax2Var.l.K(ax2Var.X);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                    ax2Var.l.m(ax2Var.W);
                } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                    ax2Var.l.D(ax2Var.W);
                }
            } else {
                yw2 yw2Var3 = ax2Var.l;
                if (yw2Var3 != null) {
                    TLRPC.Document document2 = ax2Var.W;
                    String str2 = ax2Var.Y;
                    boolean z = true;
                    Object obj2 = ax2Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    yw2Var3.k(document2, str2, obj2, z, 0, 0);
                }
            }
            ax2Var.d();
        }
    }
}
