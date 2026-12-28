package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class ke3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final qe3 c;

    public ke3(qe3 qe3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = qe3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        qe3 qe3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    pe3 pe3Var = (pe3) obj;
                    qe3Var.C(pe3Var.a, pe3Var);
                    qe3Var.w.add(pe3Var);
                }
                arrayList.clear();
                qe3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((kg9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    kg9 kg9Var = (kg9) arrayList.get(size3);
                    View view = kg9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    qe3Var.y.add(kg9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(qe3Var.h()).setStartDelay((kg9Var.b() - i2) * qe3Var.D).setInterpolator(qe3Var.h);
                    animate.setUpdateListener(new ie3(qe3Var, kg9Var, (byte) 1));
                    animate.setListener(new le3(qe3Var, kg9Var, view, animate)).start();
                }
                arrayList.clear();
                qe3Var.t.remove(arrayList);
                return;
        }
    }
}
