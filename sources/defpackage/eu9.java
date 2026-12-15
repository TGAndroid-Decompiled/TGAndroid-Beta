package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class eu9 implements Runnable {
    public final byte a = 0;
    public final fu9 b;
    public final gu9 c;
    public final View d;

    public eu9(fu9 fu9Var, gu9 gu9Var, View view) {
        this.b = fu9Var;
        this.c = gu9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        gu9 gu9Var = this.c;
        fu9 fu9Var = this.b;
        switch (b) {
            case 0:
                fu9Var.getClass();
                if (view != null) {
                    view.post(new eu9(fu9Var, gu9Var, view));
                    return;
                }
                return;
            default:
                if (gu9Var != null) {
                    fu9Var.getClass();
                    db7 db7Var = gu9Var.b;
                    if (db7Var != null) {
                        db7Var.N0 = true;
                    }
                    ArrayList arrayList = gu9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        twb twbVar = (twb) obj;
                        if (twbVar instanceof fu9) {
                            ((fu9) twbVar).x.clear();
                        }
                    }
                } else {
                    fu9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public eu9(fu9 fu9Var, View view, gu9 gu9Var) {
        this.b = fu9Var;
        this.d = view;
        this.c = gu9Var;
    }
}
