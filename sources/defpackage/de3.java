package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class de3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final je3 c;

    public de3(je3 je3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = je3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        je3 je3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ie3 ie3Var = (ie3) obj;
                    je3Var.C(ie3Var.a, ie3Var);
                    je3Var.w.add(ie3Var);
                }
                arrayList.clear();
                je3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((ig9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    ig9 ig9Var = (ig9) arrayList.get(size3);
                    View view = ig9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    je3Var.y.add(ig9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(je3Var.h()).setStartDelay((ig9Var.b() - i2) * je3Var.D).setInterpolator(je3Var.h);
                    animate.setUpdateListener(new be3(je3Var, ig9Var, (byte) 1));
                    animate.setListener(new ee3(je3Var, ig9Var, view, animate)).start();
                }
                arrayList.clear();
                je3Var.t.remove(arrayList);
                return;
        }
    }
}
