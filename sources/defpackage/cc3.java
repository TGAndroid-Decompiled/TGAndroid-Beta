package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class cc3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final ic3 c;

    public cc3(ic3 ic3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ic3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        ic3 ic3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hc3 hc3Var = (hc3) obj;
                    ic3Var.C(hc3Var.a, hc3Var);
                    ic3Var.w.add(hc3Var);
                }
                arrayList.clear();
                ic3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((na9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    na9 na9Var = (na9) arrayList.get(size3);
                    View view = na9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ic3Var.y.add(na9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ic3Var.h()).setStartDelay((na9Var.b() - i2) * ic3Var.D).setInterpolator(ic3Var.h);
                    animate.setUpdateListener(new ac3(ic3Var, na9Var, (byte) 1));
                    animate.setListener(new dc3(ic3Var, na9Var, view, animate)).start();
                }
                arrayList.clear();
                ic3Var.t.remove(arrayList);
                return;
        }
    }
}
