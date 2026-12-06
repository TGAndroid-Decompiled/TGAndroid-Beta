package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class es9 implements Runnable {
    public final byte a = 0;
    public final fs9 b;
    public final gs9 c;
    public final View d;

    public es9(fs9 fs9Var, gs9 gs9Var, View view) {
        this.b = fs9Var;
        this.c = gs9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        gs9 gs9Var = this.c;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                fs9Var.getClass();
                if (view != null) {
                    view.post(new es9(fs9Var, gs9Var, view));
                    return;
                }
                return;
            default:
                if (gs9Var != null) {
                    fs9Var.getClass();
                    k97 k97Var = gs9Var.b;
                    if (k97Var != null) {
                        k97Var.N0 = true;
                    }
                    ArrayList arrayList = gs9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        dub dubVar = (dub) obj;
                        if (dubVar instanceof fs9) {
                            ((fs9) dubVar).x.clear();
                        }
                    }
                } else {
                    fs9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public es9(fs9 fs9Var, View view, gs9 gs9Var) {
        this.b = fs9Var;
        this.d = view;
        this.c = gs9Var;
    }
}
