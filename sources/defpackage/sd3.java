package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class sd3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final yd3 c;

    public sd3(yd3 yd3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = yd3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        yd3 yd3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xd3 xd3Var = (xd3) obj;
                    yd3Var.C(xd3Var.a, xd3Var);
                    yd3Var.w.add(xd3Var);
                }
                arrayList.clear();
                yd3Var.u.remove(arrayList);
                return;
            default:
                int i2 = Integer.MAX_VALUE;
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    i2 = Math.min(i2, ((pd9) arrayList.get(size2)).b());
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    pd9 pd9Var = (pd9) arrayList.get(size3);
                    View view = pd9Var.a;
                    ViewPropertyAnimator animate = view.animate();
                    yd3Var.y.add(pd9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(yd3Var.h()).setStartDelay((pd9Var.b() - i2) * yd3Var.D).setInterpolator(yd3Var.h);
                    animate.setUpdateListener(new qd3(yd3Var, pd9Var, (byte) 1));
                    animate.setListener(new td3(yd3Var, pd9Var, view, animate)).start();
                }
                arrayList.clear();
                yd3Var.t.remove(arrayList);
                return;
        }
    }
}
