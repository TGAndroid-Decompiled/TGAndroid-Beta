package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
public final class td3 implements Runnable {
    public final byte a;
    public final ArrayList b;
    public final zd3 c;

    public td3(zd3 zd3Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = zd3Var;
        this.b = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        zd3 zd3Var = this.c;
        switch (b) {
            case 0:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yd3 yd3Var = (yd3) obj;
                    zd3Var.C(yd3Var.a, yd3Var);
                    zd3Var.w.add(yd3Var);
                }
                arrayList.clear();
                zd3Var.u.remove(arrayList);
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
                    zd3Var.y.add(pd9Var);
                    animate.alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(zd3Var.h()).setStartDelay((pd9Var.b() - i2) * zd3Var.D).setInterpolator(zd3Var.h);
                    animate.setUpdateListener(new rd3(zd3Var, pd9Var, (byte) 1));
                    animate.setListener(new ud3(zd3Var, pd9Var, view, animate)).start();
                }
                arrayList.clear();
                zd3Var.t.remove(arrayList);
                return;
        }
    }
}
