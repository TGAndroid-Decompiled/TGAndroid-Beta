package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class uc3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final ad3 c;

    public uc3(ad3 ad3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = ad3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        ad3 ad3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zc3 zc3Var = (zc3) obj;
                    ad3Var.C(zc3Var.a, zc3Var);
                    ad3Var.w.add(zc3Var);
                }
                arrayList.clear();
                ad3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((rc9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    rc9 rc9Var = (rc9) arrayList.get(size3);
                    View view = rc9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    ad3Var.y.add(rc9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(ad3Var.h()).setStartDelay((rc9Var.b() - i2) * ad3Var.D).setInterpolator(ad3Var.h);
                    animate.setUpdateListener(new sc3(ad3Var, rc9Var, (byte) 1));
                    animate.setListener(new vc3(ad3Var, rc9Var, view, animate)).start();
                }
                arrayList.clear();
                ad3Var.t.remove(arrayList);
                return;
        }
    }
}
