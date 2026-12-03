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
                ((jz8) this.b).b(view);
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
                x22 x22Var = (x22) this.b;
                viewTreeObserver.addOnPreDrawListener(x22Var.a4);
                x22Var.S0(true);
                return;
            case 7:
                ((ir2) this.b).a();
                return;
            case 8:
                es7.e().b((lx2) this.b, 263);
                return;
            case 9:
                ((ce7) this.b).run();
                return;
            case 10:
                ((z05) this.b).l.a();
                return;
            case 11:
                ((mr5) this.b).b.I();
                return;
            case 12:
                ((yz7) this.b).f.I();
                return;
            case 13:
                cm cmVar = ((b98) this.b).i;
                if (cmVar != null) {
                    cmVar.a();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                cm cmVar2 = kg9Var.t;
                if (cmVar2 != null) {
                    cmVar2.a();
                }
                cm cmVar3 = kg9Var.u;
                if (cmVar3 != null) {
                    cmVar3.a();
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
                ((zy) this.b).b(null);
                return;
            case 1:
                ((jz8) this.b).o(view);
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
                x22 x22Var = (x22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(x22Var.a4);
                x22Var.S0(false);
                return;
            case 7:
                ((ir2) this.b).b();
                return;
            case 8:
                es7.e().n((lx2) this.b, 263);
                return;
            case 9:
                return;
            case 10:
                ((z05) this.b).l.b();
                return;
            case 11:
                ((mr5) this.b).b.K();
                return;
            case 12:
                ((yz7) this.b).f.K();
                return;
            case 13:
                cm cmVar = ((b98) this.b).i;
                if (cmVar != null) {
                    cmVar.b();
                    return;
                }
                return;
            case 14:
                kg9 kg9Var = (kg9) this.b;
                cm cmVar2 = kg9Var.t;
                if (cmVar2 != null) {
                    cmVar2.b();
                }
                cm cmVar3 = kg9Var.u;
                if (cmVar3 != null) {
                    cmVar3.a();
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
