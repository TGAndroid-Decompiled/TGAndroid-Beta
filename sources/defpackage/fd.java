package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class fd implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public fd() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zy) this.b).c(null);
                return;
            case 1:
                ((q09) this.b).b(view);
                return;
            case 2:
                ((ed0) this.b).b.I();
                return;
            case 3:
                rm0 rm0Var = (rm0) this.b;
                ArrayList arrayList = rm0Var.c;
                arrayList.clear();
                for (View view2 = rm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
                    arrayList.add(0, view2);
                    if (!(view2.getParent() instanceof View)) {
                        return;
                    }
                }
                return;
            case 4:
            case 5:
                return;
            case 6:
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                w22 w22Var = (w22) this.b;
                viewTreeObserver.addOnPreDrawListener(w22Var.a4);
                w22Var.S0(true);
                return;
            case 7:
                ((ir2) this.b).a();
                return;
            case 8:
                rt7.e().b((kx2) this.b, 265);
                return;
            case 9:
                ((me7) this.b).run();
                return;
            case 10:
                ((h15) this.b).l.a();
                return;
            case 11:
                ((tr5) this.b).b.I();
                return;
            case 12:
                ((f18) this.b).f.I();
                return;
            case 13:
                cm cmVar = ((ja8) this.b).i;
                if (cmVar != null) {
                    cmVar.a();
                    return;
                }
                return;
            case 14:
                ph9 ph9Var = (ph9) this.b;
                cm cmVar2 = ph9Var.t;
                if (cmVar2 != null) {
                    cmVar2.a();
                }
                cm cmVar3 = ph9Var.u;
                if (cmVar3 != null) {
                    cmVar3.a();
                    return;
                }
                return;
            case 15:
                kj9 kj9Var = (kj9) this.b;
                ij9 ij9Var = kj9Var.b0;
                if (ij9Var != null) {
                    ij9Var.b(kj9Var.c);
                    return;
                }
                return;
            case 16:
                qj9 qj9Var = (qj9) this.b;
                oj9 oj9Var = qj9Var.b0;
                if (oj9Var != null) {
                    oj9Var.b(qj9Var.c);
                    return;
                }
                return;
            case 17:
                tj9 tj9Var = (tj9) this.b;
                rj9 rj9Var = tj9Var.b0;
                if (rj9Var != null) {
                    rj9Var.b(tj9Var.c);
                    return;
                }
                return;
            case 18:
                return;
            case 19:
                iia iiaVar = (iia) this.b;
                iiaVar.h.a();
                iiaVar.n.a();
                return;
            case 20:
                return;
            case 21:
                ArrayList arrayList2 = ((p1b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    n1b n1bVar = (n1b) obj;
                    if (n1bVar.c) {
                        n1bVar.d.I();
                    }
                }
                return;
            default:
                du9 du9Var = (du9) this.b;
                pqc pqcVar = (pqc) du9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) du9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) du9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) du9Var.d).removeOnPreDrawListener(pqcVar);
                        }
                        du9Var.d = null;
                    }
                    du9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(pqcVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zy) this.b).b(null);
                return;
            case 1:
                ((q09) this.b).o(view);
                return;
            case 2:
                ((ed0) this.b).b.K();
                return;
            case 3:
                ((rm0) this.b).c.clear();
                return;
            case 4:
                u31 u31Var = (u31) this.b;
                u31Var.e.removeOnAttachStateChangeListener(this);
                u31Var.c(0L, false);
                return;
            case 5:
                ge1 ge1Var = (ge1) this.b;
                ViewTreeObserver viewTreeObserver = ge1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ge1Var.O = view.getViewTreeObserver();
                    }
                    ge1Var.O.removeGlobalOnLayoutListener(ge1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                w22 w22Var = (w22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(w22Var.a4);
                w22Var.S0(false);
                return;
            case 7:
                ((ir2) this.b).b();
                return;
            case 8:
                rt7.e().n((kx2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((h15) this.b).l.b();
                return;
            case 11:
                ((tr5) this.b).b.K();
                return;
            case 12:
                ((f18) this.b).f.K();
                return;
            case 13:
                cm cmVar = ((ja8) this.b).i;
                if (cmVar != null) {
                    cmVar.b();
                    return;
                }
                return;
            case 14:
                ph9 ph9Var = (ph9) this.b;
                cm cmVar2 = ph9Var.t;
                if (cmVar2 != null) {
                    cmVar2.b();
                }
                cm cmVar3 = ph9Var.u;
                if (cmVar3 != null) {
                    cmVar3.a();
                    return;
                }
                return;
            case 15:
                kj9 kj9Var = (kj9) this.b;
                ij9 ij9Var = kj9Var.b0;
                if (ij9Var != null) {
                    ij9Var.o(kj9Var.c);
                    return;
                }
                return;
            case 16:
                qj9 qj9Var = (qj9) this.b;
                oj9 oj9Var = qj9Var.b0;
                if (oj9Var != null) {
                    oj9Var.o(qj9Var.c);
                    return;
                }
                return;
            case 17:
                tj9 tj9Var = (tj9) this.b;
                rj9 rj9Var = tj9Var.b0;
                if (rj9Var != null) {
                    rj9Var.o(tj9Var.c);
                    return;
                }
                return;
            case 18:
                view.removeCallbacks((Runnable) ((l5a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 19:
                iia iiaVar = (iia) this.b;
                iiaVar.h.b();
                iiaVar.n.b();
                return;
            case 20:
                aya ayaVar = (aya) this.b;
                ViewTreeObserver viewTreeObserver3 = ayaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        ayaVar.F = view.getViewTreeObserver();
                    }
                    ayaVar.F.removeGlobalOnLayoutListener(ayaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 21:
                ArrayList arrayList = ((p1b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((n1b) obj).a();
                }
                return;
            default:
                du9 du9Var = (du9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) du9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) du9Var.d).removeOnPreDrawListener((pqc) du9Var.c);
                    }
                    du9Var.d = null;
                    return;
                }
                return;
        }
    }

    public fd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
