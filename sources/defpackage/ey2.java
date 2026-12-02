package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class ey2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ey2(ky2 ky2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ky2Var;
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
                oy2 oy2Var = ((ky2) obj2).a;
                if (oy2Var.w != null && oy2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        oy2Var.l.z(oy2Var.W);
                    } else if (intValue == 1) {
                        oy2Var.l.r(oy2Var.W);
                    } else if (intValue == 2) {
                        oy2Var.l.r(null);
                    } else if (intValue == 3) {
                        oy2Var.l.G(oy2Var.W);
                    } else if (intValue == 4) {
                        oy2Var.l.o(oy2Var.W);
                    } else if (intValue == 5) {
                        hw6.d0(oy2Var.r).d(2, oy2Var.b0, oy2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    oy2Var.d();
                    return;
                }
                return;
            case 1:
                o71 o71Var = (o71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    o71Var.dismiss();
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
                yc9 yc9Var = (yc9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((uoa) yc9Var.b).J.p();
                }
                runnable4.run();
                return;
        }
    }

    public ey2(yc9 yc9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = yc9Var;
        this.b = z;
        this.d = runnable;
    }

    public ey2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
