package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class lx2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public lx2(rx2 rx2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = rx2Var;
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
                vx2 vx2Var = ((rx2) obj2).a;
                if (vx2Var.w != null && vx2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        vx2Var.l.z(vx2Var.W);
                    } else if (intValue == 1) {
                        vx2Var.l.r(vx2Var.W);
                    } else if (intValue == 2) {
                        vx2Var.l.r(null);
                    } else if (intValue == 3) {
                        vx2Var.l.F(vx2Var.W);
                    } else if (intValue == 4) {
                        vx2Var.l.o(vx2Var.W);
                    } else if (intValue == 5) {
                        ov6.d0(vx2Var.r).d(2, vx2Var.b0, vx2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    vx2Var.d();
                    return;
                }
                return;
            case 1:
                c71 c71Var = (c71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    c71Var.dismiss();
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
                wm8 wm8Var = (wm8) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((eoa) wm8Var.b).J.p();
                }
                runnable4.run();
                return;
        }
    }

    public lx2(wm8 wm8Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = wm8Var;
        this.b = z;
        this.d = runnable;
    }

    public lx2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
