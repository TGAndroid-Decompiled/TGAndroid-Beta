package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class oq9 implements Runnable {
    public final byte a = 0;
    public final pq9 b;
    public final qq9 c;
    public final View d;

    public oq9(pq9 pq9Var, qq9 qq9Var, View view) {
        this.b = pq9Var;
        this.c = qq9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        qq9 qq9Var = this.c;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                pq9Var.getClass();
                if (view != null) {
                    view.post(new oq9(pq9Var, qq9Var, view));
                    return;
                }
                return;
            default:
                if (qq9Var != null) {
                    pq9Var.getClass();
                    s87 s87Var = qq9Var.b;
                    if (s87Var != null) {
                        s87Var.N0 = true;
                    }
                    ArrayList arrayList = qq9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        isb isbVar = (isb) obj;
                        if (isbVar instanceof pq9) {
                            ((pq9) isbVar).x.clear();
                        }
                    }
                } else {
                    pq9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public oq9(pq9 pq9Var, View view, qq9 qq9Var) {
        this.b = pq9Var;
        this.d = view;
        this.c = qq9Var;
    }
}
