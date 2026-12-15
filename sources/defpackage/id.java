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
                ((g39) this.b).b(view);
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
                uv7.e().b((dy2) this.b, 265);
                return;
            case 9:
                ((wg7) this.b).run();
                return;
            case 10:
                ((j35) this.b).l.a();
                return;
            case 11:
                ((du5) this.b).b.I();
                return;
            case 12:
                ((p38) this.b).f.I();
                return;
            case 13:
                om omVar = ((uc8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    return;
                }
                return;
            case 14:
                ck9 ck9Var = (ck9) this.b;
                om omVar2 = ck9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = ck9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.b(vl9Var.c);
                    return;
                }
                return;
            case 16:
                yl9 yl9Var = (yl9) this.b;
                wl9 wl9Var = yl9Var.d0;
                if (wl9Var != null) {
                    wl9Var.b(yl9Var.c);
                    return;
                }
                return;
            case 17:
                return;
            case 18:
                xka xkaVar = (xka) this.b;
                xkaVar.h.a();
                xkaVar.n.a();
                return;
            case 19:
                return;
            case 20:
                ArrayList arrayList2 = ((g4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    e4b e4bVar = (e4b) obj;
                    if (e4bVar.c) {
                        e4bVar.d.I();
                    }
                }
                return;
            default:
                en9 en9Var = (en9) this.b;
                ktc ktcVar = (ktc) en9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) en9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) en9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) en9Var.d).removeOnPreDrawListener(ktcVar);
                        }
                        en9Var.d = null;
                    }
                    en9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(ktcVar);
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
                ((g39) this.b).o(view);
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
                uv7.e().n((dy2) this.b, 265);
                return;
            case 9:
                return;
            case 10:
                ((j35) this.b).l.b();
                return;
            case 11:
                ((du5) this.b).b.K();
                return;
            case 12:
                ((p38) this.b).f.K();
                return;
            case 13:
                om omVar = ((uc8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    return;
                }
                return;
            case 14:
                ck9 ck9Var = (ck9) this.b;
                om omVar2 = ck9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = ck9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    return;
                }
                return;
            case 15:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.o(vl9Var.c);
                    return;
                }
                return;
            case 16:
                yl9 yl9Var = (yl9) this.b;
                wl9 wl9Var = yl9Var.d0;
                if (wl9Var != null) {
                    wl9Var.o(yl9Var.c);
                    return;
                }
                return;
            case 17:
                view.removeCallbacks((Runnable) ((t7a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                return;
            case 18:
                xka xkaVar = (xka) this.b;
                xkaVar.h.b();
                xkaVar.n.b();
                return;
            case 19:
                p0b p0bVar = (p0b) this.b;
                ViewTreeObserver viewTreeObserver3 = p0bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        p0bVar.F = view.getViewTreeObserver();
                    }
                    p0bVar.F.removeGlobalOnLayoutListener(p0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case 20:
                ArrayList arrayList = ((g4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((e4b) obj).a();
                }
                return;
            default:
                en9 en9Var = (en9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) en9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) en9Var.d).removeOnPreDrawListener((ktc) en9Var.c);
                    }
                    en9Var.d = null;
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
