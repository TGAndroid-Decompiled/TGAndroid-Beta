package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class fy2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public fy2(ly2 ly2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = ly2Var;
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
                py2 py2Var = ((ly2) obj2).a;
                if (py2Var.w != null && py2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        py2Var.l.z(py2Var.W);
                    } else if (intValue == 1) {
                        py2Var.l.r(py2Var.W);
                    } else if (intValue == 2) {
                        py2Var.l.r(null);
                    } else if (intValue == 3) {
                        py2Var.l.G(py2Var.W);
                    } else if (intValue == 4) {
                        py2Var.l.o(py2Var.W);
                    } else if (intValue == 5) {
                        iw6.d0(py2Var.r).d(2, py2Var.b0, py2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    py2Var.d();
                    return;
                }
                return;
            case 1:
                p71 p71Var = (p71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    p71Var.dismiss();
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

    public fy2(yc9 yc9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = yc9Var;
        this.b = z;
        this.d = runnable;
    }

    public fy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
