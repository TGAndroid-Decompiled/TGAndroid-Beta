package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class nn9 implements Runnable {
    public final byte a = 0;
    public final on9 b;
    public final pn9 c;
    public final View d;

    public nn9(on9 on9Var, pn9 pn9Var, View view) {
        this.b = on9Var;
        this.c = pn9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        pn9 pn9Var = this.c;
        on9 on9Var = this.b;
        switch (b) {
            case 0:
                on9Var.getClass();
                if (view != null) {
                    view.post(new nn9(on9Var, pn9Var, view));
                    return;
                }
                return;
            default:
                if (pn9Var != null) {
                    on9Var.getClass();
                    y57 y57Var = pn9Var.b;
                    if (y57Var != null) {
                        y57Var.N0 = true;
                    }
                    ArrayList arrayList = pn9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        apb apbVar = (apb) obj;
                        if (apbVar instanceof on9) {
                            ((on9) apbVar).x.clear();
                        }
                    }
                } else {
                    on9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public nn9(on9 on9Var, View view, pn9 pn9Var) {
        this.b = on9Var;
        this.d = view;
        this.c = pn9Var;
    }
}
