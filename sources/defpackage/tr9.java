package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class tr9 implements Runnable {
    public final byte a = 0;
    public final ur9 b;
    public final vr9 c;
    public final View d;

    public tr9(ur9 ur9Var, vr9 vr9Var, View view) {
        this.b = ur9Var;
        this.c = vr9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        vr9 vr9Var = this.c;
        ur9 ur9Var = this.b;
        switch (b) {
            case 0:
                ur9Var.getClass();
                if (view != null) {
                    view.post(new tr9(ur9Var, vr9Var, view));
                    return;
                }
                return;
            default:
                if (vr9Var != null) {
                    ur9Var.getClass();
                    e97 e97Var = vr9Var.b;
                    if (e97Var != null) {
                        e97Var.N0 = true;
                    }
                    ArrayList arrayList = vr9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        wtb wtbVar = (wtb) obj;
                        if (wtbVar instanceof ur9) {
                            ((ur9) wtbVar).x.clear();
                        }
                    }
                } else {
                    ur9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public tr9(ur9 ur9Var, View view, vr9 vr9Var) {
        this.b = ur9Var;
        this.d = view;
        this.c = vr9Var;
    }
}
