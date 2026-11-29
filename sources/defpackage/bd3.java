package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class bd3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final hd3 c;

    public bd3(hd3 hd3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = hd3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        hd3 hd3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gd3 gd3Var = (gd3) obj;
                    hd3Var.C(gd3Var.a, gd3Var);
                    hd3Var.w.add(gd3Var);
                }
                arrayList.clear();
                hd3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((xa9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    xa9 xa9Var = (xa9) arrayList.get(size3);
                    View view = xa9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    hd3Var.y.add(xa9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(hd3Var.h()).setStartDelay((xa9Var.b() - i2) * hd3Var.D).setInterpolator(hd3Var.h);
                    animate.setUpdateListener(new zc3(hd3Var, xa9Var, (byte) 1));
                    animate.setListener(new cd3(hd3Var, xa9Var, view, animate)).start();
                }
                arrayList.clear();
                hd3Var.t.remove(arrayList);
                return;
        }
    }
}
