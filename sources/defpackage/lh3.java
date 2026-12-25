package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class lh3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final rh3 c;

    public lh3(rh3 rh3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = rh3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        rh3 rh3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qh3 qh3Var = (qh3) obj;
                    rh3Var.C(qh3Var.a, qh3Var);
                    rh3Var.w.add(qh3Var);
                }
                arrayList.clear();
                rh3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((vo9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    vo9 vo9Var = (vo9) arrayList.get(size3);
                    View view = vo9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    rh3Var.y.add(vo9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(rh3Var.h()).setStartDelay((vo9Var.b() - i2) * rh3Var.D).setInterpolator(rh3Var.h);
                    animate.setUpdateListener(new jh3(rh3Var, vo9Var, (byte) 1));
                    animate.setListener(new mh3(rh3Var, vo9Var, view, animate)).start();
                }
                arrayList.clear();
                rh3Var.t.remove(arrayList);
                return;
        }
    }
}
