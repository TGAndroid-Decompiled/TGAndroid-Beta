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
                ((e39) this.b).b(view);
                return;
            case 2:
                ((pd0) this.b).b.I();
                return;
            case 3:
                cn0 cn0Var = (cn0) this.b;
                ArrayList arrayList = cn0Var.c;
                arrayList.clear();
                for (View view2 = cn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                b32 b32Var = (b32) this.b;
                viewTreeObserver.addOnPreDrawListener(b32Var.a4);
                b32Var.S0(true);
                return;
            case 7:
                ((cs2) this.b).a();
                return;
            case 8:
                sv7.e().b((dy2) this.b, 265);
                return;
            case 9:
                ((ug7) this.b).run();
                return;
            case 10:
                ((h35) this.b).l.a();
                return;
            case 11:
                ((bu5) this.b).b.I();
                return;
            case 12:
                ((n38) this.b).f.I();
                return;
            case 13:
                om omVar = ((sc8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    return;
                }
                return;
            case 14:
                ak9 ak9Var = (ak9) this.b;
                om omVar2 = ak9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = ak9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                tl9 tl9Var = (tl9) this.b;
                rl9 rl9Var = tl9Var.d0;
                if (rl9Var != null) {
                    rl9Var.b(tl9Var.c);
                    return;
                }
                return;
            case 16:
                wl9 wl9Var = (wl9) this.b;
                ul9 ul9Var = wl9Var.d0;
                if (ul9Var != null) {
                    ul9Var.b(wl9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                vka vkaVar = (vka) this.b;
                vkaVar.h.a();
                vkaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((e4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    c4b c4bVar = (c4b) obj;
                    if (c4bVar.c) {
                        c4bVar.d.I();
                    }
                }
                return;
            default:
                cn9 cn9Var = (cn9) this.b;
                itc itcVar = (itc) cn9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) cn9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) cn9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) cn9Var.d).removeOnPreDrawListener(itcVar);
                        }
                        cn9Var.d = null;
                    }
                    cn9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(itcVar);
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
                ((e39) this.b).o(view);
                return;
            case 2:
                ((pd0) this.b).b.K();
                return;
            case 3:
                ((cn0) this.b).c.clear();
                return;
            case 4:
                e41 e41Var = (e41) this.b;
                e41Var.e.removeOnAttachStateChangeListener(this);
                e41Var.c(0L, false);
                return;
            case 5:
                te1 te1Var = (te1) this.b;
                ViewTreeObserver viewTreeObserver = te1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        te1Var.O = view.getViewTreeObserver();
                    }
                    te1Var.O.removeGlobalOnLayoutListener(te1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                b32 b32Var = (b32) this.b;
                viewTreeObserver2.removeOnPreDrawListener(b32Var.a4);
                b32Var.S0(false);
                return;
            case 7:
                ((cs2) this.b).b();
                return;
            case 8:
                sv7.e().n((dy2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((h35) this.b).l.b();
                return;
            case 11:
                ((bu5) this.b).b.K();
                return;
            case 12:
                ((n38) this.b).f.K();
                return;
            case 13:
                om omVar = ((sc8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    return;
                }
                return;
            case 14:
                ak9 ak9Var = (ak9) this.b;
                om omVar2 = ak9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = ak9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                tl9 tl9Var = (tl9) this.b;
                rl9 rl9Var = tl9Var.d0;
                if (rl9Var != null) {
                    rl9Var.o(tl9Var.c);
                    return;
                }
                return;
            case 16:
                wl9 wl9Var = (wl9) this.b;
                ul9 ul9Var = wl9Var.d0;
                if (ul9Var != null) {
                    ul9Var.o(wl9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((r7a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                vka vkaVar = (vka) this.b;
                vkaVar.h.b();
                vkaVar.n.b();
                return;
            case 19:
                n0b n0bVar = (n0b) this.b;
                ViewTreeObserver viewTreeObserver3 = n0bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        n0bVar.F = view.getViewTreeObserver();
                    }
                    n0bVar.F.removeGlobalOnLayoutListener(n0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((e4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((c4b) obj).a();
                }
                return;
            default:
                cn9 cn9Var = (cn9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) cn9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) cn9Var.d).removeOnPreDrawListener((itc) cn9Var.c);
                    }
                    cn9Var.d = null;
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
