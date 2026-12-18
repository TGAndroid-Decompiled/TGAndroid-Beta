package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class d03 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public d03(j03 j03Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = j03Var;
        this.d = arrayList;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                n03 n03Var = ((j03) obj2).a;
                if (n03Var.w != null && n03Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        n03Var.l.E(n03Var.W);
                    } else if (intValue == 1) {
                        n03Var.l.w(n03Var.W);
                    } else if (intValue == 2) {
                        n03Var.l.w(null);
                    } else if (intValue == 3) {
                        n03Var.l.J(n03Var.W);
                    } else if (intValue == 4) {
                        n03Var.l.t(n03Var.W);
                    } else if (intValue == 5) {
                        l47.d0(n03Var.r).d(2, n03Var.b0, n03Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    n03Var.d();
                    return;
                }
                return;
            case 1:
                t81 t81Var = (t81) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    t81Var.dismiss();
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Runnable runnable2 = (Runnable) obj2;
                Runnable runnable3 = (Runnable) obj;
                if (!z) {
                    runnable2 = runnable3;
                }
                runnable2.run();
                return;
            default:
                pf9 pf9Var = (pf9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((m0b) pf9Var.b).h.p();
                }
                runnable4.run();
                return;
        }
    }

    public d03(pf9 pf9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = pf9Var;
        this.b = z;
        this.d = runnable;
    }

    public d03(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
