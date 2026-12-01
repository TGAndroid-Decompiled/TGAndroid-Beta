package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class up9 implements Runnable {
    public final byte a = 0;
    public final vp9 b;
    public final wp9 c;
    public final View d;

    public up9(vp9 vp9Var, wp9 wp9Var, View view) {
        this.b = vp9Var;
        this.c = wp9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        wp9 wp9Var = this.c;
        vp9 vp9Var = this.b;
        switch (b) {
            case 0:
                vp9Var.getClass();
                if (view != null) {
                    view.post(new up9(vp9Var, wp9Var, view));
                    return;
                }
                return;
            default:
                if (wp9Var != null) {
                    vp9Var.getClass();
                    z77 z77Var = wp9Var.b;
                    if (z77Var != null) {
                        z77Var.N0 = true;
                    }
                    ArrayList arrayList = wp9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        lrb lrbVar = (lrb) obj;
                        if (lrbVar instanceof vp9) {
                            ((vp9) lrbVar).x.clear();
                        }
                    }
                } else {
                    vp9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public up9(vp9 vp9Var, View view, wp9 wp9Var) {
        this.b = vp9Var;
        this.d = view;
        this.c = wp9Var;
    }
}
