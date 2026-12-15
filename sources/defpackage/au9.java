package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class au9 implements Runnable {
    public final byte a = 0;
    public final bu9 b;
    public final cu9 c;
    public final View d;

    public au9(bu9 bu9Var, cu9 cu9Var, View view) {
        this.b = bu9Var;
        this.c = cu9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        cu9 cu9Var = this.c;
        bu9 bu9Var = this.b;
        switch (b) {
            case 0:
                bu9Var.getClass();
                if (view != null) {
                    view.post(new au9(bu9Var, cu9Var, view));
                    return;
                }
                return;
            default:
                if (cu9Var != null) {
                    bu9Var.getClass();
                    ab7 ab7Var = cu9Var.b;
                    if (ab7Var != null) {
                        ab7Var.N0 = true;
                    }
                    ArrayList arrayList = cu9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        pwb pwbVar = (pwb) obj;
                        if (pwbVar instanceof bu9) {
                            ((bu9) pwbVar).x.clear();
                        }
                    }
                } else {
                    bu9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public au9(bu9 bu9Var, View view, cu9 cu9Var) {
        this.b = bu9Var;
        this.d = view;
        this.c = cu9Var;
    }
}
