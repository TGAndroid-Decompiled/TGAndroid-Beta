package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ss9 implements Runnable {
    public final byte a = 0;
    public final ts9 b;
    public final us9 c;
    public final View d;

    public ss9(ts9 ts9Var, us9 us9Var, View view) {
        this.b = ts9Var;
        this.c = us9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        us9 us9Var = this.c;
        ts9 ts9Var = this.b;
        switch (b) {
            case 0:
                ts9Var.getClass();
                if (view != null) {
                    view.post(new ss9(ts9Var, us9Var, view));
                    return;
                }
                return;
            default:
                if (us9Var != null) {
                    ts9Var.getClass();
                    ca7 ca7Var = us9Var.b;
                    if (ca7Var != null) {
                        ca7Var.N0 = true;
                    }
                    ArrayList arrayList = us9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        vub vubVar = (vub) obj;
                        if (vubVar instanceof ts9) {
                            ((ts9) vubVar).x.clear();
                        }
                    }
                } else {
                    ts9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public ss9(ts9 ts9Var, View view, us9 us9Var) {
        this.b = ts9Var;
        this.d = view;
        this.c = us9Var;
    }
}
