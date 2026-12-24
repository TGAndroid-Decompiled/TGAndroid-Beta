package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class r2a implements Runnable {
    public final byte a = 0;
    public final s2a b;
    public final t2a c;
    public final View d;

    public r2a(s2a s2aVar, t2a t2aVar, View view) {
        this.b = s2aVar;
        this.c = t2aVar;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        t2a t2aVar = this.c;
        s2a s2aVar = this.b;
        switch (b) {
            case 0:
                s2aVar.getClass();
                if (view != null) {
                    view.post(new r2a(s2aVar, t2aVar, view));
                    return;
                }
                return;
            default:
                if (t2aVar != null) {
                    s2aVar.getClass();
                    fi7 fi7Var = t2aVar.b;
                    if (fi7Var != null) {
                        fi7Var.N0 = true;
                    }
                    ArrayList arrayList = t2aVar.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        w6c w6cVar = (w6c) obj;
                        if (w6cVar instanceof s2a) {
                            ((s2a) w6cVar).x.clear();
                        }
                    }
                } else {
                    s2aVar.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public r2a(s2a s2aVar, View view, t2a t2aVar) {
        this.b = s2aVar;
        this.d = view;
        this.c = t2aVar;
    }
}
