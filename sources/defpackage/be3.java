package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class be3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final he3 c;

    public be3(he3 he3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = he3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        he3 he3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ge3 ge3Var = (ge3) obj;
                    he3Var.C(ge3Var.a, ge3Var);
                    he3Var.w.add(ge3Var);
                }
                arrayList.clear();
                he3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((zf9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    zf9 zf9Var = (zf9) arrayList.get(size3);
                    View view = zf9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    he3Var.y.add(zf9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(he3Var.h()).setStartDelay((zf9Var.b() - i2) * he3Var.D).setInterpolator(he3Var.h);
                    animate.setUpdateListener(new zd3(he3Var, zf9Var, (byte) 1));
                    animate.setListener(new ce3(he3Var, zf9Var, view, animate)).start();
                }
                arrayList.clear();
                he3Var.t.remove(arrayList);
                return;
        }
    }
}
