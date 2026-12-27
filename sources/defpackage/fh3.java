package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class fh3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final lh3 c;

    public fh3(lh3 lh3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = lh3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        lh3 lh3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kh3 kh3Var = (kh3) obj;
                    lh3Var.C(kh3Var.a, kh3Var);
                    lh3Var.w.add(kh3Var);
                }
                arrayList.clear();
                lh3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((pp9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    pp9 pp9Var = (pp9) arrayList.get(size3);
                    View view = pp9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    lh3Var.y.add(pp9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(lh3Var.h()).setStartDelay((pp9Var.b() - i2) * lh3Var.D).setInterpolator(lh3Var.h);
                    animate.setUpdateListener(new dh3(lh3Var, pp9Var, (byte) 1));
                    animate.setListener(new gh3(lh3Var, pp9Var, view, animate)).start();
                }
                arrayList.clear();
                lh3Var.t.remove(arrayList);
                return;
        }
    }
}
