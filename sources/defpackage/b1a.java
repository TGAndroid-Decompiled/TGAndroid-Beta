package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class b1a implements Runnable {
    public final byte a = 0;
    public final c1a b;
    public final d1a c;
    public final View d;

    public b1a(c1a c1aVar, d1a d1aVar, View view) {
        this.b = c1aVar;
        this.c = d1aVar;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        d1a d1aVar = this.c;
        c1a c1aVar = this.b;
        switch (b) {
            case 0:
                c1aVar.getClass();
                if (view != null) {
                    view.post(new b1a(c1aVar, d1aVar, view));
                    return;
                }
                return;
            default:
                if (d1aVar != null) {
                    c1aVar.getClass();
                    ug7 ug7Var = d1aVar.b;
                    if (ug7Var != null) {
                        ug7Var.N0 = true;
                    }
                    ArrayList arrayList = d1aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        u4c u4cVar = (u4c) obj;
                        if (u4cVar instanceof c1a) {
                            ((c1a) u4cVar).x.clear();
                        }
                    }
                } else {
                    c1aVar.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public b1a(c1a c1aVar, View view, d1a d1aVar) {
        this.b = c1aVar;
        this.d = view;
        this.c = d1aVar;
    }
}
