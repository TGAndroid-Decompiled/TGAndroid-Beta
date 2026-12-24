package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class id implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public id() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((jz) this.b).c(null);
                return;
            case 1:
                ((v49) this.b).b(view);
                return;
            case 2:
                ((pd0) this.b).b.H();
                return;
            case 3:
                an0 an0Var = (an0) this.b;
                ArrayList arrayList = an0Var.c;
                arrayList.clear();
                for (View view2 = an0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                u22 u22Var = (u22) this.b;
                viewTreeObserver.addOnPreDrawListener(u22Var.a4);
                u22Var.S0(true);
                return;
            case 7:
                ((as2) this.b).a();
                return;
            case 8:
                xw7.e().b((ay2) this.b, 268);
                return;
            case 9:
                ((rh7) this.b).run();
                return;
            case 10:
                ((r35) this.b).l.a();
                return;
            case 11:
                ((nu5) this.b).b.H();
                return;
            case 12:
                ((e58) this.b).f.H();
                return;
            case 13:
                om omVar = ((ie8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    return;
                }
                return;
            case 14:
                yl9 yl9Var = (yl9) this.b;
                om omVar2 = yl9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = yl9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                rn9 rn9Var = (rn9) this.b;
                pn9 pn9Var = rn9Var.d0;
                if (pn9Var != null) {
                    pn9Var.b(rn9Var.c);
                    return;
                }
                return;
            case 16:
                un9 un9Var = (un9) this.b;
                sn9 sn9Var = un9Var.d0;
                if (sn9Var != null) {
                    sn9Var.b(un9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                wma wmaVar = (wma) this.b;
                wmaVar.h.a();
                wmaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((a6b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    y5b y5bVar = (y5b) obj;
                    if (y5bVar.c) {
                        y5bVar.d.H();
                    }
                }
                return;
            default:
                on9 on9Var = (on9) this.b;
                rwc rwcVar = (rwc) on9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) on9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) on9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) on9Var.d).removeOnPreDrawListener(rwcVar);
                        }
                        on9Var.d = null;
                    }
                    on9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(rwcVar);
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
                ((jz) this.b).b(null);
                return;
            case 1:
                ((v49) this.b).o(view);
                return;
            case 2:
                ((pd0) this.b).b.J();
                return;
            case 3:
                ((an0) this.b).c.clear();
                return;
            case 4:
                b41 b41Var = (b41) this.b;
                b41Var.e.removeOnAttachStateChangeListener(this);
                b41Var.c(0L, false);
                return;
            case 5:
                pe1 pe1Var = (pe1) this.b;
                ViewTreeObserver viewTreeObserver = pe1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        pe1Var.O = view.getViewTreeObserver();
                    }
                    pe1Var.O.removeGlobalOnLayoutListener(pe1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                u22 u22Var = (u22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(u22Var.a4);
                u22Var.S0(false);
                return;
            case 7:
                ((as2) this.b).b();
                return;
            case 8:
                xw7.e().n((ay2) this.b, 268);
                return;
            case 9:
                return;
            case 10:
                ((r35) this.b).l.b();
                return;
            case 11:
                ((nu5) this.b).b.J();
                return;
            case 12:
                ((e58) this.b).f.J();
                return;
            case 13:
                om omVar = ((ie8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    return;
                }
                return;
            case 14:
                yl9 yl9Var = (yl9) this.b;
                om omVar2 = yl9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = yl9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                rn9 rn9Var = (rn9) this.b;
                pn9 pn9Var = rn9Var.d0;
                if (pn9Var != null) {
                    pn9Var.o(rn9Var.c);
                    return;
                }
                return;
            case 16:
                un9 un9Var = (un9) this.b;
                sn9 sn9Var = un9Var.d0;
                if (sn9Var != null) {
                    sn9Var.o(un9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((o9a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                wma wmaVar = (wma) this.b;
                wmaVar.h.b();
                wmaVar.n.b();
                return;
            case 19:
                j2b j2bVar = (j2b) this.b;
                ViewTreeObserver viewTreeObserver3 = j2bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        j2bVar.F = view.getViewTreeObserver();
                    }
                    j2bVar.F.removeGlobalOnLayoutListener(j2bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((a6b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y5b) obj).a();
                }
                return;
            default:
                on9 on9Var = (on9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) on9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) on9Var.d).removeOnPreDrawListener((rwc) on9Var.c);
                    }
                    on9Var.d = null;
                    return;
                }
                return;
        }
    }

    public id(Object obj, byte b) {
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
