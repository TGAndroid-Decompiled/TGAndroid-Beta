package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
public final class ed implements View.OnAttachStateChangeListener {
    public final byte a;
    public Object b;

    public ed() {
        this.a = (byte) 8;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((yy) this.b).c(null);
                return;
            case 1:
                ((iz8) this.b).b(view);
                return;
            case 2:
                ((dd0) this.b).b.I();
                return;
            case 3:
                qm0 qm0Var = (qm0) this.b;
                ArrayList arrayList = qm0Var.c;
                arrayList.clear();
                for (View view2 = qm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ((hr2) this.b).a();
                return;
            case 8:
                es7.e().b((kx2) this.b, 263);
                return;
            case 9:
                ((he7) this.b).run();
                return;
            case 10:
                ((y05) this.b).l.a();
                return;
            case 11:
                ((lr5) this.b).b.I();
                return;
            case 12:
                ((yz7) this.b).f.I();
                return;
            case 13:
                bm bmVar = ((b98) this.b).i;
                if (bmVar != null) {
                    bmVar.a();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                bm bmVar2 = kg9Var.t;
                if (bmVar2 != null) {
                    bmVar2.a();
                }
                bm bmVar3 = kg9Var.u;
                if (bmVar3 != null) {
                    bmVar3.a();
                    return;
                }
                return;
            case 15:
                ei9 ei9Var = (ei9) this.b;
                ci9 ci9Var = ei9Var.b0;
                if (ci9Var != null) {
                    ci9Var.b(ei9Var.c);
                    return;
                }
                return;
            case 16:
                ki9 ki9Var = (ki9) this.b;
                ii9 ii9Var = ki9Var.b0;
                if (ii9Var != null) {
                    ii9Var.b(ki9Var.c);
                    return;
                }
                return;
            case 17:
                ni9 ni9Var = (ni9) this.b;
                li9 li9Var = ni9Var.b0;
                if (li9Var != null) {
                    li9Var.b(ni9Var.c);
                    return;
                }
                return;
            case 18:
                return;
            case 19:
                bha bhaVar = (bha) this.b;
                bhaVar.h.a();
                bhaVar.n.a();
                return;
            case 20:
                return;
            case 21:
                ArrayList arrayList2 = ((c0b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    a0b a0bVar = (a0b) obj;
                    if (a0bVar.c) {
                        a0bVar.d.I();
                    }
                }
                return;
            default:
                ys9 ys9Var = (ys9) this.b;
                zoc zocVar = (zoc) ys9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) ys9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) ys9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) ys9Var.d).removeOnPreDrawListener(zocVar);
                        }
                        ys9Var.d = null;
                    }
                    ys9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(zocVar);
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
                ((yy) this.b).b(null);
                return;
            case 1:
                ((iz8) this.b).o(view);
                return;
            case 2:
                ((dd0) this.b).b.K();
                return;
            case 3:
                ((qm0) this.b).c.clear();
                return;
            case 4:
                t31 t31Var = (t31) this.b;
                t31Var.e.removeOnAttachStateChangeListener(this);
                t31Var.c(0L, false);
                return;
            case 5:
                fe1 fe1Var = (fe1) this.b;
                ViewTreeObserver viewTreeObserver = fe1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        fe1Var.O = view.getViewTreeObserver();
                    }
                    fe1Var.O.removeGlobalOnLayoutListener(fe1Var.r);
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
                ((hr2) this.b).b();
                return;
            case 8:
                es7.e().n((kx2) this.b, 263);
                return;
            case 9:
                return;
            case 10:
                ((y05) this.b).l.b();
                return;
            case 11:
                ((lr5) this.b).b.K();
                return;
            case 12:
                ((yz7) this.b).f.K();
                return;
            case 13:
                bm bmVar = ((b98) this.b).i;
                if (bmVar != null) {
                    bmVar.b();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                bm bmVar2 = kg9Var.t;
                if (bmVar2 != null) {
                    bmVar2.b();
                }
                bm bmVar3 = kg9Var.u;
                if (bmVar3 != null) {
                    bmVar3.a();
                    return;
                }
                return;
            case 15:
                ei9 ei9Var = (ei9) this.b;
                ci9 ci9Var = ei9Var.b0;
                if (ci9Var != null) {
                    ci9Var.o(ei9Var.c);
                    return;
                }
                return;
            case 16:
                ki9 ki9Var = (ki9) this.b;
                ii9 ii9Var = ki9Var.b0;
                if (ii9Var != null) {
                    ii9Var.o(ki9Var.c);
                    return;
                }
                return;
            case 17:
                ni9 ni9Var = (ni9) this.b;
                li9 li9Var = ni9Var.b0;
                if (li9Var != null) {
                    li9Var.o(ni9Var.c);
                    return;
                }
                return;
            case 18:
                view.removeCallbacks((Runnable) ((d4a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 19:
                bha bhaVar = (bha) this.b;
                bhaVar.h.b();
                bhaVar.n.b();
                return;
            case 20:
                nwa nwaVar = (nwa) this.b;
                ViewTreeObserver viewTreeObserver3 = nwaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        nwaVar.F = view.getViewTreeObserver();
                    }
                    nwaVar.F.removeGlobalOnLayoutListener(nwaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 21:
                ArrayList arrayList = ((c0b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a0b) obj).a();
                }
                return;
            default:
                ys9 ys9Var = (ys9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) ys9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) ys9Var.d).removeOnPreDrawListener((zoc) ys9Var.c);
                    }
                    ys9Var.d = null;
                    return;
                }
                return;
        }
    }

    public ed(Object obj, byte b) {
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
