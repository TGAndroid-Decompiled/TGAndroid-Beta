package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class dp9 implements Runnable {
    public final byte a = 0;
    public final ep9 b;
    public final fp9 c;
    public final View d;

    public dp9(ep9 ep9Var, fp9 fp9Var, View view) {
        this.b = ep9Var;
        this.c = fp9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        fp9 fp9Var = this.c;
        ep9 ep9Var = this.b;
        switch (b) {
            case 0:
                ep9Var.getClass();
                if (view != null) {
                    view.post(new dp9(ep9Var, fp9Var, view));
                    return;
                }
                return;
            default:
                if (fp9Var != null) {
                    ep9Var.getClass();
                    z77 z77Var = fp9Var.b;
                    if (z77Var != null) {
                        z77Var.N0 = true;
                    }
                    ArrayList arrayList = fp9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        kte kteVar = (kte) obj;
                        if (kteVar instanceof ep9) {
                            ((ep9) kteVar).x.clear();
                        }
                    }
                } else {
                    ep9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public dp9(ep9 ep9Var, View view, fp9 fp9Var) {
        this.b = ep9Var;
        this.d = view;
        this.c = fp9Var;
    }
}
