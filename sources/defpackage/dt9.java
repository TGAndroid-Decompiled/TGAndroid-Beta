package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class dt9 implements Runnable {
    public final byte a = 0;
    public final et9 b;
    public final ft9 c;
    public final View d;

    public dt9(et9 et9Var, ft9 ft9Var, View view) {
        this.b = et9Var;
        this.c = ft9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        ft9 ft9Var = this.c;
        et9 et9Var = this.b;
        switch (b) {
            case 0:
                et9Var.getClass();
                if (view != null) {
                    view.post(new dt9(et9Var, ft9Var, view));
                    return;
                }
                return;
            default:
                if (ft9Var != null) {
                    et9Var.getClass();
                    xa7 xa7Var = ft9Var.b;
                    if (xa7Var != null) {
                        xa7Var.N0 = true;
                    }
                    ArrayList arrayList = ft9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        mhe mheVar = (mhe) obj;
                        if (mheVar instanceof et9) {
                            ((et9) mheVar).x.clear();
                        }
                    }
                } else {
                    et9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public dt9(et9 et9Var, View view, ft9 ft9Var) {
        this.b = et9Var;
        this.d = view;
        this.c = ft9Var;
    }
}
