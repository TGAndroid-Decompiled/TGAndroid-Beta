package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class k2a implements Runnable {
    public final byte a = 0;
    public final l2a b;
    public final m2a c;
    public final View d;

    public k2a(l2a l2aVar, m2a m2aVar, View view) {
        this.b = l2aVar;
        this.c = m2aVar;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        m2a m2aVar = this.c;
        l2a l2aVar = this.b;
        switch (b) {
            case 0:
                l2aVar.getClass();
                if (view != null) {
                    view.post(new k2a(l2aVar, m2aVar, view));
                    return;
                }
                return;
            default:
                if (m2aVar != null) {
                    l2aVar.getClass();
                    vh7 vh7Var = m2aVar.b;
                    if (vh7Var != null) {
                        vh7Var.N0 = true;
                    }
                    ArrayList arrayList = m2aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        aqd aqdVar = (aqd) obj;
                        if (aqdVar instanceof l2a) {
                            ((l2a) aqdVar).x.clear();
                        }
                    }
                } else {
                    l2aVar.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public k2a(l2a l2aVar, View view, m2a m2aVar) {
        this.b = l2aVar;
        this.d = view;
        this.c = m2aVar;
    }
}
