package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class qw2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public qw2(ww2 ww2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ww2Var;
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
                ax2 ax2Var = ((ww2) obj2).a;
                if (ax2Var.w != null && ax2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        ax2Var.l.z(ax2Var.W);
                    } else if (intValue == 1) {
                        ax2Var.l.s(ax2Var.W);
                    } else if (intValue == 2) {
                        ax2Var.l.s(null);
                    } else if (intValue == 3) {
                        ax2Var.l.G(ax2Var.W);
                    } else if (intValue == 4) {
                        ax2Var.l.o(ax2Var.W);
                    } else if (intValue == 5) {
                        ot6.d0(ax2Var.r).d(2, ax2Var.b0, ax2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    ax2Var.d();
                    return;
                }
                return;
            case 1:
                r61 r61Var = (r61) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    r61Var.dismiss();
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
                us8 us8Var = (us8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((sla) us8Var.b).J.p();
                }
                runnable4.run();
                return;
        }
    }

    public qw2(us8 us8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = us8Var;
        this.b = z;
        this.d = runnable;
    }

    public qw2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
