package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class le3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final re3 c;

    public le3(re3 re3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = re3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        re3 re3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qe3 qe3Var = (qe3) obj;
                    re3Var.C(qe3Var.a, qe3Var);
                    re3Var.w.add(qe3Var);
                }
                arrayList.clear();
                re3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((ci9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    ci9 ci9Var = (ci9) arrayList.get(size3);
                    View view = ci9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    re3Var.y.add(ci9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(re3Var.h()).setStartDelay((ci9Var.b() - i2) * re3Var.D).setInterpolator(re3Var.h);
                    animate.setUpdateListener(new je3(re3Var, ci9Var, (byte) 1));
                    animate.setListener(new me3(re3Var, ci9Var, view, animate)).start();
                }
                arrayList.clear();
                re3Var.t.remove(arrayList);
                return;
        }
    }
}
