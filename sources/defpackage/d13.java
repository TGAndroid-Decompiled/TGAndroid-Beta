package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class d13 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public d13(j13 j13Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = j13Var;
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
                n13 n13Var = ((j13) obj2).a;
                if (n13Var.w != null && n13Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        n13Var.l.E(n13Var.W);
                    } else if (intValue == 1) {
                        n13Var.l.w(n13Var.W);
                    } else if (intValue == 2) {
                        n13Var.l.w(null);
                    } else if (intValue == 3) {
                        n13Var.l.K(n13Var.W);
                    } else if (intValue == 4) {
                        n13Var.l.t(n13Var.W);
                    } else if (intValue == 5) {
                        i57.e0(n13Var.r).d(2, n13Var.b0, n13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    n13Var.d();
                    return;
                }
                return;
            case 1:
                r91 r91Var = (r91) obj2;
                Runnable runnable = (Runnable) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    R.presentFragment(new PremiumPreviewFragment(0, str));
                    r91Var.dismiss();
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
                ap8 ap8Var = (ap8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((a1b) ap8Var.b).h.p();
                }
                runnable4.run();
                return;
        }
    }

    public d13(ap8 ap8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = ap8Var;
        this.b = z;
        this.d = runnable;
    }

    public d13(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
