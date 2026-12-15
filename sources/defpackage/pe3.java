package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class pe3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final ve3 c;

    public pe3(ve3 ve3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ve3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        ve3 ve3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ue3 ue3Var = (ue3) obj;
                    ve3Var.C(ue3Var.a, ue3Var);
                    ve3Var.w.add(ue3Var);
                }
                arrayList.clear();
                ve3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((hh9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    hh9 hh9Var = (hh9) arrayList.get(size3);
                    View view = hh9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ve3Var.y.add(hh9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ve3Var.h()).setStartDelay((hh9Var.b() - i2) * ve3Var.D).setInterpolator(ve3Var.h);
                    animate.setUpdateListener(new ne3(ve3Var, hh9Var, (byte) 1));
                    animate.setListener(new qe3(ve3Var, hh9Var, view, animate)).start();
                }
                arrayList.clear();
                ve3Var.t.remove(arrayList);
                return;
        }
    }
}
