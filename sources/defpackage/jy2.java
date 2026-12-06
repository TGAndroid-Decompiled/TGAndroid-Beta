package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class jy2 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public jy2(py2 py2Var, ArrayList arrayList, boolean z) {
        this.a = (byte) 0;
        this.c = py2Var;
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
                ty2 ty2Var = ((py2) obj2).a;
                if (ty2Var.w != null && ty2Var.l != null) {
                    int intValue = ((Integer) arrayList.get(((Integer) view.getTag()).intValue())).intValue();
                    if (intValue == 0) {
                        ty2Var.l.y(ty2Var.W);
                    } else if (intValue == 1) {
                        ty2Var.l.r(ty2Var.W);
                    } else if (intValue == 2) {
                        ty2Var.l.r(null);
                    } else if (intValue == 3) {
                        ty2Var.l.G(ty2Var.W);
                    } else if (intValue == 4) {
                        ty2Var.l.o(ty2Var.W);
                    } else if (intValue == 5) {
                        yw6.d0(ty2Var.r).d(2, ty2Var.b0, ty2Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
                    }
                    ty2Var.d();
                    return;
                }
                return;
            case 1:
                u71 u71Var = (u71) obj2;
                Runnable runnable = (Runnable) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    if (z) {
                        str = "lastseen";
                    } else {
                        str = "readtime";
                    }
                    Q.presentFragment(new PremiumPreviewFragment(0, str));
                    u71Var.dismiss();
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
                sg9 sg9Var = (sg9) obj2;
                Runnable runnable4 = (Runnable) obj;
                if (z) {
                    ((oqa) sg9Var.b).J.p();
                }
                runnable4.run();
                return;
        }
    }

    public jy2(sg9 sg9Var, boolean z, Runnable runnable) {
        this.a = (byte) 3;
        this.c = sg9Var;
        this.b = z;
        this.d = runnable;
    }

    public jy2(boolean z, Object obj, Runnable runnable, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = runnable;
    }
}
