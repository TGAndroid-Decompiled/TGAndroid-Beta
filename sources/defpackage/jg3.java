package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class jg3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final pg3 c;

    public jg3(pg3 pg3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = pg3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        pg3 pg3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    og3 og3Var = (og3) obj;
                    pg3Var.C(og3Var.a, og3Var);
                    pg3Var.w.add(og3Var);
                }
                arrayList.clear();
                pg3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((co9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    co9 co9Var = (co9) arrayList.get(size3);
                    View view = co9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    pg3Var.y.add(co9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(pg3Var.h()).setStartDelay((co9Var.b() - i2) * pg3Var.D).setInterpolator(pg3Var.h);
                    animate.setUpdateListener(new hg3(pg3Var, co9Var, (byte) 1));
                    animate.setListener(new kg3(pg3Var, co9Var, view, animate)).start();
                }
                arrayList.clear();
                pg3Var.t.remove(arrayList);
                return;
        }
    }
}
