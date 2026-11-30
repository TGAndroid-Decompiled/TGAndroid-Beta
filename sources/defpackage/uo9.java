package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class uo9 implements Runnable {
    public final byte a = 0;
    public final vo9 b;
    public final wo9 c;
    public final View d;

    public uo9(vo9 vo9Var, wo9 wo9Var, View view) {
        this.b = vo9Var;
        this.c = wo9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        wo9 wo9Var = this.c;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                vo9Var.getClass();
                if (view != null) {
                    view.post(new uo9(vo9Var, wo9Var, view));
                    return;
                }
                return;
            default:
                if (wo9Var != null) {
                    vo9Var.getClass();
                    a77 a77Var = wo9Var.b;
                    if (a77Var != null) {
                        a77Var.N0 = true;
                    }
                    ArrayList arrayList = wo9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        iqb iqbVar = (iqb) obj;
                        if (iqbVar instanceof vo9) {
                            ((vo9) iqbVar).x.clear();
                        }
                    }
                } else {
                    vo9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public uo9(vo9 vo9Var, View view, wo9 wo9Var) {
        this.b = vo9Var;
        this.d = view;
        this.c = wo9Var;
    }
}
